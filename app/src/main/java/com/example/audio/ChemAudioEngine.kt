package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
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

class ChemAudioEngine(context: Context) {
    private val appContext = context.applicationContext
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private var tts: TextToSpeech? = null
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

    private val _missingArabicAlert = MutableStateFlow(false)
    val missingArabicAlert: StateFlow<Boolean> = _missingArabicAlert.asStateFlow()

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
                        _isSpeaking.value = false
                        _isPaused.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        _isPaused.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                        _isPaused.value = false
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

    private fun selectBestVoice(engine: TextToSpeech, langCode: String): Voice? {
        val voices = runCatching { engine.voices }.getOrNull().orEmpty()
            .filter {
                it.locale.language.equals(langCode, ignoreCase = true) &&
                    TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED !in (it.features ?: emptySet())
            }
        if (voices.isEmpty()) return null

        val preferredRegions = if (langCode == "ar") listOf("SA", "AE", "EG", "XA", "") else listOf("US", "GB", "AU", "")
        return voices.maxByOrNull { voice ->
            var score = 0
            // Strongly prefer offline voices so core narration works without internet
            if (!voice.isNetworkConnectionRequired) score += 2000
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
        }
        syncAmbientMusicState()
    }

    fun onAppForegroundChanged(inForeground: Boolean) {
        isForegrounded = inForeground
        if (!inForeground) {
            stopAmbientMusic()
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
        if (voiceMuted || voiceVolume <= 0.01f || isDeviceSilent()) return
        val engine = tts ?: return
        if (!_isTtsReady.value) return

        val useArabic = when (voiceLanguagePref) {
            VoiceLanguagePref.ARABIC -> true
            VoiceLanguagePref.ENGLISH -> false
            VoiceLanguagePref.AUTO -> uiArabic
        }

        val targetLang = if (useArabic) "ar" else "en"
        val bestVoice = selectBestVoice(engine, targetLang)
        val availability = if (bestVoice != null) {
            engine.voice = bestVoice
            TextToSpeech.LANG_AVAILABLE
        } else {
            engine.setLanguage(if (useArabic) Locale("ar") else Locale.US)
        }

        val statusNow = evaluateLanguageStatus(engine, targetLang)
        if (useArabic) _arabicVoiceStatus.value = statusNow else _englishVoiceStatus.value = statusNow

        // Never silently switch to English when Arabic speech data is missing!
        if (useArabic && (availability == TextToSpeech.LANG_MISSING_DATA ||
                availability == TextToSpeech.LANG_NOT_SUPPORTED ||
                statusNow == VoiceDataStatus.MISSING_DATA)
        ) {
            engine.stop()
            _isSpeaking.value = false
            _isPaused.value = false
            _missingArabicAlert.value = true
            return
        }

        if (!useArabic && (availability == TextToSpeech.LANG_MISSING_DATA ||
                availability == TextToSpeech.LANG_NOT_SUPPORTED)
        ) {
            _isSpeaking.value = false
            _isPaused.value = false
            return
        }

        val prepared = prepareNarrationText(text, isArabic = useArabic)
        lastSpokenText = text
        lastWasArabic = useArabic
        lastRate = speechRate.coerceIn(0.65f, 1.35f)
        lastVoiceVol = voiceVolume.coerceIn(0f, 1f)

        // Normal natural pitch (1.0f) and calm teacher pacing
        engine.setPitch(1.0f)
        engine.setSpeechRate(lastRate)
        val params = Bundle().apply {
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, lastVoiceVol)
        }
        _isSpeaking.value = true
        _isPaused.value = false
        engine.speak(prepared, TextToSpeech.QUEUE_FLUSH, params, "chem_${System.currentTimeMillis()}")
    }

    fun previewEnglishVoice(speechRate: Float, voiceVolume: Float) {
        val sample = "Welcome to Chemistry Universe. Let's explore atoms, reactions, and safe laboratory science together, step by step."
        speak(sample, uiArabic = false, voiceLanguagePref = VoiceLanguagePref.ENGLISH, speechRate = speechRate, voiceVolume = voiceVolume)
    }

