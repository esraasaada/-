package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.ArabicIntroClip
import com.example.audio.ChemAudioEngine
import com.example.audio.LabSfxType
import com.example.audio.VoiceDataStatus
import com.example.data.ai.AiTeacherReply
import com.example.data.ai.GeminiChemClient
import com.example.data.ai.TutorActionMode
import com.example.data.local.ChemDatabase
import com.example.data.local.DailyChallengeLogEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.LessonStudyNoteEntity
import com.example.data.local.LocalChatMessageEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.SavedCertificateEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.TeacherClassEntity
import com.example.data.local.UnitEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.data.preferences.SettingsStore
import com.example.data.preferences.UserSettings
import com.example.data.preferences.VoiceLanguagePref
import com.example.data.remote.CloudSyncEndpointConfig
import com.example.data.remote.ConfigurableCloudSyncGateway
import com.example.data.repository.ChemRepository
import com.example.domain.model.AchievementBadge
import com.example.domain.model.CloudSyncGateway
import com.example.domain.model.StudentRank
import com.example.utils.ChemBackupHelper
import com.example.utils.NetworkStatusHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

sealed interface CloudSyncStatus {
    data object Idle : CloudSyncStatus
    data object Syncing : CloudSyncStatus
    data class Success(val messageEn: String, val messageAr: String) : CloudSyncStatus
    data class Error(val messageEn: String, val messageAr: String) : CloudSyncStatus
}

