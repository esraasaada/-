package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.TeacherAssignmentEntity
import com.example.domain.game.GameCityCatalog
import com.example.domain.lab.VirtualLabCatalog20
import com.example.domain.model.StudentRank
import com.example.ui.ChemUiState
import com.example.ui.components.CloudSyncPanel
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun StudentDashboardScreen(
    state: ChemUiState,
    onSubmitAssignment: (TeacherAssignmentEntity, String) -> Unit,
    onOpenUnit: (String) -> Unit,
    onOpenAiTeacher: () -> Unit,
    onSaveCloudSyncConfig: (url: String, classCode: String, token: String) -> Unit,
    onPushCloudSync: () -> Unit,
    onPullCloudSync: () -> Unit
) {
    val isArabic = state.settings.language.isRtl
    val rank = StudentRank.forXp(state.xpPoints)
    val nextRank = StudentRank.nextRank(rank)
    val rankProg = StudentRank.progressInRank(state.xpPoints)
    var noteDraft by remember { mutableStateOf("") }
    var attachedPhotoUri by remember { mutableStateOf<String?>(null) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) attachedPhotoUri = uri.toString()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (isArabic) "لوحة تحكم وإنجازات الطالب" else "Student Learning Dashboard",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        // 6-Rank Progression & Streak Card
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = ChemAmber, modifier = Modifier.size(28.dp))
                        Column {
                            Text(
                                text = "${if (isArabic) rank.titleAr else rank.titleEn} (Lvl ${rank.levelNumber}/6)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${state.xpPoints} XP" + (nextRank?.let { " → ${it.minXp} XP (${if (isArabic) it.titleAr else it.titleEn})" } ?: " • MAX RANK!"),
                                style = MaterialTheme.typography.labelMedium,
                                fontFamily = JetBrainsMonoFamily
                            )
                        }
                    }
                    Surface(color = ChemAmber.copy(alpha = 0.18f), shape = MaterialTheme.shapes.small) {
                        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = ChemAmber, modifier = Modifier.size(16.dp))
                            Text(" ${state.settings.streakDays}d", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                LinearProgressIndicator(
                    progress = { rankProg },
                    modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(50.dp))
                )

                // XP Breakdown Grid
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MiniStatBox(Modifier.weight(1f), if (isArabic) "الدروس" else "Lessons", "${state.completedLessonsCount}/${state.totalLessonsCount}")
                    MiniStatBox(Modifier.weight(1f), if (isArabic) "المختبرات" else "Labs", "${state.completedLabsCount}")
                    MiniStatBox(Modifier.weight(1f), if (isArabic) "الألعاب" else "Games", "${state.gameScores.size}")
                    MiniStatBox(Modifier.weight(1f), if (isArabic) "أفضل اختبار" else "Best Quiz", "${state.bestQuizPercent}%")
                }
            }
        }

        // Unit Mastery Bar Chart
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.TrendingUp, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(if (isArabic) "إتقان الوحدات الدراسية (1–5)" else "Unit Mastery Analytics (Units 1–5)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                val unitProgress = state.units.sortedBy { it.orderIndex }.map { u ->
                    val uLessons = state.lessons.filter { it.unitId == u.id }
                    val ratio = if (uLessons.isEmpty()) 0f else uLessons.count { it.isCompleted }.toFloat() / uLessons.size
                    u to ratio
                }
                Canvas(modifier = Modifier.fillMaxWidth().height(110.dp)) {
                    val count = unitProgress.size.coerceAtLeast(1)
                    val slotW = size.width / count
                    val barW = slotW * 0.48f
                    unitProgress.forEachIndexed { idx, (_, frac) ->
                        val left = idx * slotW + (slotW - barW) / 2f
                        drawRect(Color(0xFF94A3B8).copy(alpha = 0.22f), Offset(left, 8f), Size(barW, size.height - 16f))
                        val bh = ((size.height - 16f) * frac).coerceAtLeast(6f)
                        drawRect(Color(0xFF00838F), Offset(left, size.height - 8f - bh), Size(barW, bh))
                    }
                }
                unitProgress.forEach { (u, frac) ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isArabic) u.titleAr else u.titleEn, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                        Text("${(frac * 100).toInt()}%", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                    }
                }
                OutlinedButton(onClick = onOpenAiTeacher, modifier = Modifier.fillMaxWidth()) {
                    Text(if (isArabic) "اطلب خطة تقوية من المعلم الذكي" else "Get Smart Weak-Topic Study Plan")
                }
            }
        }

        // Assignments Assigned by Teacher + Submission
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.AssignmentTurnedIn, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text(if (isArabic) "واجبات المعلم (${state.assignments.size})" else "Teacher Assignments (${state.assignments.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }

                OutlinedTextField(
                    value = noteDraft,
                    onValueChange = { noteDraft = it },
                    label = { Text(if (isArabic) "ملاحظة تسليم الواجب" else "Submission Note / Summary") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedButton(
                        onClick = {
                            photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        }
                    ) {
                        Icon(Icons.Default.PhotoLibrary, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(if (isArabic) "إرفاق صورة تجربة" else "Attach Work Photo")
                    }
                    if (attachedPhotoUri != null) {
                        Text(if (isArabic) "تم إرفاق صورة ✓" else "Photo attached ✓", color = ChemEmerald, style = MaterialTheme.typography.labelMedium)
                    }
                }

                state.assignments.forEach { a ->
                    Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), shape = MaterialTheme.shapes.small) {
                        Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(if (isArabic) a.titleAr else a.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                val statusLabel = if (a.isSubmitted) (if (isArabic) "تم التسليم" else "SUBMITTED") else (if (isArabic) "قيد التنفيذ" else "PENDING")
                                Text("$statusLabel • ${a.differentiationTrack}", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, color = MaterialTheme.colorScheme.primary)
                            }
                            Text(if (isArabic) a.descriptionAr else a.descriptionEn, style = MaterialTheme.typography.bodySmall)
                            if (a.teacherGrade.isNotBlank() || a.teacherFeedback.isNotBlank()) {
                                Text(
                                    "${if (isArabic) "التقييم" else "Grade"}: ${a.teacherGrade} — ${a.teacherFeedback}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ChemEmerald,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (!a.isSubmitted) {
                                Button(
                                    onClick = {
                                        val note = buildString {
                                            append(noteDraft.ifBlank { if (isArabic) "تم إنجاز المهمة بنجاح" else "Completed and verified" })
                                            attachedPhotoUri?.let { append(" [Photo: $it]") }
                                        }
                                        onSubmitAssignment(a, note)
                                        noteDraft = ""
                                        attachedPhotoUri = null
                                    }
                                ) {
                                    Text(if (isArabic) "تسليم الواجب" else "Submit Assignment")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Bookmarked / Highlighted Study Notes
        val bookmarkedNotes = state.studyNotes.filter { it.isBookmarked || it.personalNote.isNotBlank() }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Bookmark, contentDescription = null, tint = ChemAmber)
                    Text(if (isArabic) "ملاحظاتي والإشارات المرجعية (${bookmarkedNotes.size})" else "Saved Study Notes & Bookmarks (${bookmarkedNotes.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                if (bookmarkedNotes.isEmpty()) {
                    Text(if (isArabic) "افتح أي درس لإضافة إشارة مرجعية أو ملاحظة خاصة بك." else "Open any lesson to save personal notes or bookmarks.", style = MaterialTheme.typography.bodySmall)
                } else {
                    bookmarkedNotes.forEach { n ->
                        val lesson = state.lessons.firstOrNull { it.id == n.lessonId }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            shape = MaterialTheme.shapes.small,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(if (isArabic) lesson?.titleAr ?: n.lessonId else lesson?.titleEn ?: n.lessonId, fontWeight = FontWeight.Bold)
                                    if (n.personalNote.isNotBlank()) Text(n.personalNote, style = MaterialTheme.typography.bodySmall)
                                }
                                if (lesson != null) {
                                    OutlinedButton(onClick = { onOpenUnit(lesson.unitId) }) { Text(if (isArabic) "فتح" else "Open") }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Chronological Learning Activity Log
        itemActivityCard@ run {
            data class FeedRow(val timeMs: Long, val title: String, val detail: String)
            val rows = buildList {
                state.quizAttempts.forEach { q ->
                    val pct = if (q.totalQuestions > 0) (q.score * 100) / q.totalQuestions else 0
                    add(
                        FeedRow(
                            q.timestamp,
                            if (isArabic) "اختبار: ${q.unitTitleAr}" else "Quiz: ${q.unitTitleEn}",
                            "${q.score}/${q.totalQuestions} ($pct%)"
                        )
                    )
                }
                state.labReports.forEach { r ->
                    add(
                        FeedRow(
                            r.updatedAt,
                            if (isArabic) "تقرير مختبر: ${r.title}" else "Lab Report: ${r.title}",
                            r.unitName
                        )
                    )
                }
                state.gameScores.forEach { g ->
                    val gameSpec = GameCityCatalog.byId[g.gameId]
                    val title = if (isArabic) (gameSpec?.titleAr ?: g.gameId) else (gameSpec?.titleEn ?: g.gameId)
                    add(
                        FeedRow(
                            g.lastPlayedAt,
                            if (isArabic) "لعبة: $title" else "Game: $title",
                            "${if (isArabic) "أفضل نتيجة" else "Best"} ${g.bestScore} ★${g.starsEarned} (${g.highestDifficulty})"
                        )
                    )
                }
                state.virtualLabs.filter { it.isCompleted || it.reactionRunCount > 0 }.forEach { l ->
                    val labSpec = VirtualLabCatalog20.byId[l.id]
                    val title = if (isArabic) (labSpec?.titleAr ?: l.id) else (labSpec?.titleEn ?: l.id)
                    add(
                        FeedRow(
                            l.updatedAt,
                            if (isArabic) "تجربة مختبر: $title" else "Virtual Lab: $title",
                            if (isArabic) "محاولات: ${l.reactionRunCount} • pH ${l.lastMeasuredPh}" else "Runs: ${l.reactionRunCount} • pH ${l.lastMeasuredPh}"
                        )
                    )
                }
            }.sortedByDescending { it.timeMs }.take(8)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isArabic) "سجل النشاط الزمني (${rows.size})" else "Chronological Activity Log (${rows.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (rows.isEmpty()) {
                        Text(
                            text = if (isArabic) "ابدأ بحل درس أو اختبار أو تجربة مختبر ليظهر سجل نشاطك هنا."
                            else "Complete a lesson, lab, game, or quiz to populate your learning timeline.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        val fmt = remember { SimpleDateFormat("MM-dd HH:mm", Locale.US) }
                        rows.forEach { item ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(item.title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                                        Text(item.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text(
                                        text = fmt.format(Date(item.timeMs)),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = JetBrainsMonoFamily,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        CloudSyncPanel(
            isArabic = isArabic,
            isDark = state.settings.isDarkMode,
            isOnline = state.isOnline,
            savedUrl = state.settings.cloudSyncUrl,
            savedClassCode = state.settings.cloudSyncClassCode,
            savedToken = state.settings.cloudSyncToken,
            lastSyncAt = state.settings.lastCloudSyncAt,
            syncStatus = state.cloudSyncStatus,
            onSaveSyncConfig = onSaveCloudSyncConfig,
            onPushSync = onPushCloudSync,
            onPullSync = onPullCloudSync
        )
    }
}

@Composable
private fun MiniStatBox(modifier: Modifier, label: String, value: String) {
    Surface(modifier = modifier, color = MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.small) {
        Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleSmall, fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.labelSmall)
        }
    }
}
