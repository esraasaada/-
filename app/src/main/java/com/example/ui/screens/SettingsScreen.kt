package com.example.ui.screens

import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Animation
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.audio.VoiceDataStatus
import com.example.data.ai.GeminiChemClient
import com.example.data.preferences.VoiceLanguagePref
import com.example.domain.model.TeacherAttribution
import com.example.ui.ChemUiState
import com.example.ui.components.CloudSyncPanel
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.utils.ChemBackupHelper

@Composable
fun SettingsScreen(
    state: ChemUiState,
    strings: AppStrings,
    onToggleLanguage: () -> Unit,
    onSetDarkMode: (Boolean) -> Unit,
    onSetHighContrast: (Boolean) -> Unit,
    onSetFontScale: (Float) -> Unit,
    onSetSimplifiedReading: (Boolean) -> Unit,
    onSetExtraQuizTime: (Float) -> Unit,
    onSetMusicMuted: (Boolean) -> Unit,
    onSetMusicVolume: (Float) -> Unit,
    onSetVoiceMuted: (Boolean) -> Unit,
    onSetVoiceVolume: (Float) -> Unit,
    onSetVoiceLanguage: (VoiceLanguagePref) -> Unit,
    onSetSpeechRate: (Float) -> Unit,
    onPreviewEnglishVoice: () -> Unit,
    onPreviewArabicVoice: () -> Unit,
    onSetSfxMuted: (Boolean) -> Unit,
    onSetSfxVolume: (Float) -> Unit,
    onSetConfetti: (Boolean) -> Unit,
    onSetAnimations: (Boolean) -> Unit,
    onSetPreferCloudGemini: (Boolean) -> Unit,
    onSaveCloudSyncConfig: (url: String, classCode: String, token: String) -> Unit,
    onPushCloudSync: () -> Unit,
    onPullCloudSync: () -> Unit,
    onReopenWelcome: () -> Unit,
    onResetData: () -> Unit,
    onSetTeacherLockEnabled: (Boolean) -> Unit = {},
    onSetTeacherPinCode: (String) -> Unit = {}
) {
    val s = state.settings
    val isArabic = s.language.isRtl
    val isDark = s.isDarkMode
    val context = LocalContext.current
    var confirmReset by remember { mutableStateOf(false) }
    var backupStatusText by remember { mutableStateOf("") }
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)

    val exportBackupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            val json = ChemBackupHelper.buildJsonBackup(
                studentName = s.studentName,
                teacherName = s.teacherName,
                notes = state.studyNotes,
                gameScores = state.gameScores,
                quizAttempts = state.quizAttempts,
                labReports = state.labReports,
                assignments = state.assignments,
                classCode = s.cloudSyncClassCode
            )
            val ok = runCatching {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                }
                true
            }.getOrDefault(false)
            backupStatusText = if (ok) {
                ChemBackupHelper.parseBackupSummary(json).getOrNull() ?: "Saved"
            } else {
                if (isArabic) "تعذر حفظ النسخة الاحتياطية" else "Backup save failed"
            }
            Toast.makeText(context, backupStatusText, Toast.LENGTH_SHORT).show()
        }
    }

    fun openTtsSettings() {
        runCatching {
            val intent = Intent("com.android.settings.TTS_SETTINGS").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = strings.settingsTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        // Language & Theme
        item {
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Translate, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(if (isArabic) "اللغة (العربية / الإنجليزية)" else "Language (English / Arabic)")
                        }
                        OutlinedButton(onClick = onToggleLanguage, modifier = Modifier.testTag("settings_lang_btn")) {
                            Text(if (isArabic) "العربية → EN" else "English → عربي")
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.DarkMode, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(if (isArabic) "الوضع الليلي (اختياري)" else "Dark Mode (Optional)")
                        }
                        Switch(
                            checked = s.isDarkMode,
                            onCheckedChange = onSetDarkMode,
                            modifier = Modifier.testTag("settings_dark_switch")
                        )
                    }
                }
            }
        }

        // Accessibility & Inclusive Education (POD / SOD Support)
        item {
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.AccessibilityNew, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            if (isArabic) "إمكانية الوصول والتعليم الدامج (POD/SOD)" else "Accessibility & Inclusive Support",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isArabic) "وضع التباين العالي" else "High Contrast Palette")
                        Switch(checked = s.highContrastMode, onCheckedChange = onSetHighContrast)
                    }

                    Text("${if (isArabic) "حجم الخط" else "Font Size Scale"}: ${"%.2f".format(s.fontScale)}x", style = MaterialTheme.typography.labelLarge)
                    Slider(value = s.fontScale, onValueChange = onSetFontScale, valueRange = 0.85f..1.40f)

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isArabic) "وضع القراءة المبسطة افتراضياً" else "Default Simplified Reading")
                        Switch(checked = s.simplifiedReadingMode, onCheckedChange = onSetSimplifiedReading)
                    }

                    Text(if (isArabic) "وقت الاختبار الإضافي (تسهيل)" else "Extra Quiz Timer Accommodation", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(1.0f to "1.0x", 1.5f to "1.5x", 2.0f to "2.0x").forEach { (mult, label) ->
                            FilterChip(
                                selected = kotlin.math.abs(s.extraQuizTimeMultiplier - mult) < 0.05f,
                                onClick = { onSetExtraQuizTime(mult) },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }
        }

        // Independent Background Music
        item {
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.MusicNote, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column {
                                Text(strings.backgroundMusic, fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (isArabic) "أصوات خلفية هادئة للمختبر (متوقفة افتراضياً)" else "Subtle lab ambient audio (off by default)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = !s.musicMuted,
                            onCheckedChange = { onSetMusicMuted(!it) },
                            modifier = Modifier.testTag("settings_music_switch")
                        )
                    }
                    Text("${strings.musicVolume}: ${(s.musicVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                    Slider(value = s.musicVolume, onValueChange = onSetMusicVolume, valueRange = 0f..1f)
                }
            }
        }

        // Independent Voice Narration + Separate AR/EN Previews & Voice Data Status
        item {
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(strings.voiceNarration, fontWeight = FontWeight.Bold)
                        }
                        Switch(
                            checked = !s.voiceMuted,
                            onCheckedChange = { onSetVoiceMuted(!it) },
                            modifier = Modifier.testTag("settings_voice_switch")
                        )
                    }
                    Text("${strings.voiceVolume}: ${(s.voiceVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                    Slider(value = s.voiceVolume, onValueChange = onSetVoiceVolume, valueRange = 0f..1f)

                    Text("${strings.narrationSpeed}: ${"%.2f".format(s.speechRate)}x", style = MaterialTheme.typography.labelLarge)
                    Slider(value = s.speechRate, onValueChange = onSetSpeechRate, valueRange = 0.70f..1.25f)

                    Text(strings.voiceLanguageLabel, style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            VoiceLanguagePref.AUTO to (if (isArabic) "تلقائي" else "Auto"),
                            VoiceLanguagePref.ENGLISH to "English",
                            VoiceLanguagePref.ARABIC to "العربية"
                        ).forEach { (pref, label) ->
                            FilterChip(
                                selected = s.voiceLanguage == pref,
                                onClick = { onSetVoiceLanguage(pref) },
                                label = { Text(label) }
                            )
                        }
                    }

                    // Separate English & Arabic Voice Previews
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = onPreviewEnglishVoice,
                            modifier = Modifier.weight(1f).testTag("preview_english_voice_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(strings.previewEnglishVoice, maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = onPreviewArabicVoice,
                            modifier = Modifier.weight(1f).testTag("preview_arabic_voice_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(strings.previewArabicVoice, maxLines = 1)
                        }
                    }

                    // Installed Voice Status Badges
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        VoiceStatusPill(
                            modifier = Modifier.weight(1f),
                            label = "EN",
                            status = state.englishVoiceStatus,
                            isArabic = isArabic
                        )
                        VoiceStatusPill(
                            modifier = Modifier.weight(1f),
                            label = "AR",
                            status = state.arabicVoiceStatus,
                            isArabic = isArabic
                        )
                    }

                    if (state.arabicVoiceStatus == VoiceDataStatus.MISSING_DATA) {
                        Surface(
                            color = ChemAmber.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Default.Warning, contentDescription = null, tint = ChemAmber, modifier = Modifier.size(18.dp))
                                    Text(strings.missingArabicVoiceTitle, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = ChemAmber)
                                }
                                Text(strings.missingArabicVoiceBody, style = MaterialTheme.typography.bodySmall)
                                OutlinedButton(onClick = { openTtsSettings() }) {
                                    Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(6.dp))
                                    Text(strings.openTtsSettingsBtn)
                                }
                            }
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = strings.ttsQualityDisclaimer,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // Independent Sound Effects + Confetti & Motion
        item {
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.GraphicEq, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                            Text(strings.soundEffects, fontWeight = FontWeight.Bold)
                        }
                        Switch(
                            checked = !s.sfxMuted,
                            onCheckedChange = { onSetSfxMuted(!it) },
                            modifier = Modifier.testTag("settings_sfx_switch")
                        )
                    }
                    Text("${strings.sfxVolume}: ${(s.sfxVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                    Slider(value = s.sfxVolume, onValueChange = onSetSfxVolume, valueRange = 0f..1f)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Celebration, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(strings.confettiToggle)
                        }
                        Switch(
                            checked = s.confettiEnabled,
                            onCheckedChange = onSetConfetti,
                            modifier = Modifier.testTag("settings_confetti_switch")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Animation, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(strings.animationsToggle)
                        }
                        Switch(
                            checked = s.animationsEnabled,
                            onCheckedChange = onSetAnimations,
                            modifier = Modifier.testTag("settings_anim_switch")
                        )
                    }
                }
            }
        }

        // Local JSON Backup & Teacher Credits
        item {
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.SaveAlt, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(if (isArabic) "نسخ احتياطي محلي (JSON)" else "Offline JSON Data Backup", fontWeight = FontWeight.Bold)
                    }
                    Text(
                        text = if (isArabic) "احفظ نسخة من ملاحظاتك ونتائج الألعاب والاختبارات وتقارير المختبر على جهازك."
                        else "Export your study notes, game scores, quiz attempts, and lab reports to a local JSON file.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedButton(
                        onClick = { exportBackupLauncher.launch("ChemistryUniverse_Backup.json") },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.SaveAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(6.dp))
                        Text(if (isArabic) "تصدير نسخة احتياطية JSON" else "Export JSON Backup")
                    }
                    if (backupStatusText.isNotBlank()) {
                        Text(backupStatusText, style = MaterialTheme.typography.labelSmall, color = ChemEmerald)
                    }
                }
            }
        }

        // Cloud Classroom Sync & Gemini Cloud AI Controls
        item {
            val geminiReady = remember { GeminiChemClient.isCloudAiReady() }
            val proxyReady = remember { GeminiChemClient.isProxyConfigured() }
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(if (isArabic) "الذكاء الاصطناعي السحابي (وكيل آمن)" else "Cloud AI Tutor (Secure Proxy / Gemini)", fontWeight = FontWeight.Bold)
                            Text(
                                text = when {
                                    proxyReady -> if (isArabic) "وكيل HTTPS آمن مفعّل بدون تخزين مفاتيح في APK ✓" else "HTTPS proxy configured cleanly without API keys in APK ✓"
                                    geminiReady -> if (isArabic) "اتصال Gemini مهيأ عبر Secrets ✓" else "Gemini connection configured via Secrets ✓"
                                    else -> if (isArabic) "يعمل المعلم الذكي محلياً 100% دون نت (أضف GEMINI_PROXY_URL للسحابة)" else "Works 100% offline locally (configure GEMINI_PROXY_URL for cloud proxy)"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(checked = s.preferCloudGemini, onCheckedChange = onSetPreferCloudGemini)
                    }
                }
            }
            Spacer(Modifier.size(10.dp))
            CloudSyncPanel(
                isArabic = isArabic,
                isDark = isDark,
                isOnline = state.isOnline,
                savedUrl = s.cloudSyncUrl,
                savedClassCode = s.cloudSyncClassCode,
                savedToken = s.cloudSyncToken,
                lastSyncAt = s.lastCloudSyncAt,
                syncStatus = state.cloudSyncStatus,
                onSaveSyncConfig = onSaveCloudSyncConfig,
                onPushSync = onPushCloudSync,
                onPullSync = onPullCloudSync
            )
        }

        item {
            var pinDraft by remember(s.teacherPinCode) { mutableStateOf(s.teacherPinCode) }
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                            Icon(Icons.Default.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column {
                                Text(if (isArabic) "قفل وضع المعلم برمز PIN" else "Teacher Mode PIN Lock", fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (isArabic) "تفعيل حماية دخول لوحة المعلم (الافتراضي: 2026)" else "Optional PIN protection for Teacher Studio (default: 2026)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = s.teacherLockEnabled,
                            onCheckedChange = onSetTeacherLockEnabled,
                            modifier = Modifier.testTag("settings_teacher_pin_switch")
                        )
                    }
                    if (s.teacherLockEnabled) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = pinDraft,
                                onValueChange = { if (it.length <= 8 && it.all(Char::isDigit)) pinDraft = it },
                                label = { Text(if (isArabic) "رمز PIN (4-8 أرقام)" else "Teacher PIN (4-8 digits)") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            Button(
                                enabled = pinDraft.length >= 4,
                                onClick = {
                                    onSetTeacherPinCode(pinDraft)
                                    Toast.makeText(
                                        context,
                                        if (isArabic) "تم تحديث رمز PIN للمعلم ✓" else "Teacher PIN updated ✓",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Text(if (isArabic) "حفظ" else "Save")
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.size(10.dp))
            Card(
                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.School, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Column {
                        Text(TeacherAttribution.HEADER_EN, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Text("${TeacherAttribution.NAME_EN}  |  ${TeacherAttribution.NAME_AR}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        // Welcome Screen & Safe Local Reset
        item {
            OutlinedButton(
                onClick = onReopenWelcome,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Replay, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text(if (isArabic) "عرض شاشة الترحيب واختيار الدور" else "Open Welcome & Role Screen")
            }
            Spacer(Modifier.size(10.dp))
            Button(
                onClick = { confirmReset = true },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("settings_reset_btn")
            ) {
                Icon(Icons.Default.DeleteForever, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text(strings.resetDataBtn)
            }
        }
    }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text(strings.resetDataConfirmTitle) },
            text = { Text(strings.resetDataConfirmBody) },
            confirmButton = {
                Button(
                    onClick = {
                        confirmReset = false
                        onResetData()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.testTag("confirm_reset_data_btn")
                ) {
                    Text(strings.resetDataBtn)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }
}

@Composable
private fun VoiceStatusPill(
    modifier: Modifier = Modifier,
    label: String,
    status: VoiceDataStatus,
    isArabic: Boolean
) {
    val text = when (status) {
        VoiceDataStatus.READY_OFFLINE -> if (isArabic) "$label: جاهز دون نت" else "$label: Offline Ready"
        VoiceDataStatus.READY_ONLINE_ONLY -> if (isArabic) "$label: صوت شبكي" else "$label: Network Voice"
        VoiceDataStatus.MISSING_DATA -> if (isArabic) "$label: غير مثبت" else "$label: Missing Data"
        VoiceDataStatus.CHECKING -> if (isArabic) "$label: فحص..." else "$label: Checking"
    }
    val tint = when (status) {
        VoiceDataStatus.READY_OFFLINE -> ChemEmerald
        VoiceDataStatus.MISSING_DATA -> ChemAmber
        else -> MaterialTheme.colorScheme.primary
    }
    Surface(
        modifier = modifier,
        color = tint.copy(alpha = 0.14f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = tint,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}
