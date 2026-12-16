package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "chem_universe_prefs")

enum class AppLanguage(val code: String, val isRtl: Boolean) {
    ENGLISH("en", false),
    ARABIC("ar", true)
}

enum class VoiceLanguagePref(val code: String) {
    AUTO("auto"),
    ENGLISH("en"),
    ARABIC("ar")
}

data class UserSettings(
    val hasCompletedOnboarding: Boolean = false,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val isDarkMode: Boolean = false,
    val highContrastMode: Boolean = false,
    val fontScale: Float = 1.0f,
    val simplifiedReadingMode: Boolean = false,
    val extraQuizTimeMultiplier: Float = 1.0f,
    val isTeacherMode: Boolean = false,
    val studentName: String = "Layla Al-Mansoor",
    val teacherName: String = "Mrs. Israa Abu Saada",
    val musicMuted: Boolean = false,
    val musicVolume: Float = 0.14f,
    val voiceMuted: Boolean = false,
    val voiceVolume: Float = 0.9f,
    val voiceLanguage: VoiceLanguagePref = VoiceLanguagePref.AUTO,
    val speechRate: Float = 0.90f,
    val sfxMuted: Boolean = false,
    val sfxVolume: Float = 0.6f,
    val confettiEnabled: Boolean = true,
    val animationsEnabled: Boolean = true,
    val quizDurationSeconds: Int = 120,
    val perQuestionTimerSeconds: Int = 0,
    val lastOpenedLessonId: String = "u1_l1",
    val streakDays: Int = 1,
    val lastActiveDay: String = "",
    val weeklyGoalLessons: Int = 5,
    val preferCloudGemini: Boolean = true,
    val cloudSyncUrl: String = "",
    val cloudSyncClassCode: String = "CHEM10A",
    val cloudSyncToken: String = "",
    val lastCloudSyncAt: Long = 0L,
    val teacherLockEnabled: Boolean = false,
    val teacherPinCode: String = "2026"
)

class SettingsStore(private val context: Context) {
    private object Keys {
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val LANGUAGE = stringPreferencesKey("language_code")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val SIMPLIFIED_READING = booleanPreferencesKey("simplified_reading_mode")
        val EXTRA_QUIZ_TIME = floatPreferencesKey("extra_quiz_time_mult")
        val TEACHER_MODE = booleanPreferencesKey("teacher_mode")
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val TEACHER_NAME = stringPreferencesKey("teacher_name")
        val MUSIC_MUTED = booleanPreferencesKey("music_muted")
        val MUSIC_VOLUME = floatPreferencesKey("music_volume")
        val VOICE_MUTED = booleanPreferencesKey("voice_muted")
        val VOICE_VOLUME = floatPreferencesKey("voice_volume")
        val VOICE_LANG = stringPreferencesKey("voice_lang")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val SFX_MUTED = booleanPreferencesKey("sfx_muted")
        val SFX_VOLUME = floatPreferencesKey("sfx_volume")
        val CONFETTI_ENABLED = booleanPreferencesKey("confetti_enabled")
        val ANIMATIONS_ENABLED = booleanPreferencesKey("animations_enabled")
        val QUIZ_DURATION = intPreferencesKey("quiz_duration_seconds")
        val PER_QUESTION_TIMER = intPreferencesKey("per_question_timer_seconds")
        val LAST_LESSON_ID = stringPreferencesKey("last_lesson_id")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_ACTIVE_DAY = stringPreferencesKey("last_active_day")
        val WEEKLY_GOAL = intPreferencesKey("weekly_goal_lessons")
        val PREFER_CLOUD_GEMINI = booleanPreferencesKey("prefer_cloud_gemini")
        val CLOUD_SYNC_URL = stringPreferencesKey("cloud_sync_url")
        val CLOUD_SYNC_CLASS_CODE = stringPreferencesKey("cloud_sync_class_code")
        val CLOUD_SYNC_TOKEN = stringPreferencesKey("cloud_sync_token")
        val LAST_CLOUD_SYNC_AT = longPreferencesKey("last_cloud_sync_at")
        val TEACHER_LOCK_ENABLED = booleanPreferencesKey("teacher_lock_enabled")
        val TEACHER_PIN_CODE = stringPreferencesKey("teacher_pin_code")
    }