    fun previewArabicVoice(speechRate: Float, voiceVolume: Float) {
        val sample = "مَرْحَباً بِكُمْ فِي عَالَمِ الكِيمْيَاءِ، هَيَّا نَسْتَكْشِفُ مَعاً الذَّرَّاتِ وَالتَّفَاعُلَاتِ الكِيمْيَائِيَّةَ بِهُدُوءٍ وَوُضُوحٍ."
        speak(sample, uiArabic = true, voiceLanguagePref = VoiceLanguagePref.ARABIC, speechRate = speechRate, voiceVolume = voiceVolume)
    }

    fun pauseOrResumeSpeaking() {
        if (_isSpeaking.value) {
            tts?.stop()
            _isSpeaking.value = false
            _isPaused.value = true
        } else if (_isPaused.value && lastSpokenText.isNotBlank()) {
            replayLast()
        }
    }

    fun replayLast() {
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
                    "أَحْسَنْتَ، بَارَكَ اللَّهُ فِيكَ!",
                    "إِجَابَةٌ رَائِعَةٌ، وَاصِلِ التَّقَدُّمَ!"
                ).random()
            } else {
                listOf(
                    "Excellent! Well done!",
                    "Great answer! Keep going!"
                ).random()
            }
        } else {
            if (useArabic) {
                "مُحَاوَلَةٌ جَيِّدَةٌ، اقْرَأِ السُّؤَالَ مَرَّةً أُخْرَى وَحَاوِلْ مِنْ جَدِيدٍ."
            } else {
                "Good try. Read the question again and try once more."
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
                .replace("CO₂", "ثَانِي أُكْسِيدِ الكَرْبُون")
                .replace("CO2", "ثَانِي أُكْسِيدِ الكَرْبُون")
                .replace("H₂O", "المَاءِ")
                .replace("H₂", "غَازِ الهَيْدْرُوجِين")
                .replace("O₂", "غَازِ الأُكْسِجِين")
                .replace("NaCl", "كْلُورِيدِ الصُّودْيُوم")
                .replace("Na⁺", "أَيُونِ الصُّودْيُوم")
                .replace("Cl⁻", "أَيُونِ الكْلُورِيد")
                .replace("H⁺", "أَيُونِ الهَيْدْرُوجِين")
                .replace("OH⁻", "أَيُونِ الهَيْدْرُوكْسِيد")
                .replace("pH", "الرَّقْمِ الهَيْدْرُوجِينِي")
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
                .replace("CO₂", "carbon dioxide")
                .replace("CO2", "carbon dioxide")
                .replace("H₂O", "water")
                .replace("H₂", "hydrogen gas")
                .replace("O₂", "oxygen gas")
                .replace("NaCl", "sodium chloride")
                .replace("Na⁺", "sodium ion")
                .replace("Cl⁻", "chloride ion")
                .replace("H⁺", "hydrogen ion")
                .replace("OH⁻", "hydroxide ion")
                .replace("pH", "P H")
                .replace("→", ", yields ")
                .replace("•", ", ")
                .replace("|", ", ")
                .replace("\n", ". ")
            text.replace(Regex("\\s+"), " ")
        }
    }

    fun stopSpeaking() {
        tts?.stop()
        _isSpeaking.value = false
        _isPaused.value = false
    }

    fun playSfx(isSuccess: Boolean) {
        if (sfxMuted || sfxVolume <= 0.01f || isDeviceSilent()) return
        scope.launch {
            val sampleRate = 22050
            val notes = if (isSuccess) doubleArrayOf(523.25, 659.25, 783.99) else doubleArrayOf(392.0, 349.23)
            val noteSamples = (sampleRate * 0.11).toInt()
            val totalSamples = noteSamples * notes.size
            val pcm = ShortArray(totalSamples)
            val amp = (sfxVolume * 0.25f).coerceIn(0f, 0.28f)

            for (n in notes.indices) {
                val freq = notes[n]
                for (i in 0 until noteSamples) {
                    val t = i.toDouble() / sampleRate
                    val env = exp(-t * 10.0)
                    val sample = (sin(2.0 * PI * freq * t) * env * amp * Short.MAX_VALUE).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    pcm[n * noteSamples + i] = sample.toShort()
                }
            }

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
                    .setBufferSizeInBytes(totalSamples * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(pcm, 0, totalSamples)
                track.play()
                delay(400)
                track.release()
            }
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
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
