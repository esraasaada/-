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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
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
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.TeacherAssignmentEntity
import com.example.domain.game.GameCityCatalog
import com.example.domain.lab.LabCategory
import com.example.domain.lab.VirtualLabCatalog20
import com.example.domain.model.StudentRank
import com.example.ui.ChemUiState
import com.example.ui.components.CloudSyncPanel
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun StudentDashboardScreen(
    state: ChemUiState,
    onSubmitAssignment: (TeacherAssignmentEntity, String) -> Unit,
    onOpenUnit: (String) -> Unit,
    onOpenLesson: (String) -> Unit = {},
    onOpenAiTeacher: () -> Unit,
    onSaveCloudSyncConfig: (url: String, classCode: String, token: String) -> Unit,
    onPushCloudSync: () -> Unit,
    onPullCloudSync: () -> Unit,
    onPlayArabicIntro: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isArabic) "لوحة تحكم وإنجازات الطالب" else "Student Learning Dashboard",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            if (isArabic) {
                Spacer(Modifier.size(8.dp))
                OutlinedButton(
                    onClick = onPlayArabicIntro,
                    modifier = Modifier.testTag("dashboard_intro_audio_btn")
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

        // Resume Last Activity Card
        val resumeLesson = state.lessons.find { it.id == state.settings.lastOpenedLessonId }
            ?: state.lessons.firstOrNull { !it.isCompleted }
            ?: state.lessons.firstOrNull()
        if (resumeLesson != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth().testTag("dash_resume_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = if (isArabic) "استئناف آخر نشاط" else "Resume Last Activity",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "U${resumeLesson.unitOrder}.${resumeLesson.lessonOrder} • ${if (isArabic) resumeLesson.titleAr else resumeLesson.titleEn}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Button(
                        onClick = { onOpenLesson(resumeLesson.id) },
                        modifier = Modifier.testTag("dash_resume_btn")
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(if (isArabic) "متابعة" else "Continue")
                    }
                }
            }
        }

        // Real Completion-Based Learning Journey Map (Units 1-5)
        Card(modifier = Modifier.fillMaxWidth().testTag("dash_journey_map")) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isArabic) "خريطة رحلة التعلم الحقيقية (الوحدات 1–5)" else "Real Learning Journey Map (Units 1–5)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = if (isArabic) "يعتمد الإتقان على إتمام الدروس، اجتياز الاختبارات (≥60%)، وإكمال تجارب المختبر." else "Mastery tracks completed lessons, quiz scores (≥60%), and completed unit labs.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                val unitJourneyNodes = remember(state.units, state.lessons, state.quizAttempts, state.virtualLabs) {
                    state.units.sortedBy { it.orderIndex }.map { u ->
                        val uLessons = state.lessons.filter { it.unitId == u.id }
                        val doneLessons = uLessons.count { it.isCompleted }
                        val lessonFrac = if (uLessons.isEmpty()) 0f else doneLessons.toFloat() / uLessons.size
                        val unitLabCats = when (u.orderIndex) {
                            1, 2 -> setOf(LabCategory.ATOMS_BONDING)
                            3 -> setOf(LabCategory.REACTIONS_STOICH)
                            4 -> setOf(LabCategory.ACIDS_SOLUTIONS)
                            else -> setOf(LabCategory.THERMO_KINETICS, LabCategory.GASES_EQUILIBRIUM)
                        }
                        val unitLabIds = VirtualLabCatalog20.experiments.filter { it.category in unitLabCats }.map { it.id }.toSet()
                        val doneUnitLabs = state.virtualLabs.count { it.id in unitLabIds && it.isCompleted }
                        val labFrac = if (unitLabIds.isEmpty()) 0f else (doneUnitLabs.toFloat() / unitLabIds.size.coerceAtMost(3)).coerceAtMost(1f)
                        val bestUnitQuiz = state.quizAttempts
                            .filter { it.unitId == u.id && it.totalQuestions > 0 }
                            .maxOfOrNull { (it.score * 100) / it.totalQuestions } ?: 0
                        val quizPassed = bestUnitQuiz >= 60
                        val realScore = (lessonFrac * 0.55f + (if (quizPassed) 0.25f else (bestUnitQuiz / 100f) * 0.25f) + labFrac * 0.20f).coerceIn(0f, 1f)
                        val statusTag = when {
                            doneLessons == uLessons.size && uLessons.isNotEmpty() && quizPassed -> "MASTERED"
                            doneLessons > 0 || doneUnitLabs > 0 || bestUnitQuiz > 0 -> "IN_PROGRESS"
                            else -> "START"
                        }
                        Triple(u, realScore, "$doneLessons/${uLessons.size} • Quiz ${bestUnitQuiz}% • Labs $doneUnitLabs" to statusTag)
                    }
                }

                Canvas(modifier = Modifier.fillMaxWidth().height(105.dp)) {
                    val count = unitJourneyNodes.size.coerceAtLeast(1)
                    val slotW = size.width / count
                    val barW = slotW * 0.48f
                    unitJourneyNodes.forEachIndexed { idx, (_, frac, _) ->
                        val left = idx * slotW + (slotW - barW) / 2f
                        drawRect(Color(0xFF94A3B8).copy(alpha = 0.22f), Offset(left, 8f), Size(barW, size.height - 16f))
                        val bh = ((size.height - 16f) * frac).coerceAtLeast(6f)
                        val barColor = if (frac >= 0.78f) ChemEmerald else Color(0xFF00838F)
                        drawRect(barColor, Offset(left, size.height - 8f - bh), Size(barW, bh))
                    }
                }

                unitJourneyNodes.forEach { (u, frac, metaPair) ->
                    val (summaryMeta, statusTag) = metaPair
                    val badgeLabel = when (statusTag) {
                        "MASTERED" -> if (isArabic) "مُتقن ✓" else "Mastered ✓"
                        "IN_PROGRESS" -> if (isArabic) "قيد التقدم" else "In Progress"
                        else -> if (isArabic) "جاهز للبدء" else "Ready"
                    }
                    val badgeColor = when (statusTag) {
                        "MASTERED" -> ChemEmerald
                        "IN_PROGRESS" -> ChemAmber
                        else -> MaterialTheme.colorScheme.primary
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("U${u.orderIndex}", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    Text(if (isArabic) u.titleAr else u.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                }
                                Text(summaryMeta, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(badgeLabel, style = MaterialTheme.typography.labelSmall, color = badgeColor, fontWeight = FontWeight.Bold)
                            }
                            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("${(frac * 100).toInt()}%", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                                OutlinedButton(onClick = { onOpenUnit(u.id) }) {
                                    Text(if (isArabic) "فتح" else "Open", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
                OutlinedButton(onClick = onOpenAiTeacher, modifier = Modifier.fillMaxWidth()) {
                    Text(if (isArabic) "اطلب خطة تقوية من المعلم الذكي" else "Get Smart Weak-Topic Study Plan")
                }
            }
        }

        // 7-Day Weekly Activity Chart
        val weekBuckets = remember(state.quizAttempts, state.labReports, state.gameScores, state.virtualLabs, state.dailyChallenges) {
            val cal = Calendar.getInstance()
            cal.set(Calendar.HOUR_OF_DAY, 0)
            cal.set(Calendar.MINUTE, 0)
            cal.set(Calendar.SECOND, 0)
            cal.set(Calendar.MILLISECOND, 0)
            val dayFmt = SimpleDateFormat("EEE", Locale.US)
            val startToday = cal.timeInMillis
            val dayMs = 86_400_000L
            val timestamps = buildList {
                state.quizAttempts.forEach { add(it.timestamp) }
                state.labReports.forEach { add(it.updatedAt) }
                state.gameScores.forEach { add(it.lastPlayedAt) }
                state.virtualLabs.filter { it.reactionRunCount > 0 || it.isCompleted }.forEach { add(it.updatedAt) }
                state.dailyChallenges.forEach { add(it.completedAt) }
            }
            (6 downTo 0).map { offset ->
                val dayStart = startToday - offset * dayMs
                val dayEnd = dayStart + dayMs
                val count = timestamps.count { it in dayStart until dayEnd }
                val label = dayFmt.format(Date(dayStart))
                label to count
            }
        }
        Card(modifier = Modifier.fillMaxWidth().testTag("dash_weekly_chart")) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.CalendarToday, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text(
                        text = if (isArabic) "نشاط التعلم خلال آخر 7 أيام" else "7-Day Weekly Activity Chart",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                val maxActs = (weekBuckets.maxOfOrNull { it.second } ?: 1).coerceAtLeast(1)
                Canvas(modifier = Modifier.fillMaxWidth().height(92.dp)) {
                    val slotW = size.width / 7f
                    val barW = slotW * 0.46f
                    weekBuckets.forEachIndexed { idx, (_, cnt) ->
                        val left = idx * slotW + (slotW - barW) / 2f
                        drawRect(Color(0xFF94A3B8).copy(alpha = 0.2f), Offset(left, 6f), Size(barW, size.height - 12f))
                        val frac = cnt.toFloat() / maxActs
                        val bh = ((size.height - 12f) * frac).coerceAtLeast(if (cnt > 0) 10f else 4f)
                        val color = if (cnt > 0) Color(0xFF7C3AED) else Color(0xFF94A3B8).copy(alpha = 0.4f)
                        drawRect(color, Offset(left, size.height - 6f - bh), Size(barW, bh))
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    weekBuckets.forEach { (label, cnt) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("$cnt", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        // Spaced-Review Queue (Weak Topics + Due Review)
        val reviewLessons = remember(state.lessons, state.quizAttempts) {
            val weakUnitIds = state.quizAttempts
                .groupBy { it.unitId }
                .filter { (_, list) ->
                    val avg = list.map { if (it.totalQuestions == 0) 100 else (it.score * 100) / it.totalQuestions }.average()
                    avg < 75.0
                }
                .keys
            val prioritized = state.lessons.sortedWith(
                compareByDescending<com.example.data.local.LessonEntity> { it.unitId in weakUnitIds }
                    .thenBy { it.isCompleted }
                    .thenBy { it.unitOrder * 10 + it.lessonOrder }
            )
            prioritized.take(4)
        }
        Card(modifier = Modifier.fillMaxWidth().testTag("dash_spaced_review")) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Replay, contentDescription = null, tint = ChemAmber)
                    Text(
                        text = if (isArabic) "قائمة المراجعة المتباعدة المقترحة" else "Spaced-Review Queue",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                reviewLessons.forEach { lesson ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "U${lesson.unitOrder}.${lesson.lessonOrder}: ${if (isArabic) lesson.titleAr else lesson.titleEn}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (lesson.isCompleted) (if (isArabic) "مكتمل — مناسب للمراجعة الدورية" else "Completed — due for retention review")
                                    else (if (isArabic) "يوصى بمراجعته الآن" else "Recommended next study item"),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            OutlinedButton(onClick = { onOpenLesson(lesson.id) }) {
                                Text(if (isArabic) "مراجعة" else "Review")
                            }
                        }
                    }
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
                                    OutlinedButton(onClick = { onOpenLesson(lesson.id) }) { Text(if (isArabic) "فتح" else "Open") }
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
