package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.media.MediaPlayer
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.example.data.preferences.VoiceLanguagePref
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

enum class VoiceDataStatus {
    CHECKING,
    READY_OFFLINE,
    READY_ONLINE_ONLY,
    MISSING_DATA
}

enum class LabSfxType {
    GAS_FIZZ,
    DROP_PLOP,
    SUCCESS_CHIME,
    WARNING_BEEP
}

enum class ArabicIntroClip(
    val assetPath: String,
    val transcriptAr: String
) {
    WELCOME(
        assetPath = "audio/ar/welcome_ar.mp3",
        transcriptAr = "أهلاً بك في عالم الكيمياء! أنا معلم الكيمياء الافتراضي، وسأرافقك في رحلة ممتعة لاكتشاف أسرار المادة والعناصر والتفاعلات الكيميائية. هيا نبدأ رحلة الاكتشاف."
    ),
    LESSONS(
        assetPath = "audio/ar/lessons_intro_ar.mp3",
        transcriptAr = "مرحباً بك في قسم الدروس التعليمية! اختر الوحدة التي ترغب في تعلمها واستمتع بالشرح والصور والأنشطة التفاعلية، ثم اختبر مدى فهمك."
    ),
    LAB(
        assetPath = "audio/ar/lab_intro_ar.mp3",
        transcriptAr = "أهلاً بك في المختبر الافتراضي! هنا يمكنك إجراء التجارب الكيميائية بأمان، والتحكم في المتغيرات وملاحظة النتائج، وتسجيل استنتاجاتك مثل العلماء."
    ),
    QUIZ(
        assetPath = "audio/ar/quiz_intro_ar.mp3",
        transcriptAr = "هل أنت مستعد لاختبار معلوماتك؟ اقرأ كل سؤال بعناية وفكر قبل اختيار الإجابة، وتذكر أن الخطأ فرصة جديدة للتعلم."
    ),
    GAMES(
        assetPath = "audio/ar/games_intro_ar.mp3",
        transcriptAr = "حان وقت المرح والتحدي! اختر لعبتك المفضلة واستخدم معرفتك بالكيمياء لتجاوز التحديات وجمع النقاط."
    ),
    DASHBOARD(
        assetPath = "audio/ar/dashboard_intro_ar.mp3",
        transcriptAr = "تابع إنجازاتك التعليمية، واكتشف نقاط قوتك والمهارات التي تحتاج إلى تطويرها. كل خطوة تخطوها تقربك من التميز."
    ),
    CERTIFICATE(
        assetPath = "audio/ar/certificate_ar.mp3",
        transcriptAr = "مبارك لك هذا الإنجاز الرائع! لقد أكملت متطلبات الحصول على هذه الشهادة بنجاح. استمر في التعلم والاكتشاف فأنت عالم كيمياء المستقبل."
    )
}

class ChemAudioEngine(context: Context) {
    private val appContext = context.applicationContext
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private var tts: TextToSpeech? = null
    private var assetPlayer: MediaPlayer? = null
    private var lastAssetClip: ArabicIntroClip? = null
    private val _isTtsReady = MutableStateFlow(false)
    val isTtsReady: StateFlow<Boolean> = _isTtsReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isPaused = MutableStateFlow(false)
    val isPaused: StateFlow<Boolean> = _isPaused.asStateFlow()

    private val _englishVoiceStatus = MutableStateFlow(VoiceDataStatus.CHECKING)
    val englishVoiceStatus: StateFlow<VoiceDataStatus> = _englishVoiceStatus.asStateFlow()

    private val _arabicVoiceStatus = MutableStateFlow(VoiceDataStatus.CHECKING)
    val arabicVoiceStatus: StateFlow<VoiceDataStatus> = _arabicVoiceStatus.asStateFlow()

    // Kept passive for Settings inspection only; never triggers intrusive dialogs during reading
    private val _missingArabicAlert = MutableStateFlow(false)
    val missingArabicAlert: StateFlow<Boolean> = _missingArabicAlert.asStateFlow()

    private val _activeTranscript = MutableStateFlow("")
    val activeTranscript: StateFlow<String> = _activeTranscript.asStateFlow()

    private var lastSpokenText: String = ""
    private var lastWasArabic: Boolean = false
    private var lastRate: Float = 0.90f
    private var lastVoiceVol: Float = 0.9f

