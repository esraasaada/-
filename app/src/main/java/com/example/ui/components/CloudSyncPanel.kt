package com.example.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.ui.CloudSyncStatus
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CloudSyncPanel(
    isArabic: Boolean,
    isDark: Boolean,
    isOnline: Boolean,
    savedUrl: String,
    savedClassCode: String,
    savedToken: String,
    lastSyncAt: Long,
    syncStatus: CloudSyncStatus,
    onSaveSyncConfig: (url: String, classCode: String, token: String) -> Unit,
    onPushSync: () -> Unit,
    onPullSync: () -> Unit,
    modifier: Modifier = Modifier
) {
    val effectiveUrl = savedUrl.ifBlank { BuildConfig.CLOUD_SYNC_URL.trim() }
    val isConfigured = effectiveUrl.startsWith("https://", ignoreCase = true) && effectiveUrl.length > 10
    var urlInput by remember(savedUrl) { mutableStateOf(savedUrl) }
    var classCodeInput by remember(savedClassCode) { mutableStateOf(savedClassCode.ifBlank { "CHEM10A" }) }
    var tokenInput by remember(savedToken) { mutableStateOf(savedToken) }
    var showGuide by remember { mutableStateOf(false) }

    val borderCol = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, borderCol, MaterialTheme.shapes.medium),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (isConfigured && isOnline) Icons.Default.CloudDone else Icons.Default.CloudOff,
                        contentDescription = null,
                        tint = if (isConfigured && isOnline) ChemEmerald else ChemAmber
                    )
                    Column {
                        Text(
                            text = if (isArabic) "المزامنة السحابية (الطالب والمعلم)" else "Classroom Cloud Sync (Teacher & Student)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = when {
                                !isConfigured -> if (isArabic) "غير مُعدّ — يعمل التطبيق محلياً بـ Room" else "Not configured — running 100% offline locally"
                                !isOnline -> if (isArabic) "الشبكة متوقفة — التعديلات محفوظة محلياً" else "Device offline — edits stored locally safely"
                                else -> if (isArabic) "متصل بالخادم السحابي" else "Ready to Push/Pull classroom JSON snapshots"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = { showGuide = !showGuide }) {
                    Icon(
                        imageVector = if (showGuide) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (isArabic) "دليل الإعداد الخارجي" else "External setup guide"
                    )
                }
            }

            if (showGuide) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = MaterialTheme.shapes.small
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (isArabic) "متطلبات التفعيل الخارجي للمزامنة:" else "External Cloud Sync Setup Guide:",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = if (isArabic) {
                                "1. أنشئ نقطة نهاية HTTPS JSON (مثل Firebase Realtime DB أو Worker سحابي يقبل PUT و GET على /rooms/{code}.json).\n" +
                                    "2. أدخل رابط HTTPS أدناه (أو عرّف CLOUD_SYNC_URL في AI Studio Secrets).\n" +
                                    "3. شارك نفس رمز الشعبة (مثل CHEM10A) بين المعلم والطالب لرفع الواجبات وسحب النتائج بأمان."
                            } else {
                                "1. Deploy an HTTPS JSON endpoint (e.g., Firebase Realtime DB REST or Cloudflare Worker supporting PUT/GET at /rooms/{code}.json).\n" +
                                    "2. Paste the HTTPS base URL below (or set CLOUD_SYNC_URL in AI Studio Secrets).\n" +
                                    "3. Share the same Class Code (e.g. CHEM10A) between Teacher & Student to push assignments and pull submissions."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            OutlinedTextField(
                value = urlInput,
                onValueChange = { urlInput = it },
                label = { Text(if (isArabic) "رابط خادم المزامنة HTTPS" else "Cloud Sync HTTPS Base URL") },
                placeholder = { Text("https://your-sync-endpoint.example.com") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("cloud_sync_url_input")
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = classCodeInput,
                    onValueChange = { classCodeInput = it.uppercase() },
                    label = { Text(if (isArabic) "رمز الشعبة" else "Class Code") },
                    singleLine = true,
                    modifier = Modifier.weight(1f).testTag("cloud_sync_code_input")
                )
                OutlinedTextField(
                    value = tokenInput,
                    onValueChange = { tokenInput = it },
                    label = { Text(if (isArabic) "رمز الوصول (اختياري)" else "Bearer Token (opt)") },
                    singleLine = true,
                    modifier = Modifier.weight(1.3f)
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = { onSaveSyncConfig(urlInput, classCodeInput, tokenInput) },
                    modifier = Modifier.weight(1f).testTag("cloud_sync_save_btn")
                ) {
                    Text(if (isArabic) "حفظ الإعداد" else "Save Config", maxLines = 1)
                }
                Button(
                    onClick = {
                        onSaveSyncConfig(urlInput, classCodeInput, tokenInput)
                        onPushSync()
                    },
                    enabled = syncStatus !is CloudSyncStatus.Syncing,
                    modifier = Modifier.weight(1f).testTag("cloud_sync_push_btn")
                ) {
                    Icon(Icons.Default.CloudUpload, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isArabic) "رفع" else "Push", maxLines = 1)
                }
                OutlinedButton(
                    onClick = {
                        onSaveSyncConfig(urlInput, classCodeInput, tokenInput)
                        onPullSync()
                    },
                    enabled = syncStatus !is CloudSyncStatus.Syncing,
                    modifier = Modifier.weight(1f).testTag("cloud_sync_pull_btn")
                ) {
                    Icon(Icons.Default.CloudDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isArabic) "سحب" else "Pull", maxLines = 1)
                }
            }

            when (syncStatus) {
                is CloudSyncStatus.Syncing -> {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                        Text(
                            text = if (isArabic) "جاري الاتصال بخادم المزامنة..." else "Contacting cloud sync endpoint...",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
                is CloudSyncStatus.Success -> {
                    Text(
                        text = if (isArabic) syncStatus.messageAr else syncStatus.messageEn,
                        style = MaterialTheme.typography.labelMedium,
                        color = ChemEmerald,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                is CloudSyncStatus.Error -> {
                    Text(
                        text = if (isArabic) syncStatus.messageAr else syncStatus.messageEn,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                CloudSyncStatus.Idle -> Unit
            }

            if (lastSyncAt > 0L) {
                val stamp = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date(lastSyncAt))
                Text(
                    text = if (isArabic) "آخر مزامنة ناجحة: $stamp" else "Last synced: $stamp",
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = JetBrainsMonoFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