data class ChemUiState(
    val settings: UserSettings = UserSettings(),
    val units: List<UnitEntity> = emptyList(),
    val lessons: List<LessonEntity> = emptyList(),
    val lessonPlans: List<LessonPlanEntity> = emptyList(),
    val quizQuestions: List<QuizQuestionEntity> = emptyList(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val labReports: List<LabReportEntity> = emptyList(),
    val virtualLabs: List<VirtualLabProgressEntity> = emptyList(),
    val students: List<StudentProfileEntity> = emptyList(),
    val chatMessages: List<LocalChatMessageEntity> = emptyList(),
    val studyNotes: List<LessonStudyNoteEntity> = emptyList(),
    val gameScores: List<GameScoreEntity> = emptyList(),
    val assignments: List<TeacherAssignmentEntity> = emptyList(),
    val teacherClasses: List<TeacherClassEntity> = emptyList(),
    val savedCertificates: List<SavedCertificateEntity> = emptyList(),
    val dailyChallenges: List<DailyChallengeLogEntity> = emptyList(),
    val isSpeaking: Boolean = false,
    val isAudioPaused: Boolean = false,
    val currentTranscript: String = "",
    val englishVoiceStatus: VoiceDataStatus = VoiceDataStatus.CHECKING,
    val arabicVoiceStatus: VoiceDataStatus = VoiceDataStatus.CHECKING,
    val missingArabicVoiceAlert: Boolean = false,
    val isOnline: Boolean = false,
    val selectedUnitFilter: String = "all",
    val pendingOpenLessonId: String? = null,
    val activeReportDraft: LabReportEntity? = null,
    val cloudSyncStatus: CloudSyncStatus = CloudSyncStatus.Idle
) {
    val vinegarLab: VirtualLabProgressEntity
        get() = virtualLabs.find { it.id == "vinegar_baking_soda" }
            ?: VirtualLabProgressEntity(id = "vinegar_baking_soda")

    val indicatorLab: VirtualLabProgressEntity
        get() = virtualLabs.find { it.id == "indicators_dissolving" }
            ?: VirtualLabProgressEntity(id = "indicators_dissolving", paramA = 100, paramB = 0)

    val completedLabsCount: Int
        get() = virtualLabs.count { it.isCompleted }

    val completedLessonsCount: Int get() = lessons.count { it.isCompleted }
    val totalLessonsCount: Int get() = lessons.size.coerceAtLeast(1)

    val bestQuizPercent: Int
        get() = quizAttempts.maxOfOrNull {
            if (it.totalQuestions == 0) 0 else (it.score * 100) / it.totalQuestions
        } ?: 0

    val activeStudent: StudentProfileEntity?
        get() = students.find { it.isSelected } ?: students.firstOrNull()

    val xpPoints: Int
        get() {
            val lessonXp = completedLessonsCount * 50
            val actXp = lessons.count { it.activityCompleted } * 25
            val labXp = completedLabsCount * 100
            val quizXp = quizAttempts.sumOf { it.score * 20 }
            val reportXp = labReports.size * 60
            val gameXp = gameScores.sumOf { (it.bestScore / 5).coerceAtLeast(5) }
            val dailyXp = dailyChallenges.sumOf { it.xpAwarded }
            return lessonXp + actXp + labXp + quizXp + reportXp + gameXp + dailyXp + (activeStudent?.xpBonus ?: 0)
        }

    val explorerLevel: Int
        get() = StudentRank.forXp(xpPoints).levelNumber

    val currentRank: StudentRank
        get() = StudentRank.forXp(xpPoints)

    val todayKey: String
        get() = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    val isTodayChallengeDone: Boolean
        get() = dailyChallenges.any { it.dateKey == todayKey }

    val overallProgress: Float
        get() {
            val lessonScore = completedLessonsCount.toFloat() / totalLessonsCount
            val labScore = (completedLabsCount.toFloat() / 4f).coerceAtMost(1f)
            val quizScore = if (quizAttempts.isNotEmpty()) 1f else 0f
            val reportScore = if (labReports.isNotEmpty()) 1f else 0f
            return ((lessonScore * 0.50f) + (labScore * 0.25f) + (quizScore * 0.15f) + (reportScore * 0.10f))
                .coerceIn(0f, 1f)
        }

    val badges: List<AchievementBadge>
        get() {
            val safetyDone = virtualLabs.any { it.safetyAcknowledged }
            val planDone = virtualLabs.any {
                it.studentObjective.isNotBlank() &&
                    it.selectedMaterials.isNotBlank() &&
                    it.independentVar.isNotBlank()
            }
            val gamesPlayed = gameScores.map { it.gameId }.toSet().size
            val titrationDone = virtualLabs.any { it.id == "titration_burette" && it.isCompleted }
            return listOf(
                AchievementBadge(
                    id = "investigation_planner",
                    titleEn = "Investigation Planner",
                    titleAr = "مخطط التجارب",
                    descriptionEn = "Design an experiment with your own objective, materials, and variables.",
                    descriptionAr = "صمّم تجربة علمية بتحديد الهدف والمواد والمتغيرات بنفسك.",
                    isUnlocked = planDone,
                    progressLabel = if (planDone) "1/1" else "0/1"
                ),
                AchievementBadge(
                    id = "lab_explorer",
                    titleEn = "Lab Explorer",
                    titleAr = "مستكشف المختبر",
                    descriptionEn = "Complete interactive virtual chemistry labs.",
                    descriptionAr = "أكمل تجارب المختبر الافتراضي التفاعلية.",
                    isUnlocked = completedLabsCount >= 1,
                    progressLabel = "$completedLabsCount/5"
                ),
                AchievementBadge(
                    id = "safety_champion",
                    titleEn = "Safety Champion",
                    titleAr = "بطل السلامة",
                    descriptionEn = "Review and acknowledge virtual lab safety rules.",
                    descriptionAr = "اقرأ ووافق على قواعد السلامة المخبرية.",
                    isUnlocked = safetyDone,
                    progressLabel = if (safetyDone) "1/1" else "0/1"
                ),
                AchievementBadge(
                    id = "reaction_expert",
                    titleEn = "Reaction Expert",
                    titleAr = "خبير التفاعلات",
                    descriptionEn = "Score 80% or higher on a Grade 10 chemistry quiz.",
                    descriptionAr = "احصل على 80% فأكثر في اختبار الكيمياء.",
                    isUnlocked = bestQuizPercent >= 80,
                    progressLabel = "$bestQuizPercent%"
                ),
                AchievementBadge(
                    id = "unit_star",
                    titleEn = "Unit Star",
                    titleAr = "نجم الوحدة",
                    descriptionEn = "Complete 3 or more chemistry lessons.",
                    descriptionAr = "أكمل 3 دروس كيمياء أو أكثر.",
                    isUnlocked = completedLessonsCount >= 3,
                    progressLabel = "${completedLessonsCount.coerceAtMost(3)}/3"
                ),
                AchievementBadge(
                    id = "report_author",
                    titleEn = "Lab Chronicler",
                    titleAr = "موثق التقارير",
                    descriptionEn = "Save a local scientific lab report.",
                    descriptionAr = "احفظ تقرير تجربة علمي محلياً.",
                    isUnlocked = labReports.isNotEmpty(),
                    progressLabel = "${labReports.size}/1"
                ),
                AchievementBadge(
                    id = "game_city_champion",
                    titleEn = "Game City Champion",
                    titleAr = "بطل مدينة الألعاب",
                    descriptionEn = "Complete at least 3 different Chemistry City games.",
                    descriptionAr = "أكمل 3 ألعاب مختلفة في مدينة الكيمياء.",
                    isUnlocked = gamesPlayed >= 3,
                    progressLabel = "${gamesPlayed.coerceAtMost(3)}/3"
                ),
                AchievementBadge(
                    id = "titration_master",
                    titleEn = "Titration Precisionist",
                    titleAr = "متقن المعايرة",
                    descriptionEn = "Perform the Interactive Burette Acid-Base Titration lab.",
                    descriptionAr = "نفّذ تجربة المعايرة التفاعلية بالسحاحة.",
                    isUnlocked = titrationDone,
                    progressLabel = if (titrationDone) "1/1" else "0/1"
                )
            )
        }
}

class ChemViewModel(application: Application) : AndroidViewModel(application) {
    private val db = ChemDatabase.getInstance(application)
    private val repository = ChemRepository(db)
    private val settingsStore = SettingsStore(application)
    val audioEngine = ChemAudioEngine(application)
    private val cloudSyncStatus = MutableStateFlow<CloudSyncStatus>(CloudSyncStatus.Idle)

    private val selectedUnitFilter = MutableStateFlow("all")
    private val pendingOpenLessonId = MutableStateFlow<String?>(null)
    private val activeReportDraft = MutableStateFlow<LabReportEntity?>(null)
    private val isOnline = MutableStateFlow(NetworkStatusHelper.isInternetAvailable(application))

    val cloudGateway: CloudSyncGateway = ConfigurableCloudSyncGateway(
        configProvider = {
            val s = uiState.value.settings
            CloudSyncEndpointConfig(
                baseUrl = s.cloudSyncUrl,
                classCode = s.cloudSyncClassCode,
                authToken = s.cloudSyncToken
            )
        },
        payloadBuilder = {
            val snap = uiState.value
            ChemBackupHelper.buildJsonBackup(
                studentName = snap.settings.studentName,
                teacherName = snap.settings.teacherName,
                notes = snap.studyNotes,
                gameScores = snap.gameScores,
                quizAttempts = snap.quizAttempts,
                labReports = snap.labReports,
                assignments = snap.assignments,
                classCode = snap.settings.cloudSyncClassCode
            )
        },
        payloadApplier = { jsonRaw ->
            ChemBackupHelper.parseCloudSyncSnapshot(jsonRaw).map { parsed ->
                val merged = repository.applyCloudSyncSnapshot(parsed)
                "Merged $merged items for class ${parsed.classCode}"
            }
        },
        onlineChecker = {
            val onlineNow = NetworkStatusHelper.isInternetAvailable(getApplication())
            isOnline.value = onlineNow
            onlineNow
        }
    )

    private val coreCourseFlow = combine(
        settingsStore.settings,
        repository.units,
        repository.lessons,
        repository.lessonPlans,
        repository.quizQuestions
    ) { settings, units, lessons, plans, questions ->
        CoreCourseBundle(settings, units, lessons, plans, questions)
    }

    private val activityFlow = combine(
        repository.quizAttempts,
        repository.labReports,
        repository.virtualLabs,
        repository.students,
        repository.chatMessages
    ) { attempts, reports, labs, students, messages ->
        ActivityBundle(attempts, reports, labs, students, messages)
    }

    private val extendedActivityFlow = combine(
        repository.studyNotes,
        repository.gameScores,
        repository.assignments,
        repository.teacherClasses,
        combine(repository.savedCertificates, repository.dailyChallenges) { c, d -> c to d }
    ) { notes, games, assignments, classes, certsDaily ->
        ExtendedBundle(notes, games, assignments, classes, certsDaily.first, certsDaily.second)
    }

    private val audioPlaybackFlow = combine(
        combine(audioEngine.isSpeaking, audioEngine.activeTranscript) { spk, txt -> spk to txt },
        audioEngine.isPaused,
        audioEngine.englishVoiceStatus,
        audioEngine.arabicVoiceStatus,
        audioEngine.missingArabicAlert
    ) { speakingPair, paused, enStatus, arStatus, missingAr ->
        AudioPlaybackBundle(speakingPair.first, paused, speakingPair.second, enStatus, arStatus, missingAr)
    }

    private val audioStateFlow = combine(
        audioPlaybackFlow,
        combine(selectedUnitFilter, pendingOpenLessonId) { filter, lessonId -> filter to lessonId },
        activeReportDraft,
        isOnline,
        cloudSyncStatus
    ) { playback, filterPair, draft, online, sync ->
        AudioUiBundle(playback, filterPair.first, filterPair.second, draft, online, sync)
    }

    val uiState: StateFlow<ChemUiState> = combine(
        coreCourseFlow,
        activityFlow,
        extendedActivityFlow,
        audioStateFlow
    ) { core, act, ext, audio ->
        val s = core.settings
        audioEngine.updateAudioConfig(
            musicMuted = s.musicMuted,
            musicVolume = s.musicVolume,
            voiceMuted = s.voiceMuted,
            voiceVolume = s.voiceVolume,
            sfxMuted = s.sfxMuted,
            sfxVolume = s.sfxVolume
        )
        ChemUiState(
            settings = s,
            units = core.units,
            lessons = core.lessons,
            lessonPlans = core.plans,
            quizQuestions = core.questions,
            quizAttempts = act.attempts,
            labReports = act.reports,
            virtualLabs = act.labs,
            students = act.students,
            chatMessages = act.messages,
            studyNotes = ext.studyNotes,
            gameScores = ext.gameScores,
            assignments = ext.assignments,
            teacherClasses = ext.teacherClasses,
            savedCertificates = ext.savedCertificates,
            dailyChallenges = ext.dailyChallenges,
            isSpeaking = audio.playback.speaking,
            isAudioPaused = audio.playback.paused,
            currentTranscript = audio.playback.transcript,
            englishVoiceStatus = audio.playback.enStatus,
            arabicVoiceStatus = audio.playback.arStatus,
            missingArabicVoiceAlert = audio.playback.missingAr,
            isOnline = audio.online,
            selectedUnitFilter = audio.filter,
            pendingOpenLessonId = audio.pendingLessonId,
            activeReportDraft = audio.draft,
            cloudSyncStatus = audio.syncStatus
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ChemUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val cal = Calendar.getInstance()
            val todayKey = fmt.format(cal.time)
            cal.add(Calendar.DAY_OF_YEAR, -1)
            val yesterdayKey = fmt.format(cal.time)
            settingsStore.recordDailyStreak(todayKey, yesterdayKey)
        }
    }

    fun onAppForegroundChanged(inForeground: Boolean) {
        audioEngine.onAppForegroundChanged(inForeground)
        if (inForeground) audioEngine.refreshVoiceAvailability()
    }

    fun refreshConnectivity() {
        isOnline.value = NetworkStatusHelper.isInternetAvailable(getApplication())
    }

    // Settings
    fun completeOnboarding(asTeacher: Boolean) = viewModelScope.launch {
        settingsStore.setTeacherMode(asTeacher)
        settingsStore.setOnboardingDone(true)
    }

    fun reopenOnboarding() = viewModelScope.launch { settingsStore.setOnboardingDone(false) }
    fun toggleLanguage() = viewModelScope.launch { settingsStore.toggleLanguage() }
    fun setDarkMode(enabled: Boolean) = viewModelScope.launch { settingsStore.setDarkMode(enabled) }
    fun setTeacherMode(enabled: Boolean) = viewModelScope.launch { settingsStore.setTeacherMode(enabled) }
    fun setStudentName(name: String) = viewModelScope.launch { settingsStore.setStudentName(name) }
    fun setTeacherName(name: String) = viewModelScope.launch { settingsStore.setTeacherName(name) }
    fun setMusicMuted(muted: Boolean) = viewModelScope.launch { settingsStore.setMusicMuted(muted) }
    fun setMusicVolume(v: Float) = viewModelScope.launch { settingsStore.setMusicVolume(v) }
    fun setVoiceMuted(muted: Boolean) = viewModelScope.launch { settingsStore.setVoiceMuted(muted) }
    fun setVoiceVolume(v: Float) = viewModelScope.launch { settingsStore.setVoiceVolume(v) }
    fun setVoiceLanguage(pref: VoiceLanguagePref) = viewModelScope.launch { settingsStore.setVoiceLanguage(pref) }
    fun setSpeechRate(rate: Float) = viewModelScope.launch { settingsStore.setSpeechRate(rate) }
    fun setSfxMuted(muted: Boolean) = viewModelScope.launch { settingsStore.setSfxMuted(muted) }
    fun setSfxVolume(v: Float) = viewModelScope.launch { settingsStore.setSfxVolume(v) }
    fun setConfettiEnabled(enabled: Boolean) = viewModelScope.launch { settingsStore.setConfettiEnabled(enabled) }
    fun setAnimationsEnabled(enabled: Boolean) = viewModelScope.launch { settingsStore.setAnimationsEnabled(enabled) }
    fun setQuizDuration(sec: Int) = viewModelScope.launch { settingsStore.setQuizDuration(sec) }
    fun setPerQuestionTimer(sec: Int) = viewModelScope.launch { settingsStore.setPerQuestionTimer(sec) }

    // Accessibility & Support
    fun setHighContrastMode(enabled: Boolean) = viewModelScope.launch { settingsStore.setHighContrast(enabled) }
    fun setFontScale(scale: Float) = viewModelScope.launch { settingsStore.setFontScale(scale) }
    fun setSimplifiedReadingMode(enabled: Boolean) = viewModelScope.launch { settingsStore.setSimplifiedReading(enabled) }
    fun setExtraQuizTimeMultiplier(mult: Float) = viewModelScope.launch { settingsStore.setExtraQuizTimeMultiplier(mult) }
    fun setLastOpenedLessonId(id: String) = viewModelScope.launch { settingsStore.setLastLessonId(id) }
    fun setTeacherLockEnabled(enabled: Boolean) = viewModelScope.launch { settingsStore.setTeacherLockEnabled(enabled) }
    fun setTeacherPinCode(pin: String) = viewModelScope.launch { settingsStore.setTeacherPinCode(pin) }

    // Gemini Cloud AI & Cloud Classroom Sync
    fun setPreferCloudGemini(enabled: Boolean) = viewModelScope.launch {
        settingsStore.setPreferCloudGemini(enabled)
    }

    fun setCloudSyncConfig(url: String, classCode: String, token: String) = viewModelScope.launch {
        settingsStore.setCloudSyncConfig(url, classCode, token)
    }

    fun syncPushToCloud() = viewModelScope.launch {
        cloudSyncStatus.value = CloudSyncStatus.Syncing
        val result = cloudGateway.pushLocalProgress()
        result.onSuccess {
            val now = System.currentTimeMillis()
            settingsStore.setLastCloudSyncAt(now)
            cloudSyncStatus.value = CloudSyncStatus.Success(
                messageEn = "Uploaded classroom data (${uiState.value.settings.cloudSyncClassCode}) successfully ✓",
                messageAr = "تم رفع بيانات الشعبة (${uiState.value.settings.cloudSyncClassCode}) إلى السحابة بنجاح ✓"
            )
        }.onFailure { err ->
            cloudSyncStatus.value = CloudSyncStatus.Error(
                messageEn = err.message ?: "Cloud upload failed",
                messageAr = err.message ?: "تعذر رفع البيانات إلى السحابة"
            )
        }
    }

    fun syncPullFromCloud() = viewModelScope.launch {
        cloudSyncStatus.value = CloudSyncStatus.Syncing
        val result = cloudGateway.pullCourseUpdates()
        result.onSuccess {
            val now = System.currentTimeMillis()
            settingsStore.setLastCloudSyncAt(now)
            cloudSyncStatus.value = CloudSyncStatus.Success(
                messageEn = "Pulled and merged classroom updates (${uiState.value.settings.cloudSyncClassCode}) ✓",
                messageAr = "تم سحب ودمج تحديثات الشعبة (${uiState.value.settings.cloudSyncClassCode}) بنجاح ✓"
            )
        }.onFailure { err ->
            cloudSyncStatus.value = CloudSyncStatus.Error(
                messageEn = err.message ?: "Cloud pull failed",
                messageAr = err.message ?: "تعذر سحب البيانات من السحابة"
            )
        }
    }

    suspend fun askAiTeacher(
        query: String,
        simplifiedMode: Boolean,
        activeLessonId: String? = null,
        mode: TutorActionMode = TutorActionMode.NORMAL
    ): AiTeacherReply {
        refreshConnectivity()
        val snap = uiState.value
        val activeLesson = activeLessonId?.let { id -> snap.lessons.find { it.id == id } }
        val knownNames = (listOf(snap.settings.studentName) + snap.students.map { it.name })
            .map { it.trim() }
            .filter { it.isNotBlank() }
        return GeminiChemClient.askTutor(
            query = query,
            simplifiedMode = simplifiedMode,
            isOnline = snap.isOnline,
            preferCloudGemini = snap.settings.preferCloudGemini,
            lessons = snap.lessons,
            attempts = snap.quizAttempts,
            activeLesson = activeLesson,
            mode = mode,
            knownStudentNames = knownNames
        )
    }

    fun resetAllLocalData() = viewModelScope.launch {
        audioEngine.stopSpeaking()
        settingsStore.resetAll()
        repository.resetAllData()
    }

    fun setUnitFilter(unitId: String) {
        selectedUnitFilter.value = unitId
    }

    fun requestOpenLesson(lessonId: String) {
        val unitId = uiState.value.lessons.find { it.id == lessonId }?.unitId
        if (!unitId.isNullOrBlank()) {
            selectedUnitFilter.value = unitId
        }
        pendingOpenLessonId.value = lessonId
    }

    fun consumePendingLesson() {
        pendingOpenLessonId.value = null
    }

    // Course CRUD
    fun saveUnit(unit: UnitEntity) = viewModelScope.launch { repository.upsertUnit(unit) }
    fun deleteUnit(id: String) = viewModelScope.launch { repository.deleteUnit(id) }
    fun swapUnitOrder(a: UnitEntity, b: UnitEntity) = viewModelScope.launch { repository.swapUnitOrder(a, b) }

    fun toggleLessonCompletion(lesson: LessonEntity) = viewModelScope.launch {
        repository.toggleLessonCompletion(lesson)
        settingsStore.setLastLessonId(lesson.id)
    }

    fun completeLessonActivity(lesson: LessonEntity) = viewModelScope.launch {
        repository.markLessonActivityCompleted(lesson)
        settingsStore.setLastLessonId(lesson.id)
    }

    fun saveLesson(lesson: LessonEntity) = viewModelScope.launch { repository.upsertLesson(lesson) }
    fun swapLessonOrder(a: LessonEntity, b: LessonEntity) = viewModelScope.launch { repository.swapLessonOrder(a, b) }
    fun deleteLesson(id: String) = viewModelScope.launch { repository.deleteLesson(id) }

    // E-Book Notes & Bookmarks
    fun saveStudyNote(note: LessonStudyNoteEntity) = viewModelScope.launch { repository.upsertStudyNote(note) }

    // Game City
    fun recordGameScore(gameId: String, difficulty: String, score: Int, maxScore: Int, timeSec: Int) = viewModelScope.launch {
        repository.recordGameScore(gameId, difficulty, score, maxScore, timeSec)
    }

    // Lesson Plans CRUD
    fun saveLessonPlan(plan: LessonPlanEntity) = viewModelScope.launch { repository.upsertLessonPlan(plan) }
    fun deleteLessonPlan(id: Long) = viewModelScope.launch { repository.deleteLessonPlan(id) }

    // Quiz Bank & Attempts
    fun saveQuizQuestion(q: QuizQuestionEntity) = viewModelScope.launch { repository.upsertQuizQuestion(q) }
    fun deleteQuizQuestion(id: String) = viewModelScope.launch { repository.deleteQuizQuestion(id) }
    fun recordQuizAttempt(
        unitId: String,
        unitTitleEn: String,
        unitTitleAr: String,
        modeLabel: String,
        score: Int,
        totalQuestions: Int,
        configuredSeconds: Int,
        elapsedSeconds: Int,
        autoSubmitted: Boolean
    ) = viewModelScope.launch {
        repository.recordQuizAttempt(
            QuizAttemptEntity(
                unitId = unitId,
                unitTitleEn = unitTitleEn,
                unitTitleAr = unitTitleAr,
                modeLabel = modeLabel,
                score = score,
                totalQuestions = totalQuestions,
                configuredSeconds = configuredSeconds,
                elapsedSeconds = elapsedSeconds,
                autoSubmitted = autoSubmitted
            )
        )
    }

    // Virtual Labs
    fun updateVirtualLab(
        labId: String,
        transform: (VirtualLabProgressEntity) -> VirtualLabProgressEntity
    ) = viewModelScope.launch {
        repository.updateVirtualLabProgress(labId, transform)
    }

    // Lab Reports
    fun setReportDraft(report: LabReportEntity?) {
        activeReportDraft.value = report
    }

    fun saveLabReport(report: LabReportEntity, onSaved: (Long) -> Unit = {}) = viewModelScope.launch {
        val id = repository.saveLabReport(report)
        activeReportDraft.value = null
        onSaved(id)
    }

    fun deleteLabReport(id: Long) = viewModelScope.launch { repository.deleteLabReport(id) }

    // Student Roster & Classes & Assignments
    fun saveStudent(student: StudentProfileEntity) = viewModelScope.launch { repository.upsertStudent(student) }
    fun selectStudent(student: StudentProfileEntity) = viewModelScope.launch {
        repository.selectStudent(student.id)
        settingsStore.setStudentName(student.name)
    }
    fun deleteStudent(id: Long) = viewModelScope.launch { repository.deleteStudent(id) }

    fun saveClass(teacherClass: TeacherClassEntity) = viewModelScope.launch { repository.upsertClass(teacherClass) }
    fun deleteClass(id: Long) = viewModelScope.launch { repository.deleteClass(id) }

    fun saveAssignment(assignment: TeacherAssignmentEntity) = viewModelScope.launch { repository.upsertAssignment(assignment) }
    fun deleteAssignment(id: Long) = viewModelScope.launch { repository.deleteAssignment(id) }
    fun submitAssignment(assignment: TeacherAssignmentEntity, note: String) = viewModelScope.launch {
        repository.upsertAssignment(
            assignment.copy(isSubmitted = true, studentSubmissionText = note)
        )
    }

    // Certificates & Daily Challenge
    fun saveCertificateRecord(cert: SavedCertificateEntity) = viewModelScope.launch {
        repository.saveCertificateRecord(cert)
    }

    fun logDailyChallenge(questionId: String, answeredCorrectly: Boolean) = viewModelScope.launch {
        repository.logDailyChallenge(questionId, answeredCorrectly, if (answeredCorrectly) 40 else 15)
    }

    // Local Chat
    fun sendChatMessage(text: String) = viewModelScope.launch {
        val s = uiState.value.settings
        val role = if (s.isTeacherMode) "TEACHER" else "STUDENT"
        val sender = if (s.isTeacherMode) s.teacherName else s.studentName
        repository.sendLocalMessage(sender, role, text)
    }

    // Audio
    fun speakText(text: String) {
        val s = uiState.value.settings
        audioEngine.speak(text, s.language.isRtl, s.voiceLanguage, s.speechRate, s.voiceVolume)
    }

    fun playArabicClip(clip: ArabicIntroClip) {
        val s = uiState.value.settings
        audioEngine.playArabicClip(clip, s.voiceVolume)
    }

    fun previewEnglishVoice() {
        val s = uiState.value.settings
        audioEngine.previewEnglishVoice(s.speechRate, s.voiceVolume)
    }

    fun previewArabicVoice() {
        val s = uiState.value.settings
        audioEngine.previewArabicVoice(s.speechRate, s.voiceVolume)
    }

    fun dismissMissingArabicAlert() = audioEngine.dismissMissingArabicAlert()
    fun pauseOrResumeAudio() = audioEngine.pauseOrResumeSpeaking()
    fun replayAudio() = audioEngine.replayLast()
    fun stopAudio() = audioEngine.stopSpeaking()

    fun playFeedback(isPositive: Boolean) {
        val s = uiState.value.settings
        audioEngine.playSfx(isPositive)
        audioEngine.speakEncouragement(isPositive, s.language.isRtl, s.voiceLanguage, s.speechRate, s.voiceVolume)
    }

    fun playSfxOnly(isPositive: Boolean) = audioEngine.playSfx(isPositive)

    fun playLabSfx(type: LabSfxType) = audioEngine.playLabSfx(type)

    override fun onCleared() {
        super.onCleared()
        audioEngine.release()
    }
}

private data class CoreCourseBundle(
    val settings: UserSettings,
    val units: List<UnitEntity>,
    val lessons: List<LessonEntity>,
    val plans: List<LessonPlanEntity>,
    val questions: List<QuizQuestionEntity>
)

private data class ActivityBundle(
    val attempts: List<QuizAttemptEntity>,
    val reports: List<LabReportEntity>,
    val labs: List<VirtualLabProgressEntity>,
    val students: List<StudentProfileEntity>,
    val messages: List<LocalChatMessageEntity>
)

private data class ExtendedBundle(
    val studyNotes: List<LessonStudyNoteEntity>,
    val gameScores: List<GameScoreEntity>,
    val assignments: List<TeacherAssignmentEntity>,
    val teacherClasses: List<TeacherClassEntity>,
    val savedCertificates: List<SavedCertificateEntity>,
    val dailyChallenges: List<DailyChallengeLogEntity>
)

private data class AudioPlaybackBundle(
    val speaking: Boolean,
    val paused: Boolean,
    val transcript: String,
    val enStatus: VoiceDataStatus,
    val arStatus: VoiceDataStatus,
    val missingAr: Boolean
)

private data class AudioUiBundle(
    val playback: AudioPlaybackBundle,
    val filter: String,
    val pendingLessonId: String?,
    val draft: LabReportEntity?,
    val online: Boolean,
    val syncStatus: CloudSyncStatus
)
