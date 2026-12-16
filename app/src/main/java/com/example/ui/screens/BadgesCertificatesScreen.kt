package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.SavedCertificateEntity
import com.example.domain.model.TeacherAttribution
import com.example.ui.ChemUiState
import com.example.ui.components.AchievementBadgeEmblem
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.ChemGoldBright
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.utils.PdfExportHelper
import kotlinx.coroutines.delay
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

@Composable
fun BadgesCertificatesScreen(
    state: ChemUiState,
    strings: AppStrings,
    onUpdateStudentName: (String) -> Unit,
    onUpdateTeacherName: (String) -> Unit,
    onSaveCertificateRecord: (SavedCertificateEntity) -> Unit = {},
    onPlayArabicIntro: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isArabic = state.settings.language.isRtl
    val isDark = state.settings.isDarkMode
    val context = LocalContext.current
    var pendingCertFile by remember { mutableStateOf<File?>(null) }
    val unlockedCount = state.badges.count { it.isUnlocked }
    var showConfetti by remember { mutableStateOf(false) }

    LaunchedEffect(unlockedCount) {
        if (unlockedCount > 0 && state.settings.confettiEnabled) {
            showConfetti = true
            delay(2200L)
            showConfetti = false
        }
    }

    val saveCertLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val src = pendingCertFile
        if (uri != null && src != null) {
            val ok = PdfExportHelper.copyFileToUri(context, src, uri)
            Toast.makeText(
                context,
                if (ok) (if (isArabic) "تم حفظ الشهادة PDF" else "Certificate PDF saved")
                else (if (isArabic) "فشل حفظ الشهادة" else "Could not save certificate"),
                Toast.LENGTH_SHORT
            ).show()
        }
        pendingCertFile = null
    }

    var studentInput by remember(state.settings.studentName) { mutableStateOf(state.settings.studentName) }
    var teacherInput by remember(state.settings.teacherName) { mutableStateOf(state.settings.teacherName) }
    val certOptions = remember(state.units, isArabic) {
        listOf(
            "Grade 10 Chemistry Universe | كيمياء الصف العاشر",
            "Vinegar & Baking Soda Virtual Lab | تجربة الخل والبيكربونات",
            "Indicators & Dissolving Lab | تجربة الكواشف والذوبان"
        ) + state.units.map { "${it.titleEn} | ${it.titleAr}" }
    }
    var selectedCertTitle by remember(certOptions) { mutableStateOf(certOptions.first()) }
    val today = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()) }
    val certVerificationId = remember(studentInput, selectedCertTitle) {
        "CU-G10-${UUID.nameUUIDFromBytes("$studentInput|$selectedCertTitle|$today".toByteArray()).toString().take(8).uppercase()}"
    }
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Friendly Achievement Mascot + XP & 6-Rank Banner
            item {
                Card(
                    modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.large),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_student_celebration_light_1796294246404),
                            contentDescription = if (isArabic) "طالبة كيمياء ببشرة فاتحة تحتفل بكأس الإنجاز" else "Chemistry student celebrating an achievement award",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(78.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(18.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(strings.badgesTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            val rankTitle = if (isArabic) state.currentRank.titleAr else state.currentRank.titleEn
                            Text(
                                text = "$rankTitle (Lv.${state.explorerLevel}/6) • ${state.xpPoints} XP",
                                style = MaterialTheme.typography.bodyMedium,
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isArabic) "الأوسمة المفتوحة: $unlockedCount من ${state.badges.size}"
                                else "Badges earned: $unlockedCount of ${state.badges.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            if (isArabic) {
                                OutlinedButton(
                                    onClick = onPlayArabicIntro,
                                    modifier = Modifier.padding(top = 4.dp).testTag("badges_intro_audio_btn")
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "استمع للمقدمة",
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.size(6.dp))
                                    Text("استمع للمقدمة", maxLines = 1)
                                }
                            }
                        }
                        if (state.settings.confettiEnabled) {
                            OutlinedButton(onClick = { showConfetti = true }) {
                                Icon(Icons.Default.Celebration, contentDescription = "Celebrate", modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            items(state.badges, key = { it.id }) { badge ->
                Card(
                    modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(
                        containerColor = if (badge.isUnlocked) MaterialTheme.colorScheme.surface
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    )
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AchievementBadgeEmblem(
                            badgeId = badge.id,
                            isUnlocked = badge.isUnlocked
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(if (isArabic) badge.titleAr else badge.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(if (isArabic) badge.descriptionAr else badge.descriptionEn, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Surface(
                            color = (if (badge.isUnlocked) ChemEmerald else MaterialTheme.colorScheme.outline).copy(alpha = 0.18f),
                            shape = RoundedCornerShape(50.dp)
                        ) {
                            Text(
                                text = badge.progressLabel,
                                style = MaterialTheme.typography.labelLarge,
                                fontFamily = JetBrainsMonoFamily,
                                color = if (badge.isUnlocked) ChemEmerald else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            item {
                Text(strings.certificateTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    certOptions.forEach { opt ->
                        FilterChip(
                            selected = selectedCertTitle == opt,
                            onClick = { selectedCertTitle = opt },
                            label = { Text(opt.substringBefore("|").trim(), maxLines = 1) }
                        )
                    }
                }
            }

            // Light/Dark adaptive Certificate Card
            item {
                val certOuter = if (isDark) Color(0xFF081022) else Color(0xFFFDFEFF)
                val certInnerBrush = if (isDark) {
                    Brush.radialGradient(listOf(Color(0xFF14244A), Color(0xFF081022)))
                } else {
                    Brush.radialGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE7F8FA), Color(0xFFF2EEFE)))
                }
                val certTitleColor = if (isDark) Color.White else Color(0xFF0F2038)
                val certBrandColor = if (isDark) Color(0xFF00E5D4) else Color(0xFF007A74)
                val certStudentColor = if (isDark) ChemGoldBright else Color(0xFFB45309)
                val certMetaColor = if (isDark) Color(0xFF9D7BFF) else Color(0xFF5B48D6)

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = certOuter),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                            .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(18.dp))
                            .padding(6.dp)
                            .border(1.dp, ChemGold, RoundedCornerShape(14.dp))
                            .background(certInnerBrush, RoundedCornerShape(14.dp))
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = ChemGold, modifier = Modifier.size(40.dp))
                        Text("CHEMISTRY UNIVERSE | عالم الكيمياء", style = MaterialTheme.typography.labelLarge, color = certBrandColor, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        Text("Certificate of Completion • شهادة إتمام", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = certTitleColor, textAlign = TextAlign.Center)
                        Text(studentInput, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = certStudentColor, textAlign = TextAlign.Center)
                        Text(selectedCertTitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                        Text(
                            "${state.completedLessonsCount}/${state.totalLessonsCount} Lessons • Best Quiz: ${state.bestQuizPercent}% • Labs: ${state.completedLabsCount}",
                            style = MaterialTheme.typography.labelLarge,
                            color = certTitleColor,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "${TeacherAttribution.NAME_EN}  •  ${TeacherAttribution.NAME_AR}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = certMetaColor,
                            textAlign = TextAlign.Center
                        )
                        Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("$teacherInput • ID: $certVerificationId", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, color = certMetaColor)
                            Text(today, style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, color = certMetaColor)
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = studentInput,
                    onValueChange = {
                        studentInput = it
                        onUpdateStudentName(it)
                    },
                    label = { Text(strings.studentNameLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.size(8.dp))
                OutlinedTextField(
                    value = teacherInput,
                    onValueChange = {
                        teacherInput = it
                        onUpdateTeacherName(it)
                    },
                    label = { Text(strings.teacherNameLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.size(10.dp))
                val summaryStr = "${state.completedLessonsCount}/${state.totalLessonsCount} Lessons • Best Quiz: ${state.bestQuizPercent}% • Labs: ${state.completedLabsCount}"
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            onSaveCertificateRecord(
                                SavedCertificateEntity(
                                    certificateId = certVerificationId,
                                    studentName = studentInput,
                                    teacherName = teacherInput,
                                    achievementTitle = selectedCertTitle,
                                    scoreSummary = summaryStr,
                                    dateText = today
                                )
                            )
                            val file = PdfExportHelper.generateCertificatePdf(
                                context, studentInput, teacherInput, selectedCertTitle,
                                state.completedLessonsCount, state.totalLessonsCount, state.bestQuizPercent, state.completedLabsCount, certVerificationId
                            )
                            pendingCertFile = file
                            saveCertLauncher.launch("Chemistry_Certificate.pdf")
                        },
                        modifier = Modifier.weight(1f).testTag("export_certificate_pdf_btn")
                    ) {
                        Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(strings.exportPdf, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    OutlinedButton(
                        onClick = {
                            onSaveCertificateRecord(
                                SavedCertificateEntity(
                                    certificateId = certVerificationId,
                                    studentName = studentInput,
                                    teacherName = teacherInput,
                                    achievementTitle = selectedCertTitle,
                                    scoreSummary = summaryStr,
                                    dateText = today
                                )
                            )
                            val file = PdfExportHelper.generateCertificatePdf(
                                context, studentInput, teacherInput, selectedCertTitle,
                                state.completedLessonsCount, state.totalLessonsCount, state.bestQuizPercent, state.completedLabsCount, certVerificationId
                            )
                            PdfExportHelper.printPdf(context, file, "Chemistry_Certificate")
                        },
                        modifier = Modifier.weight(1f).testTag("print_certificate_pdf_btn")
                    ) {
                        Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(strings.printPdf, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    OutlinedButton(
                        onClick = {
                            onSaveCertificateRecord(
                                SavedCertificateEntity(
                                    certificateId = certVerificationId,
                                    studentName = studentInput,
                                    teacherName = teacherInput,
                                    achievementTitle = selectedCertTitle,
                                    scoreSummary = summaryStr,
                                    dateText = today
                                )
                            )
                            val file = PdfExportHelper.generateCertificatePdf(
                                context, studentInput, teacherInput, selectedCertTitle,
                                state.completedLessonsCount, state.totalLessonsCount, state.bestQuizPercent, state.completedLabsCount, certVerificationId
                            )
                            PdfExportHelper.sharePdf(context, file)
                        },
                        modifier = Modifier.weight(1f).testTag("share_certificate_pdf_btn")
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(strings.sharePdf, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }

            if (state.savedCertificates.isNotEmpty()) {
                item {
                    Text(
                        text = if (isArabic) "سجل الشهادات الإلكترونية الممنوحة (${state.savedCertificates.size})" else "Earned E-Certificates Vault (${state.savedCertificates.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(state.savedCertificates.sortedByDescending { it.issuedAt }, key = { "cert_${it.certificateId}" }) { saved ->
                    Card(
                        modifier = Modifier.fillMaxWidth().border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = ChemGold, modifier = Modifier.size(28.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(saved.achievementTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${saved.studentName} • ${saved.scoreSummary}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("ID: ${saved.certificateId} • ${saved.dateText}", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }

        CelebrationConfettiOverlay(visible = showConfetti && state.settings.confettiEnabled && state.settings.animationsEnabled)
    }
}