    val settings: Flow<UserSettings> = context.dataStore.data.map { prefs ->
        val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.ENGLISH.code
        val voiceLangCode = prefs[Keys.VOICE_LANG] ?: VoiceLanguagePref.AUTO.code
        UserSettings(
            hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: false,
            language = if (langCode == AppLanguage.ARABIC.code) AppLanguage.ARABIC else AppLanguage.ENGLISH,
            isDarkMode = prefs[Keys.DARK_MODE] ?: false,
            highContrastMode = prefs[Keys.HIGH_CONTRAST] ?: false,
            fontScale = (prefs[Keys.FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.40f),
            simplifiedReadingMode = prefs[Keys.SIMPLIFIED_READING] ?: false,
            extraQuizTimeMultiplier = (prefs[Keys.EXTRA_QUIZ_TIME] ?: 1.0f).coerceIn(1.0f, 2.0f),
            isTeacherMode = prefs[Keys.TEACHER_MODE] ?: false,
            studentName = prefs[Keys.STUDENT_NAME] ?: "Layla Al-Mansoor",
            teacherName = normalizeTeacherName(prefs[Keys.TEACHER_NAME]),
            musicMuted = prefs[Keys.MUSIC_MUTED] ?: false,
            musicVolume = (prefs[Keys.MUSIC_VOLUME] ?: 0.14f).coerceIn(0f, 1f),
            voiceMuted = prefs[Keys.VOICE_MUTED] ?: false,
            voiceVolume = (prefs[Keys.VOICE_VOLUME] ?: 0.9f).coerceIn(0f, 1f),
            voiceLanguage = when (voiceLangCode) {
                "en" -> VoiceLanguagePref.ENGLISH
                "ar" -> VoiceLanguagePref.ARABIC
                else -> VoiceLanguagePref.AUTO
            },
            speechRate = (prefs[Keys.SPEECH_RATE] ?: 0.90f).coerceIn(0.6f, 1.4f),
            sfxMuted = prefs[Keys.SFX_MUTED] ?: false,
            sfxVolume = (prefs[Keys.SFX_VOLUME] ?: 0.6f).coerceIn(0f, 1f),
            confettiEnabled = prefs[Keys.CONFETTI_ENABLED] ?: true,
            animationsEnabled = prefs[Keys.ANIMATIONS_ENABLED] ?: true,
            quizDurationSeconds = (prefs[Keys.QUIZ_DURATION] ?: 120).coerceIn(30, 600),
            perQuestionTimerSeconds = (prefs[Keys.PER_QUESTION_TIMER] ?: 0).coerceIn(0, 120),
            lastOpenedLessonId = prefs[Keys.LAST_LESSON_ID] ?: "u1_l1",
            streakDays = (prefs[Keys.STREAK_DAYS] ?: 1).coerceAtLeast(1),
            lastActiveDay = prefs[Keys.LAST_ACTIVE_DAY] ?: "",
            weeklyGoalLessons = (prefs[Keys.WEEKLY_GOAL] ?: 5).coerceIn(1, 20),
            preferCloudGemini = prefs[Keys.PREFER_CLOUD_GEMINI] ?: true,
            cloudSyncUrl = prefs[Keys.CLOUD_SYNC_URL] ?: "",
            cloudSyncClassCode = prefs[Keys.CLOUD_SYNC_CLASS_CODE] ?: "CHEM10A",
            cloudSyncToken = prefs[Keys.CLOUD_SYNC_TOKEN] ?: "",
            lastCloudSyncAt = prefs[Keys.LAST_CLOUD_SYNC_AT] ?: 0L,
            teacherLockEnabled = prefs[Keys.TEACHER_LOCK_ENABLED] ?: false,
            teacherPinCode = prefs[Keys.TEACHER_PIN_CODE] ?: "2026"
        )
    }

    suspend fun setOnboardingDone(done: Boolean) = context.dataStore.edit { it[Keys.ONBOARDING_DONE] = done }

    suspend fun toggleLanguage() {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.LANGUAGE] ?: AppLanguage.ENGLISH.code
            prefs[Keys.LANGUAGE] = if (current == AppLanguage.ENGLISH.code) {
                AppLanguage.ARABIC.code
            } else {
                AppLanguage.ENGLISH.code
            }
        }
    }

    suspend fun setDarkMode(enabled: Boolean) = context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
    suspend fun setHighContrast(enabled: Boolean) = context.dataStore.edit { it[Keys.HIGH_CONTRAST] = enabled }
    suspend fun setFontScale(scale: Float) = context.dataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.40f) }
    suspend fun setSimplifiedReading(enabled: Boolean) = context.dataStore.edit { it[Keys.SIMPLIFIED_READING] = enabled }
    suspend fun setExtraQuizTimeMultiplier(mult: Float) = context.dataStore.edit { it[Keys.EXTRA_QUIZ_TIME] = mult.coerceIn(1.0f, 2.0f) }
    suspend fun setTeacherMode(enabled: Boolean) = context.dataStore.edit { it[Keys.TEACHER_MODE] = enabled }
    suspend fun setStudentName(name: String) = context.dataStore.edit { it[Keys.STUDENT_NAME] = name.ifBlank { "Grade 10 Student" } }
    suspend fun setTeacherName(name: String) = context.dataStore.edit { it[Keys.TEACHER_NAME] = name.ifBlank { "Mrs. Israa Abu Saada" } }
    suspend fun setMusicMuted(muted: Boolean) = context.dataStore.edit { it[Keys.MUSIC_MUTED] = muted }
    suspend fun setMusicVolume(volume: Float) = context.dataStore.edit { it[Keys.MUSIC_VOLUME] = volume.coerceIn(0f, 1f) }
    suspend fun setVoiceMuted(muted: Boolean) = context.dataStore.edit { it[Keys.VOICE_MUTED] = muted }
    suspend fun setVoiceVolume(volume: Float) = context.dataStore.edit { it[Keys.VOICE_VOLUME] = volume.coerceIn(0f, 1f) }
    suspend fun setVoiceLanguage(pref: VoiceLanguagePref) = context.dataStore.edit { it[Keys.VOICE_LANG] = pref.code }
    suspend fun setSpeechRate(rate: Float) = context.dataStore.edit { it[Keys.SPEECH_RATE] = rate.coerceIn(0.6f, 1.5f) }
    suspend fun setSfxMuted(muted: Boolean) = context.dataStore.edit { it[Keys.SFX_MUTED] = muted }
    suspend fun setSfxVolume(volume: Float) = context.dataStore.edit { it[Keys.SFX_VOLUME] = volume.coerceIn(0f, 1f) }
    suspend fun setConfettiEnabled(enabled: Boolean) = context.dataStore.edit { it[Keys.CONFETTI_ENABLED] = enabled }
    suspend fun setAnimationsEnabled(enabled: Boolean) = context.dataStore.edit { it[Keys.ANIMATIONS_ENABLED] = enabled }
    suspend fun setQuizDuration(seconds: Int) = context.dataStore.edit { it[Keys.QUIZ_DURATION] = seconds.coerceIn(30, 600) }
    suspend fun setPerQuestionTimer(seconds: Int) = context.dataStore.edit { it[Keys.PER_QUESTION_TIMER] = seconds.coerceIn(0, 120) }
    suspend fun setLastLessonId(lessonId: String) = context.dataStore.edit { it[Keys.LAST_LESSON_ID] = lessonId }
    suspend fun setWeeklyGoal(goal: Int) = context.dataStore.edit { it[Keys.WEEKLY_GOAL] = goal.coerceIn(1, 20) }

    suspend fun setPreferCloudGemini(enabled: Boolean) = context.dataStore.edit { it[Keys.PREFER_CLOUD_GEMINI] = enabled }
    suspend fun setCloudSyncConfig(url: String, classCode: String, token: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CLOUD_SYNC_URL] = url.trim()
            prefs[Keys.CLOUD_SYNC_CLASS_CODE] = classCode.trim().ifBlank { "CHEM10A" }
            prefs[Keys.CLOUD_SYNC_TOKEN] = token.trim()
        }
    }
    suspend fun setLastCloudSyncAt(epochMillis: Long) = context.dataStore.edit { it[Keys.LAST_CLOUD_SYNC_AT] = epochMillis }
    suspend fun setTeacherLockEnabled(enabled: Boolean) = context.dataStore.edit { it[Keys.TEACHER_LOCK_ENABLED] = enabled }
    suspend fun setTeacherPinCode(pin: String) = context.dataStore.edit {
        val cleaned = pin.filter { ch -> ch.isDigit() }.take(6)
        it[Keys.TEACHER_PIN_CODE] = if (cleaned.length >= 4) cleaned else "2026"
    }

    suspend fun recordDailyStreak(todayKey: String, yesterdayKey: String) {
        context.dataStore.edit { prefs ->
            val prevDay = prefs[Keys.LAST_ACTIVE_DAY] ?: ""
            if (prevDay == todayKey) return@edit
            val currentStreak = prefs[Keys.STREAK_DAYS] ?: 1
            prefs[Keys.STREAK_DAYS] = if (prevDay == yesterdayKey) currentStreak + 1 else 1
            prefs[Keys.LAST_ACTIVE_DAY] = todayKey
        }
    }

    suspend fun resetAll() = context.dataStore.edit { it.clear() }

    private fun normalizeTeacherName(stored: String?): String {
        val raw = stored?.trim().orEmpty()
        if (raw.isEmpty()) return "Mrs. Israa Abu Saada"
        val lower = raw.lowercase()
        return if ("faraj" in lower || "فرج" in raw) {
            "Mrs. Israa Abu Saada"
        } else {
            raw
        }
    }
}