    private var musicJob: Job? = null
    private var isForegrounded = true
    private var musicMuted = false
    private var musicVolume = 0.14f
    private var voiceMuted = false
    private var sfxMuted = false
    private var sfxVolume = 0.6f

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                _isTtsReady.value = true
                refreshVoiceAvailability()
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                        _isPaused.value = false
                    }

                    override fun onDone(utteranceId: String?) {
                        if (assetPlayer == null) {
                            _isSpeaking.value = false
                            _isPaused.value = false
                            _activeTranscript.value = ""
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        _isPaused.value = false
                        _activeTranscript.value = ""
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                        _isPaused.value = false
                        _activeTranscript.value = ""
                    }
                })
            } else {
                _englishVoiceStatus.value = VoiceDataStatus.MISSING_DATA
                _arabicVoiceStatus.value = VoiceDataStatus.MISSING_DATA
            }
        }
    }

    fun refreshVoiceAvailability() {
        val engine = tts ?: return
        _englishVoiceStatus.value = evaluateLanguageStatus(engine, "en")
        _arabicVoiceStatus.value = evaluateLanguageStatus(engine, "ar")
    }

    fun dismissMissingArabicAlert() {
        _missingArabicAlert.value = false
    }

    private fun evaluateLanguageStatus(engine: TextToSpeech, langCode: String): VoiceDataStatus {
        val matchingVoices = runCatching { engine.voices }.getOrNull().orEmpty()
            .filter { it.locale.language.equals(langCode, ignoreCase = true) }
        val offlineAvailable = matchingVoices.any {
            !it.isNetworkConnectionRequired &&
                TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED !in (it.features ?: emptySet())
        }
        if (offlineAvailable) return VoiceDataStatus.READY_OFFLINE

        val langAvail = runCatching { engine.isLanguageAvailable(Locale(langCode)) }
            .getOrDefault(TextToSpeech.LANG_MISSING_DATA)
        if (langAvail >= TextToSpeech.LANG_AVAILABLE) {
            return if (matchingVoices.isNotEmpty() && matchingVoices.all { it.isNetworkConnectionRequired }) {
                VoiceDataStatus.READY_ONLINE_ONLY
            } else {
                VoiceDataStatus.READY_OFFLINE
            }
        }
        return VoiceDataStatus.MISSING_DATA
    }

    private fun selectBestMaleVoice(engine: TextToSpeech, langCode: String): Voice? {
        val voices = runCatching { engine.voices }.getOrNull().orEmpty()
            .filter {
                it.locale.language.equals(langCode, ignoreCase = true) &&
                    TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED !in (it.features ?: emptySet())
            }
        if (voices.isEmpty()) return null

        val preferredRegions = if (langCode == "ar") listOf("SA", "AE", "EG", "XA", "") else listOf("US", "GB", "AU", "")
        val maleHints = listOf("-iom-", "-iod-", "-tpd-", "-tpf-", "male", "man", "ahmad", "tarik", "majed")
        return voices.maxByOrNull { voice ->
            var score = 0
            if (!voice.isNetworkConnectionRequired) score += 2000
            val nameLower = voice.name.lowercase()
            if (maleHints.any { it in nameLower }) score += 350
            score += when (voice.quality) {
                Voice.QUALITY_VERY_HIGH -> 500
                Voice.QUALITY_HIGH -> 400
                Voice.QUALITY_NORMAL -> 250
                Voice.QUALITY_LOW -> 80
                else -> -100
            }
            if (voice.latency <= Voice.LATENCY_NORMAL) score += 60
            val regionIdx = preferredRegions.indexOfFirst { it.equals(voice.locale.country, ignoreCase = true) }
            if (regionIdx >= 0) score += (preferredRegions.size - regionIdx) * 35
            score
        }
    }

    private fun isDeviceSilent(): Boolean {
        val mode = audioManager?.ringerMode ?: AudioManager.RINGER_MODE_NORMAL
        return mode != AudioManager.RINGER_MODE_NORMAL
    }

    fun updateAudioConfig(
        musicMuted: Boolean,
        musicVolume: Float,
        voiceMuted: Boolean,
        voiceVolume: Float,
        sfxMuted: Boolean,
        sfxVolume: Float
    ) {
        this.musicMuted = musicMuted
        this.musicVolume = musicVolume.coerceIn(0f, 1f)
        this.voiceMuted = voiceMuted
        this.lastVoiceVol = voiceVolume.coerceIn(0f, 1f)
        this.sfxMuted = sfxMuted
        this.sfxVolume = sfxVolume.coerceIn(0f, 1f)

        if (voiceMuted && _isSpeaking.value) {
            stopSpeaking()
        } else {
            runCatching { assetPlayer?.setVolume(lastVoiceVol, lastVoiceVol) }
        }
        syncAmbientMusicState()
    }

    fun onAppForegroundChanged(inForeground: Boolean) {
        isForegrounded = inForeground
        if (!inForeground) {
            stopAmbientMusic()
            stopSpeaking()
        } else {
            syncAmbientMusicState()
        }
    }

    private fun syncAmbientMusicState() {
        val shouldPlay = isForegrounded && !musicMuted && musicVolume > 0.01f && !isDeviceSilent()
        if (!shouldPlay) {
            stopAmbientMusic()
        } else if (musicJob == null || musicJob?.isActive != true) {
            startAmbientMusic()
        }
    }

    fun speak(
        text: String,
        uiArabic: Boolean,
        voiceLanguagePref: VoiceLanguagePref,
        speechRate: Float,
        voiceVolume: Float
    ) {
        if (voiceMuted || voiceVolume <= 0.01f || isDeviceSilent() || text.isBlank()) return
        val engine = tts ?: return
        if (!_isTtsReady.value) return

        // Guarantee single-channel non-overlapping playback
        engine.stop()
        stopAssetPlayer()
        lastAssetClip = null

        val useArabic = when (voiceLanguagePref) {
            VoiceLanguagePref.ARABIC -> true
            VoiceLanguagePref.ENGLISH -> false
            VoiceLanguagePref.AUTO -> uiArabic
        }

        val targetLang = if (useArabic) "ar" else "en"
        val bestVoice = selectBestMaleVoice(engine, targetLang)
        val availability = if (bestVoice != null) {
            engine.voice = bestVoice
            TextToSpeech.LANG_AVAILABLE
        } else {
            engine.setLanguage(if (useArabic) Locale("ar") else Locale.US)
        }

        val statusNow = evaluateLanguageStatus(engine, targetLang)
        if (useArabic) _arabicVoiceStatus.value = statusNow else _englishVoiceStatus.value = statusNow

        // Do NOT show intrusive popups during active reading; silently skip if completely unavailable
        if (availability == TextToSpeech.LANG_MISSING_DATA ||
            availability == TextToSpeech.LANG_NOT_SUPPORTED ||
            statusNow == VoiceDataStatus.MISSING_DATA
        ) {
            _isSpeaking.value = false
            _isPaused.value = false
            return
        }

        val prepared = prepareNarrationText(text, isArabic = useArabic)
        lastSpokenText = text
        _activeTranscript.value = text.trim()
        lastWasArabic = useArabic
        lastRate = speechRate.coerceIn(0.65f, 1.35f)
        lastVoiceVol = voiceVolume.coerceIn(0f, 1f)

        // Slightly lower male teacher resonance (0.93f) for calm, clear instructional clarity
        engine.setPitch(0.93f)
        engine.setSpeechRate(lastRate)
        val params = Bundle().apply {
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, lastVoiceVol)
        }
        _isSpeaking.value = true
        _isPaused.value = false
        engine.speak(prepared, TextToSpeech.QUEUE_FLUSH, params, "chem_${System.currentTimeMillis()}")
    }

    fun playArabicClip(clip: ArabicIntroClip, voiceVolume: Float) {
        val vol = voiceVolume.coerceIn(0f, 1f)
        if (voiceMuted || vol <= 0.01f || isDeviceSilent()) return

        // Stop any active TTS or previous recording before starting the new clip
        tts?.stop()
        stopAssetPlayer()
        lastVoiceVol = vol
        lastSpokenText = ""
        lastWasArabic = true
        lastAssetClip = clip

        runCatching {
            val player = MediaPlayer()
            player.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            appContext.assets.openFd(clip.assetPath).use { afd ->
                player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            }
            player.prepare()
            player.setVolume(vol, vol)
            player.setOnCompletionListener { mp ->
                if (assetPlayer === mp) {
                    stopAssetPlayer()
                    _isSpeaking.value = false
                    _isPaused.value = false
                    _activeTranscript.value = ""
                }
            }
            player.setOnErrorListener { mp, _, _ ->
                if (assetPlayer === mp) {
                    stopAssetPlayer()
                    _isSpeaking.value = false
                    _isPaused.value = false
                    _activeTranscript.value = ""
                }
                true
            }
            assetPlayer = player
            _activeTranscript.value = clip.transcriptAr
            _isSpeaking.value = true
            _isPaused.value = false
            player.start()
        }.onFailure {
            stopAssetPlayer()
            // TTS serves strictly as fallback if bundled MP3 asset fails to open
            speak(
                text = clip.transcriptAr,
                uiArabic = true,
                voiceLanguagePref = VoiceLanguagePref.ARABIC,
                speechRate = lastRate,
                voiceVolume = vol
            )
        }
    }

    fun previewEnglishVoice(speechRate: Float, voiceVolume: Float) {
        val sample = "Welcome to Chemistry Universe, prepared by Mrs. Israa Abu Saada. Let's explore atoms, titration, and reactions together!"
        speak(sample, uiArabic = false, voiceLanguagePref = VoiceLanguagePref.ENGLISH, speechRate = speechRate, voiceVolume = voiceVolume)
    }

    fun previewArabicVoice(speechRate: Float, voiceVolume: Float) {
        lastRate = speechRate.coerceIn(0.65f, 1.35f)
        playArabicClip(ArabicIntroClip.WELCOME, voiceVolume)
    }

    fun pauseOrResumeSpeaking() {
        val mp = assetPlayer
        if (mp != null) {
            runCatching {
                if (_isSpeaking.value && mp.isPlaying) {
                    mp.pause()
                    _isSpeaking.value = false
                    _isPaused.value = true
                } else if (_isPaused.value) {
                    mp.start()
                    _isSpeaking.value = true
                    _isPaused.value = false
                }
            }
            return
        }
        if (_isSpeaking.value) {
            tts?.stop()
            _isSpeaking.value = false
            _isPaused.value = true
        } else if (_isPaused.value && lastSpokenText.isNotBlank()) {
            replayLast()
        }
    }

    fun replayLast() {
        lastAssetClip?.let { clip ->
            if (lastSpokenText.isBlank()) {
                playArabicClip(clip, lastVoiceVol)
                return
            }
        }
        if (lastSpokenText.isBlank()) return
        val pref = if (lastWasArabic) VoiceLanguagePref.ARABIC else VoiceLanguagePref.ENGLISH
        speak(lastSpokenText, lastWasArabic, pref, lastRate, lastVoiceVol)
    }

    fun speakEncouragement(
        isPositive: Boolean,
        uiArabic: Boolean,
        voiceLanguagePref: VoiceLanguagePref,
        speechRate: Float,
        voiceVolume: Float
    ) {
        val useArabic = when (voiceLanguagePref) {
            VoiceLanguagePref.ARABIC -> true
            VoiceLanguagePref.ENGLISH -> false
            VoiceLanguagePref.AUTO -> uiArabic
        }
        val phrase = if (isPositive) {
            if (useArabic) {
                listOf(
                    "أَحْسَنْتَ يَا بَطَلُ، إِجَابَةٌ عِلْمِيَّةٌ دَقِيقَةٌ!",
                    "مُمْتَازٌ! وَاصِلْ رِحْلَةَ الكِيمْيَاءِ بِهَذَا التَّمَيُّزِ!"
                ).random()
            } else {
                listOf(
                    "Outstanding scientific thinking! Well done!",
                    "Excellent work! Keep exploring Chemistry Universe!"
                ).random()
            }
        } else {
            if (useArabic) {
                "مُحَاوَلَةٌ جَيِّدَةٌ، رَاجِعِ التَّلْمِيحَ وَحَاوِلْ مَرَّةً أُخْرَى."
            } else {
                "Good effort! Check the hint and give it another try."
            }
        }
        speak(phrase, uiArabic, voiceLanguagePref, speechRate, voiceVolume)
    }

    private fun prepareNarrationText(raw: String, isArabic: Boolean): String {
        var text = raw.trim()
        return if (isArabic) {
            text = text
                .replace("CH₃COOH", "حَمْضِ الأَسِيتِيك")
                .replace("NaHCO₃", "بِيكَرْبُونَاتِ الصُّودْيُوم")
                .replace("CH₃COONa", "أَسِيتَاتِ الصُّودْيُوم")
                .replace("Pb(NO₃)₂", "نَتْرَاتِ الرَّصَاص")
                .replace("C₆H₁₂O₆", "الجُلُوكُوز")
                .replace("NH₄NO₃", "نَتْرَاتِ الأَمُونْيُوم")
                .replace("Ca(OH)₂", "هِيدْرُوكْسِيدِ الكَالْسِيُوم")
                .replace("CaCO₃", "كَرْبُونَاتِ الكَالْسِيُوم")
                .replace("H₂SO₄", "حَمْضِ الكِبْرِيتِيك")
                .replace("H₂O₂", "فَوْقِ أُكْسِيدِ الهَيْدْرُوجِين")
                .replace("CuSO₄", "كِبْرِيتَاتِ النُّحَاس")
                .replace("ZnSO₄", "كِبْرِيتَاتِ الخَارْصِين")
                .replace("MgCl₂", "كْلُورِيدِ المَغْنِيسْيُوم")
                .replace("CaCl₂", "كْلُورِيدِ الكَالْسِيُوم")
                .replace("Fe₂O₃", "أُكْسِيدِ الحَدِيد")
                .replace("N₂O₄", "رُبَاعِي أُكْسِيدِ النَّيْتْرُوجِين")
                .replace("MnO₂", "ثَانِي أُكْسِيدِ المَنْغَنِيز")
                .replace("KNO₃", "نَتْرَاتِ البُوتَاسْيُوم")
                .replace("PbI₂", "يُودِيدِ الرَّصَاص")
                .replace("NO₂", "ثَانِي أُكْسِيدِ النَّيْتْرُوجِين")
                .replace("KI", "يُودِيدِ البُوتَاسْيُوم")
                .replace("HCl", "حَمْضِ الهَيْدْرُوكْلُورِيك")
                .replace("NaOH", "هِيدْرُوكْسِيدِ الصُّودْيُوم")
                .replace("NH₃", "الأَمُونْيَا")
                .replace("CH₄", "المِيثَان")
                .replace("CO₂", "ثَانِي أُكْسِيدِ الكَرْبُون")
                .replace("CO2", "ثَانِي أُكْسِيدِ الكَرْبُون")
                .replace("H₂O", "المَاءِ")
                .replace("H2O", "المَاءِ")
                .replace("H₂", "غَازِ الهَيْدْرُوجِين")
                .replace("O₂", "غَازِ الأُكْسِجِين")
                .replace("N₂", "غَازِ النَّيْتْرُوجِين")
                .replace("NaCl", "كْلُورِيدِ الصُّودْيُوم")
                .replace("Cu²⁺", "أَيُونِ النُّحَاس")
                .replace("Li⁺", "أَيُونِ اللِّيثْيُوم")
                .replace("K⁺", "أَيُونِ البُوتَاسْيُوم")
                .replace("Na⁺", "أَيُونِ الصُّودْيُوم")
                .replace("Cl⁻", "أَيُونِ الكْلُورِيد")
                .replace("H₃O⁺", "أَيُونِ الهَيْدْرُونْيُوم")
                .replace("H⁺", "أَيُونِ الهَيْدْرُوجِين")
                .replace("OH⁻", "أَيُونِ الهَيْدْرُوكْسِيد")
                .replace("pH", "الرَّقْمِ الهَيْدْرُوجِينِي")
                .replace("M₁V₁ = M₂V₂", "قَانُونِ التَّخْفِيفِ")
                .replace("MₐVₐ = M_bV_b", "مُعَادَلَةِ المُعَايَرَةِ")
                .replace("P₁V₁ = P₂V₂", "قَانُونِ بُويْل")
                .replace("V₁/T₁ = V₂/T₂", "قَانُونِ شَارْل")
                .replace("ΔH", "المُحْتَوَى الحَرَارِي")
                .replace("ΔT", "فَرْقِ الحَرَارَة")
                .replace("Ea", "طَاقَةِ التَّنْشِيط")
                .replace("⇌", "، فِي تَفَاعُلٍ عَكْسِيٍّ ")
                .replace("→", "، يُنْتِجُ ")
                .replace("•", "، ")
                .replace("|", "، ")
                .replace("\n", ". ")
            text.replace(Regex("\\s+"), " ")
        } else {
            text = text
                .replace("CH₃COOH", "acetic acid")
                .replace("NaHCO₃", "sodium bicarbonate")
                .replace("CH₃COONa", "sodium acetate")
                .replace("Pb(NO₃)₂", "lead two nitrate")
                .replace("C₆H₁₂O₆", "glucose")
                .replace("NH₄NO₃", "ammonium nitrate")
                .replace("Ca(OH)₂", "calcium hydroxide")
                .replace("CaCO₃", "calcium carbonate")
                .replace("H₂SO₄", "sulfuric acid")
                .replace("H₂O₂", "hydrogen peroxide")
                .replace("CuSO₄", "copper two sulfate")
                .replace("ZnSO₄", "zinc sulfate")
                .replace("MgCl₂", "magnesium chloride")
                .replace("CaCl₂", "calcium chloride")
                .replace("Fe₂O₃", "iron three oxide")
                .replace("N₂O₄", "dinitrogen tetroxide")
                .replace("MnO₂", "manganese dioxide")
                .replace("KNO₃", "potassium nitrate")
                .replace("PbI₂", "lead two iodide")
                .replace("NO₂", "nitrogen dioxide")
                .replace("HCl", "hydrochloric acid")
                .replace("NaOH", "sodium hydroxide")
                .replace("NH₃", "ammonia")
                .replace("CH₄", "methane")
                .replace("CO₂", "carbon dioxide")
                .replace("CO2", "carbon dioxide")
                .replace("H₂O", "water")
                .replace("H2O", "water")
                .replace("H₂", "hydrogen gas")
                .replace("O₂", "oxygen gas")
                .replace("N₂", "nitrogen gas")
                .replace("NaCl", "sodium chloride")
                .replace("Cu²⁺", "copper two ion")
                .replace("Li⁺", "lithium ion")
                .replace("K⁺", "potassium ion")
                .replace("Na⁺", "sodium ion")
                .replace("Cl⁻", "chloride ion")
                .replace("H₃O⁺", "hydronium ion")
                .replace("H⁺", "hydrogen ion")
                .replace("OH⁻", "hydroxide ion")
                .replace("pH", "P H")
                .replace("M₁V₁ = M₂V₂", "dilution equation M 1 V 1 equals M 2 V 2")
                .replace("MₐVₐ = M_bV_b", "titration equation")
                .replace("P₁V₁ = P₂V₂", "Boyle's law P 1 V 1 equals P 2 V 2")
                .replace("V₁/T₁ = V₂/T₂", "Charles's law")
                .replace("ΔH", "enthalpy change delta H")
                .replace("ΔT", "temperature change delta T")
                .replace("Ea", "activation energy")
                .replace("⇌", ", in reversible equilibrium with ")
                .replace("→", ", yields ")
                .replace("•", ", ")
                .replace("|", ", ")
                .replace("\n", ". ")
            text.replace(Regex("\\s+"), " ")
        }
    }

    private fun stopAssetPlayer() {
        val mp = assetPlayer ?: return
        assetPlayer = null
        runCatching {
            if (mp.isPlaying) mp.stop()
        }
        runCatching { mp.reset() }
        runCatching { mp.release() }
    }

    fun stopSpeaking() {
        tts?.stop()
        stopAssetPlayer()
        _isSpeaking.value = false
        _isPaused.value = false
        _activeTranscript.value = ""
    }

    fun playLabSfx(type: LabSfxType) {
        if (sfxMuted || sfxVolume <= 0.01f || isDeviceSilent()) return
        scope.launch {
            val sampleRate = 22050
            val amp = (sfxVolume * 0.25f).coerceIn(0f, 0.28f)
            val pcm: ShortArray = when (type) {
                LabSfxType.DROP_PLOP -> {
                    val samples = (sampleRate * 0.11).toInt()
                    ShortArray(samples) { i ->
                        val frac = i.toDouble() / samples
                        val freq = 920.0 - 520.0 * frac
                        val t = i.toDouble() / sampleRate
                        val env = exp(-t * 24.0)
                        (sin(2.0 * PI * freq * t) * env * amp * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                }
                LabSfxType.GAS_FIZZ -> {
                    val samples = (sampleRate * 0.36).toInt()
                    var seed = 1337
                    ShortArray(samples) { i ->
                        seed = (seed * 1103515245 + 12345) and 0x7fffffff
                        val noise = ((seed % 2000) - 1000) / 1000.0
                        val t = i.toDouble() / sampleRate
                        val env = sin(PI * i / samples).coerceIn(0.0, 1.0)
                        val pop = sin(2.0 * PI * (680.0 + (i % 7) * 90.0) * t) * 0.25
                        ((noise * 0.45 + pop) * env * amp * 0.65 * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                }
                LabSfxType.SUCCESS_CHIME -> {
                    val notes = doubleArrayOf(523.25, 659.25, 783.99)
                    val noteSamples = (sampleRate * 0.11).toInt()
                    ShortArray(noteSamples * notes.size) { idx ->
                        val n = idx / noteSamples
                        val i = idx % noteSamples
                        val t = i.toDouble() / sampleRate
                        val env = exp(-t * 10.0)
                        (sin(2.0 * PI * notes[n] * t) * env * amp * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                }
                LabSfxType.WARNING_BEEP -> {
                    val notes = doubleArrayOf(349.23, 277.18)
                    val noteSamples = (sampleRate * 0.12).toInt()
                    ShortArray(noteSamples * notes.size) { idx ->
                        val n = idx / noteSamples
                        val i = idx % noteSamples
                        val t = i.toDouble() / sampleRate
                        val env = exp(-t * 9.0)
                        (sin(2.0 * PI * notes[n] * t) * env * amp * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                }
            }
            writeStaticTrack(pcm, sampleRate, (pcm.size * 1000L / sampleRate) + 90L)
        }
    }

    fun playSfx(isSuccess: Boolean) {
        playLabSfx(if (isSuccess) LabSfxType.SUCCESS_CHIME else LabSfxType.WARNING_BEEP)
    }

    private suspend fun writeStaticTrack(pcm: ShortArray, sampleRate: Int, waitMs: Long) {
        runCatching {
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(pcm.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track.write(pcm, 0, pcm.size)
            track.play()
            delay(waitMs)
            track.release()
        }
    }

    private fun startAmbientMusic() {
        musicJob?.cancel()
        musicJob = scope.launch {
            val sampleRate = 22050
            val bufferSamples = 2048
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(bufferSamples * 2)

            val track = runCatching {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            }.getOrNull() ?: return@launch

            val pcm = ShortArray(bufferSamples)
            val chords = listOf(
                doubleArrayOf(261.63, 329.63, 392.00, 493.88),
                doubleArrayOf(174.61, 220.00, 261.63, 329.63),
                doubleArrayOf(220.00, 261.63, 329.63, 392.00),
                doubleArrayOf(196.00, 246.94, 293.66, 329.63)
            )

            var sampleIndex = 0L
            try {
                track.play()
                while (isActive && isForegrounded && !musicMuted && !isDeviceSilent()) {
                    val chordSec = 5.0
                    val totalChordSamples = (sampleRate * chordSec).toLong()
                    val chordIdx = ((sampleIndex / totalChordSamples) % chords.size).toInt()
                    val freqs = chords[chordIdx]
                    val amp = (musicVolume * 0.09f).coerceIn(0f, 0.10f)

                    for (i in 0 until bufferSamples) {
                        val t = (sampleIndex + i).toDouble() / sampleRate
                        val posInChord = ((sampleIndex + i) % totalChordSamples).toDouble() / totalChordSamples
                        val env = sin(PI * posInChord).coerceIn(0.0, 1.0)
                        var mix = 0.0
                        for (f in freqs) {
                            mix += sin(2.0 * PI * f * t) * 0.25
                        }
                        val sampleVal = (mix * env * amp * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                        pcm[i] = sampleVal.toShort()
                    }
                    track.write(pcm, 0, bufferSamples)
                    sampleIndex += bufferSamples
                    delay(12)
                }
            } catch (_: Throwable) {
            } finally {
                runCatching {
                    track.pause()
                    track.flush()
                    track.release()
                }
            }
        }
    }

    private fun stopAmbientMusic() {
        musicJob?.cancel()
        musicJob = null
    }

    fun release() {
        stopAmbientMusic()
        stopAssetPlayer()
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
