package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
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
    val isTeacherMode: Boolean = false,
    val studentName: String = "Layla Al-Mansoor",
    val teacherName: String = "Dr. Tariq Al-Hassan",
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
    val perQuestionTimerSeconds: Int = 0 // 0 = off, >0 = optional per-question limit
)

class SettingsStore(private val context: Context) {
    private object Keys {
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val LANGUAGE = stringPreferencesKey("language_code")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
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
    }

    val settings: Flow<UserSettings> = context.dataStore.data.map { prefs ->
        val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.ENGLISH.code
        val voiceLangCode = prefs[Keys.VOICE_LANG] ?: VoiceLanguagePref.AUTO.code
        UserSettings(
            hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: false,
            language = if (langCode == AppLanguage.ARABIC.code) AppLanguage.ARABIC else AppLanguage.ENGLISH,
            isDarkMode = prefs[Keys.DARK_MODE] ?: false,
            isTeacherMode = prefs[Keys.TEACHER_MODE] ?: false,
            studentName = prefs[Keys.STUDENT_NAME] ?: "Layla Al-Mansoor",
            teacherName = prefs[Keys.TEACHER_NAME] ?: "Dr. Tariq Al-Hassan",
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
            perQuestionTimerSeconds = (prefs[Keys.PER_QUESTION_TIMER] ?: 0).coerceIn(0, 120)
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
    suspend fun setTeacherMode(enabled: Boolean) = context.dataStore.edit { it[Keys.TEACHER_MODE] = enabled }
    suspend fun setStudentName(name: String) = context.dataStore.edit { it[Keys.STUDENT_NAME] = name.ifBlank { "Grade 10 Student" } }
    suspend fun setTeacherName(name: String) = context.dataStore.edit { it[Keys.TEACHER_NAME] = name.ifBlank { "Chemistry Teacher" } }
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

    suspend fun resetAll() = context.dataStore.edit { it.clear() }
}
