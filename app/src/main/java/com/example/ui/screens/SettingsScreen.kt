package com.example.ui.screens

import android.content.Intent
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
import androidx.compose.material.icons.filled.Animation
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Replay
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
import com.example.data.preferences.VoiceLanguagePref
import com.example.ui.ChemUiState
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald

@Composable
fun SettingsScreen(
    state: ChemUiState,
    strings: AppStrings,
    onToggleLanguage: () -> Unit,
    onSetDarkMode: (Boolean) -> Unit,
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
    onReopenWelcome: () -> Unit,
    onResetData: () -> Unit
) {
    val s = state.settings
    val isArabic = s.language.isRtl
    val isDark = s.isDarkMode
    val context = LocalContext.current
    var confirmReset by remember { mutableStateOf(false) }
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)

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
                            Text(strings.backgroundMusic, fontWeight = FontWeight.Bold)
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
