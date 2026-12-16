package com.example.ui.screens

import android.os.SystemClock
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.SavedCertificateEntity
import com.example.domain.model.InvestigationCatalog
import com.example.ui.ChemUiState
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.components.QuizVisualDiagramCard
import com.example.ui.components.ZoomableVisualDialog
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.random.Random

private enum class QuizPhase { CONFIG, ACTIVE, RESULTS }

/**
 * Selects a balanced, randomized subset of quiz questions across units/lessons, DOK levels,
 * difficulty tiers, and visual diagram prompts.
 */
fun buildBalancedQuizQuestions(
    allQuestions: List<QuizQuestionEntity>,
    selectedUnitId: String,
    selectedLessonId: String = "all",
    dokFilter: String = "ALL",
    difficultyFilter: String = "ALL",
    quizTypeTag: String = "ASSESSMENT",
    random: Random = Random.Default
): List<QuizQuestionEntity> {
    val distinct = allQuestions.distinctBy { it.id }
    val unitPool = if (selectedUnitId == "all") distinct else distinct.filter { it.unitId == selectedUnitId }
    val lessonPool = if (selectedLessonId == "all") unitPool else unitPool.filter { it.lessonId == selectedLessonId }
    val baseUnitLesson = lessonPool.ifEmpty { unitPool.ifEmpty { distinct } }

    val dokPool = when (dokFilter) {
        "DOK1", "DOK2", "DOK3" -> baseUnitLesson.filter {
            it.dokLevel.equals(dokFilter, ignoreCase = true) ||
                dokFilter in it.explanationEn ||
                dokFilter in it.questionEn
        }
        else -> baseUnitLesson
    }.ifEmpty { baseUnitLesson }

    val diffPool = when (difficultyFilter) {
        "EASY", "MEDIUM", "HARD" -> dokPool.filter {
            it.difficultyLevel.equals(difficultyFilter, ignoreCase = true)
        }
        else -> dokPool
    }.ifEmpty { dokPool }

    fun QuizQuestionEntity.isVisualItem(): Boolean =
        visualAssetId.isNotBlank() || id.startsWith("q_vis_")

    fun QuizQuestionEntity.dokScore(): Int = when {
        dokLevel.equals("DOK3", ignoreCase = true) || "DOK3" in explanationEn -> 3
        dokLevel.equals("DOK2", ignoreCase = true) || "DOK2" in explanationEn -> 2
        else -> 1
    }

    val targetCount = when (quizTypeTag) {
        "PRE_TEST" -> 6
        "ADAPTIVE" -> 12
        else -> 15
    }

    if (quizTypeTag == "ADAPTIVE") {
        val buckets = diffPool.groupBy { it.dokScore() }
        val ordered = (buckets[1].orEmpty().shuffled(random).take(4) +
            buckets[2].orEmpty().shuffled(random).take(4) +
            buckets[3].orEmpty().shuffled(random).take(4))
        return if (ordered.size >= targetCount) ordered.take(targetCount)
        else (ordered + (diffPool - ordered.toSet()).shuffled(random)).distinctBy { it.id }.take(targetCount)
    }

    // Stratified round-robin sampling by unit (if all units) or lesson (if single unit)
    val strata = if (selectedUnitId == "all") {
        diffPool.groupBy { it.unitId }.values.map { it.shuffled(random).toMutableList() }
    } else {
        diffPool.groupBy { it.lessonId.ifBlank { it.unitId } }.values.map { it.shuffled(random).toMutableList() }
    }.shuffled(random)

    val picked = mutableListOf<QuizQuestionEntity>()
    val visualFirst = diffPool.filter { it.isVisualItem() }.shuffled(random).take(2)
    picked.addAll(visualFirst)
    val pickedIds = picked.map { it.id }.toMutableSet()

    var progressMade = true
    while (picked.size < targetCount && progressMade) {
        progressMade = false
        for (bucket in strata) {
            if (picked.size >= targetCount) break
            while (bucket.isNotEmpty()) {
                val candidate = bucket.removeAt(0)
                if (pickedIds.add(candidate.id)) {
                    picked.add(candidate)
                    progressMade = true
                    break
                }
            }
        }
    }
    return picked.take(targetCount)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizScreen(
    state: ChemUiState,
    strings: AppStrings,
    initialUnitId: String = "all",
    onSetDuration: (Int) -> Unit,
    onSetPerQuestionTimer: (Int) -> Unit,
    onRecordAttempt: (
        unitId: String,
        unitTitleEn: String,
        unitTitleAr: String,
        modeLabel: String,
        score: Int,
        totalQuestions: Int,
        configuredSeconds: Int,
        elapsedSeconds: Int,
        autoSubmitted: Boolean
    ) -> Unit,
    onSpeakText: (String) -> Unit,
    onPlayFeedback: (Boolean) -> Unit,
    onOpenUnit: (String) -> Unit = {},
    onOpenLesson: (String) -> Unit = {},
    onAwardCertificate: (SavedCertificateEntity) -> Unit = {},
    onOpenBadges: () -> Unit = {},
    onPlayArabicIntro: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isArabic = state.settings.language.isRtl
    var phase by rememberSaveable { mutableStateOf(QuizPhase.CONFIG) }
    LaunchedEffect(phase) {
        if (phase != QuizPhase.CONFIG) onStopAudio()
    }
    var isTimedMode by rememberSaveable { mutableStateOf(true) }
    var quizTypeTag by rememberSaveable { mutableStateOf("ASSESSMENT") } // PRE_TEST, POST_TEST, ASSESSMENT, ADAPTIVE
    var dokFilter by rememberSaveable { mutableStateOf("ALL") } // ALL, DOK1, DOK2, DOK3
    var difficultyFilter by rememberSaveable { mutableStateOf("ALL") } // ALL, EASY, MEDIUM, HARD
    var showMistakesOnly by rememberSaveable { mutableStateOf(false) }
    var selectedUnitId by rememberSaveable(initialUnitId) { mutableStateOf(initialUnitId) }
    var selectedLessonId by rememberSaveable(initialUnitId) { mutableStateOf("all") }
    var questions by remember { mutableStateOf<List<QuizQuestionEntity>>(emptyList()) }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var zoomVisual by remember { mutableStateOf<Pair<Int, String>?>(null) }
    var certAwardedForAttempt by rememberSaveable { mutableStateOf(false) }

    val selectedIndexAnswers = remember { mutableStateMapOf<Int, Int>() }
    val shortTextAnswers = remember { mutableStateMapOf<Int, String>() }
    val lockedQuestions = remember { mutableStateMapOf<Int, Boolean>() }

    val timeMult = state.settings.extraQuizTimeMultiplier.coerceIn(1f, 2f)
    val effectiveTotalSeconds = (state.settings.quizDurationSeconds * timeMult).roundToInt().coerceAtLeast(15)
    val effectivePerQSeconds = if (state.settings.perQuestionTimerSeconds > 0) {
        (state.settings.perQuestionTimerSeconds * timeMult).roundToInt()
    } else 0

    // Monotonic clock deadlines so timers stay accurate across pauses/screen changes
    var quizDeadlineMs by rememberSaveable { mutableLongStateOf(0L) }
    var quizStartMs by rememberSaveable { mutableLongStateOf(0L) }
    var questionDeadlineMs by rememberSaveable { mutableLongStateOf(0L) }
    var remainingSeconds by rememberSaveable { mutableIntStateOf(effectiveTotalSeconds) }
    var qRemainingSeconds by rememberSaveable { mutableIntStateOf(effectivePerQSeconds) }
    var autoSubmitted by rememberSaveable { mutableStateOf(false) }
    var showConfetti by remember { mutableStateOf(false) }

    fun usesTextInput(q: QuizQuestionEntity): Boolean =
        q.questionType == "SHORT_ANSWER" || q.optionsEn.isBlank()

    fun isQuestionCorrect(idx: Int): Boolean {
        val q = questions.getOrNull(idx) ?: return false
        return if (usesTextInput(q)) {
            val userText = InvestigationCatalog.normalizeChemAnswer(shortTextAnswers[idx] ?: "")
            val accepted = q.correctAnswer.split("|").map { InvestigationCatalog.normalizeChemAnswer(it) }
            userText.isNotBlank() && accepted.any { it == userText }
        } else {
            selectedIndexAnswers[idx]?.toString() == q.correctAnswer.trim()
        }
    }

    fun submitNow(timedOut: Boolean) {
        if (phase != QuizPhase.ACTIVE) return
        val score = questions.indices.count { isQuestionCorrect(it) }
        val elapsed = ((SystemClock.elapsedRealtime() - quizStartMs) / 1000L).toInt().coerceAtLeast(1)
        val unitObj = state.units.find { it.id == selectedUnitId }
        val lessonObj = state.lessons.find { it.id == selectedLessonId }
        val uTitleEn = when {
            lessonObj != null -> lessonObj.titleEn
            unitObj != null -> unitObj.titleEn
            else -> "All Grade 10 Units"
        }
        val uTitleAr = when {
            lessonObj != null -> lessonObj.titleAr
            unitObj != null -> unitObj.titleAr
            else -> "جميع وحدات الصف العاشر"
        }
        autoSubmitted = timedOut
        phase = QuizPhase.RESULTS
        showConfetti = state.settings.confettiEnabled && score > 0
        onRecordAttempt(
            selectedUnitId,
            uTitleEn,
            uTitleAr,
            if (isTimedMode) quizTypeTag else "PRACTICE",
            score,
            questions.size,
            if (isTimedMode) effectiveTotalSeconds else 0,
            elapsed,
            timedOut
        )
        onPlayFeedback(score * 2 >= questions.size)
    }

    // Accurate monotonic timer ticker
    LaunchedEffect(phase, isTimedMode, quizDeadlineMs, questionDeadlineMs, currentIndex) {
        if (phase == QuizPhase.ACTIVE && isTimedMode) {
            while (phase == QuizPhase.ACTIVE) {
                val now = SystemClock.elapsedRealtime()
                val remTotal = ((quizDeadlineMs - now + 999L) / 1000L).toInt().coerceAtLeast(0)
                remainingSeconds = remTotal
                if (remTotal <= 0) {
                    submitNow(timedOut = true)
                    break
                }
                if (effectivePerQSeconds > 0) {
                    val remQ = ((questionDeadlineMs - now + 999L) / 1000L).toInt().coerceAtLeast(0)
                    qRemainingSeconds = remQ
                    if (remQ <= 0) {
                        lockedQuestions[currentIndex] = true
                        if (currentIndex < questions.lastIndex) {
                            currentIndex += 1
                            questionDeadlineMs = SystemClock.elapsedRealtime() + effectivePerQSeconds * 1000L
                        } else {
                            submitNow(timedOut = true)
                            break
                        }
                    }
                }
                delay(250L)
            }
        }
    }

    LaunchedEffect(showConfetti, phase) {
        if (showConfetti && phase == QuizPhase.ACTIVE) {
            delay(1800L)
            showConfetti = false
        }
    }

    // Auto-issue instant E-Certificate when student passes (>= 80%)
    LaunchedEffect(phase, questions) {
        if (phase == QuizPhase.RESULTS && questions.isNotEmpty() && !certAwardedForAttempt) {
            val score = questions.indices.count { isQuestionCorrect(it) }
            val pct = (score * 100) / questions.size
            if (pct >= 80) {
                certAwardedForAttempt = true
                val unitObj = state.units.find { it.id == selectedUnitId }
                val scopeLabel = unitObj?.let { "${it.titleEn} | ${it.titleAr}" }
                    ?: "Grade 10 Chemistry Mastery Quiz | اختبار إتقان كيمياء الصف العاشر"
                val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                val certId = "CU-G10-QZ-${System.currentTimeMillis().toString().takeLast(6)}"
                onAwardCertificate(
                    SavedCertificateEntity(
                        certificateId = certId,
                        studentName = state.settings.studentName,
                        teacherName = state.settings.teacherName,
                        achievementTitle = scopeLabel,
                        scoreSummary = "$score/${questions.size} ($pct%) • $quizTypeTag",
                        dateText = today
                    )
                )
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (phase) {
                QuizPhase.CONFIG -> {
                    val unitLessons = remember(state.lessons, selectedUnitId) {
                        if (selectedUnitId == "all") emptyList()
                        else state.lessons.filter { it.unitId == selectedUnitId }.sortedBy { it.lessonOrder }
                    }
                    val previewCount = remember(state.quizQuestions, selectedUnitId, selectedLessonId, dokFilter, difficultyFilter) {
                        val d = state.quizQuestions.distinctBy { it.id }
                        val u = if (selectedUnitId == "all") d else d.filter { it.unitId == selectedUnitId }
                        val l = if (selectedLessonId == "all") u else u.filter { it.lessonId == selectedLessonId }
                        val k = if (dokFilter == "ALL") l else l.filter { it.dokLevel.equals(dokFilter, true) || dokFilter in it.explanationEn }
                        val f = if (difficultyFilter == "ALL") k else k.filter { it.difficultyLevel.equals(difficultyFilter, true) }
                        f.size
                    }

                    Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(strings.quizConfigTitle, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                if (isArabic) {
                                    OutlinedButton(
                                        onClick = onPlayArabicIntro,
                                        modifier = Modifier.padding(end = 8.dp).testTag("quiz_intro_audio_btn")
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
                                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(10.dp)) {
                                    Text(
                                        text = if (isArabic) "${state.quizQuestions.size} سؤال" else "${state.quizQuestions.size} Qs",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = isTimedMode && quizTypeTag == "ASSESSMENT",
                                    onClick = { isTimedMode = true; quizTypeTag = "ASSESSMENT" },
                                    label = { Text(strings.quizModeAssessment) },
                                    modifier = Modifier.testTag("quiz_mode_timed")
                                )
                                FilterChip(
                                    selected = !isTimedMode,
                                    onClick = { isTimedMode = false; quizTypeTag = "PRACTICE" },
                                    label = { Text(strings.quizModePractice) },
                                    modifier = Modifier.testTag("quiz_mode_practice")
                                )
                                FilterChip(
                                    selected = isTimedMode && quizTypeTag == "PRE_TEST",
                                    onClick = { isTimedMode = true; quizTypeTag = "PRE_TEST" },
                                    label = { Text(if (isArabic) "اختبار قبلي" else "Pre-Test") }
                                )
                                FilterChip(
                                    selected = isTimedMode && quizTypeTag == "POST_TEST",
                                    onClick = { isTimedMode = true; quizTypeTag = "POST_TEST" },
                                    label = { Text(if (isArabic) "اختبار بعدي" else "Post-Test") }
                                )
                                FilterChip(
                                    selected = quizTypeTag == "ADAPTIVE",
                                    onClick = { isTimedMode = true; quizTypeTag = "ADAPTIVE" },
                                    label = { Text(if (isArabic) "تكيّفي ذكي" else "Adaptive") }
                                )
                            }

                            Text(if (isArabic) "مستوى التفكير (DOK)" else "Depth of Knowledge (DOK)", style = MaterialTheme.typography.labelLarge)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(
                                    "ALL" to (if (isArabic) "الكل (1–3)" else "All (1–3)"),
                                    "DOK1" to "DOK 1",
                                    "DOK2" to "DOK 2",
                                    "DOK3" to (if (isArabic) "تحدي DOK 3" else "DOK 3")
                                ).forEach { (key, label) ->
                                    FilterChip(selected = dokFilter == key, onClick = { dokFilter = key }, label = { Text(label) })
                                }
                            }

                            Text(if (isArabic) "مستوى الصعوبة" else "Difficulty Tier", style = MaterialTheme.typography.labelLarge)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(
                                    "ALL" to (if (isArabic) "الكل" else "All"),
                                    "EASY" to (if (isArabic) "سهل" else "Easy"),
                                    "MEDIUM" to (if (isArabic) "متوسط" else "Medium"),
                                    "HARD" to (if (isArabic) "متقدم" else "Hard")
                                ).forEach { (key, label) ->
                                    FilterChip(selected = difficultyFilter == key, onClick = { difficultyFilter = key }, label = { Text(label) })
                                }
                            }

                            Text(strings.selectUnitTopic, style = MaterialTheme.typography.labelLarge)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = selectedUnitId == "all",
                                    onClick = { selectedUnitId = "all"; selectedLessonId = "all" },
                                    label = { Text(strings.allUnits) }
                                )
                                state.units.forEach { u ->
                                    FilterChip(
                                        selected = selectedUnitId == u.id,
                                        onClick = { selectedUnitId = u.id; selectedLessonId = "all" },
                                        label = { Text("U${u.orderIndex}") }
                                    )
                                }
                            }

                            if (unitLessons.isNotEmpty()) {
                                Text(if (isArabic) "تصفية حسب الدرس" else "Filter by Lesson", style = MaterialTheme.typography.labelLarge)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    FilterChip(
                                        selected = selectedLessonId == "all",
                                        onClick = { selectedLessonId = "all" },
                                        label = { Text(if (isArabic) "كل دروس الوحدة" else "All Lessons") }
                                    )
                                    unitLessons.forEach { l ->
                                        FilterChip(
                                            selected = selectedLessonId == l.id,
                                            onClick = { selectedLessonId = l.id },
                                            label = { Text("L${l.lessonOrder}: ${(if (isArabic) l.titleAr else l.titleEn).take(14)}") }
                                        )
                                    }
                                }
                            }

                            if (isTimedMode) {
                                Text(strings.timerDuration, style = MaterialTheme.typography.labelLarge)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(30, 60, 120, 180, 300).forEach { sec ->
                                        val label = if (sec < 60) "${sec}s" else "${sec / 60}m"
                                        FilterChip(
                                            selected = state.settings.quizDurationSeconds == sec,
                                            onClick = { onSetDuration(sec) },
                                            label = { Text(label) },
                                            modifier = Modifier.testTag("quiz_timer_${sec}s")
                                        )
                                    }
                                }

                                Text(strings.perQuestionTimer, style = MaterialTheme.typography.labelLarge)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(0, 15, 30, 45).forEach { sec ->
                                        FilterChip(
                                            selected = state.settings.perQuestionTimerSeconds == sec,
                                            onClick = { onSetPerQuestionTimer(sec) },
                                            label = { Text(if (sec == 0) (if (isArabic) "بدون" else "Off") else "${sec}s") }
                                        )
                                    }
                                }

                                if (timeMult > 1.01f) {
                                    Surface(color = ChemEmerald.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
                                        Text(
                                            text = if (isArabic) "الوقت الإضافي مفعل: ×$timeMult (${effectiveTotalSeconds}ث)"
                                            else "Extra Time Accommodation Active: ×$timeMult (${effectiveTotalSeconds}s)",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = ChemEmerald,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }

                            Text(
                                text = if (isArabic) "الأسئلة المتاحة وفق التصفية: $previewCount" else "Matching questions in bank: $previewCount",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Button(
                                onClick = {
                                    questions = buildBalancedQuizQuestions(
                                        allQuestions = state.quizQuestions,
                                        selectedUnitId = selectedUnitId,
                                        selectedLessonId = selectedLessonId,
                                        dokFilter = dokFilter,
                                        difficultyFilter = difficultyFilter,
                                        quizTypeTag = quizTypeTag
                                    )
                                    selectedIndexAnswers.clear()
                                    shortTextAnswers.clear()
                                    lockedQuestions.clear()
                                    currentIndex = 0
                                    autoSubmitted = false
                                    certAwardedForAttempt = false
                                    showConfetti = false
                                    showMistakesOnly = false
                                    val now = SystemClock.elapsedRealtime()
                                    quizStartMs = now
                                    quizDeadlineMs = now + effectiveTotalSeconds * 1000L
                                    questionDeadlineMs = now + effectivePerQSeconds * 1000L
                                    remainingSeconds = effectiveTotalSeconds
                                    qRemainingSeconds = effectivePerQSeconds
                                    phase = QuizPhase.ACTIVE
                                },
                                enabled = state.quizQuestions.isNotEmpty(),
                                modifier = Modifier.fillMaxWidth().testTag("start_quiz_btn")
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(Modifier.size(8.dp))
                                Text(strings.startQuiz)
                            }
                        }
                    }
                }

                QuizPhase.ACTIVE -> {
                    val q = questions.getOrNull(currentIndex)
                    if (q != null) {
                        if (isTimedMode) {
                            val totalSecs = effectiveTotalSeconds.coerceAtLeast(1)
                            val timerColor = when {
                                remainingSeconds <= 15 -> ChemAcidRed
                                remainingSeconds <= 30 -> ChemAmber
                                else -> MaterialTheme.colorScheme.primary
                            }
                            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text("${currentIndex + 1} / ${questions.size}", style = MaterialTheme.typography.titleMedium, fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Default.Timer, contentDescription = null, tint = timerColor)
                                            Text(
                                                text = "${strings.timeRemaining}: %02d:%02d".format(remainingSeconds / 60, remainingSeconds % 60),
                                                style = MaterialTheme.typography.titleMedium,
                                                fontFamily = JetBrainsMonoFamily,
                                                fontWeight = FontWeight.Bold,
                                                color = timerColor,
                                                modifier = Modifier.testTag("quiz_timer_text")
                                            )
                                        }
                                    }
                                    LinearProgressIndicator(
                                        progress = { remainingSeconds.toFloat() / totalSecs },
                                        color = timerColor,
                                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50.dp))
                                    )
                                    if (effectivePerQSeconds > 0) {
                                        Text(
                                            text = if (isArabic) "مؤقت السؤال: ${qRemainingSeconds}ث" else "Question Timer: ${qRemainingSeconds}s",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontFamily = JetBrainsMonoFamily,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                    if (remainingSeconds <= 15) {
                                        Surface(color = ChemAcidRed.copy(alpha = 0.18f), shape = RoundedCornerShape(10.dp)) {
                                            Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.Default.Warning, contentDescription = null, tint = ChemAcidRed, modifier = Modifier.size(16.dp))
                                                Text(strings.timeWarningBanner, style = MaterialTheme.typography.labelSmall, color = ChemAcidRed, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        val isLocked = lockedQuestions[currentIndex] == true
                        val isTextQuestion = usesTextInput(q)
                        val options = remember(q, isArabic) {
                            val raw = if (isArabic) q.optionsAr else q.optionsEn
                            raw.split("|").filter { it.isNotBlank() }
                        }

                        Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(8.dp)) {
                                            Text(
                                                text = q.questionType,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontFamily = JetBrainsMonoFamily,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                        Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f), shape = RoundedCornerShape(8.dp)) {
                                            Text(
                                                text = "${q.dokLevel} • ${q.difficultyLevel}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontFamily = JetBrainsMonoFamily,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                    OutlinedButton(onClick = { onSpeakText(if (isArabic) q.questionAr else q.questionEn) }) {
                                        Text(strings.listenLesson, style = MaterialTheme.typography.labelSmall)
                                    }
                                }

                                QuizVisualDiagramCard(
                                    questionId = q.id,
                                    visualAssetId = q.visualAssetId,
                                    isArabic = isArabic,
                                    isDarkMode = state.settings.isDarkMode,
                                    onOpenZoom = { res, title -> zoomVisual = res to title }
                                )

                                Text(
                                    text = if (isArabic) q.questionAr else q.questionEn,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                if (q.questionType == "MATCHING" || q.questionType == "ORDERING") {
                                    Surface(
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = if (q.questionType == "MATCHING") {
                                                if (isArabic) "سؤال مطابقة تفاعلي: قارن الأزواج في كل خيار واختر المطابقة الكيميائية الصحيحة."
                                                else "Interactive Matching: Compare each pair set below and select the chemically accurate match."
                                            } else {
                                                if (isArabic) "سؤال ترتيب متسلسل: تتبع الأسهم (→) واختر التسلسل الصحيح."
                                                else "Interactive Sequencing: Follow the step arrows (→) and select the accurate order."
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }

                                if (isTextQuestion) {
                                    OutlinedTextField(
                                        value = shortTextAnswers[currentIndex] ?: "",
                                        onValueChange = { if (!isLocked) shortTextAnswers[currentIndex] = it },
                                        label = { Text(if (isArabic) "اكتب إجابتك" else "Type your answer") },
                                        enabled = !isLocked,
                                        modifier = Modifier.fillMaxWidth().testTag("quiz_short_answer_input")
                                    )
                                } else {
                                    val chosen = selectedIndexAnswers[currentIndex]
                                    val correctIdx = q.correctAnswer.toIntOrNull() ?: 0
                                    options.forEachIndexed { idx, opt ->
                                        val bg = when {
                                            isLocked && idx == correctIdx -> ChemEmerald.copy(alpha = 0.22f)
                                            isLocked && chosen == idx && idx != correctIdx -> ChemAmber.copy(alpha = 0.20f)
                                            chosen == idx -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                                            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                        }
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(bg)
                                                .clickable(enabled = !isLocked) { selectedIndexAnswers[currentIndex] = idx }
                                                .padding(10.dp)
                                                .testTag("quiz_option_$idx"),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            RadioButton(selected = chosen == idx, onClick = { if (!isLocked) selectedIndexAnswers[currentIndex] = idx })
                                            Text(opt, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                                            if (isLocked && idx == correctIdx) {
                                                Icon(Icons.Default.CheckCircle, contentDescription = "Correct option", tint = ChemEmerald)
                                            } else if (isLocked && chosen == idx && idx != correctIdx) {
                                                Icon(Icons.Default.Cancel, contentDescription = "Incorrect option", tint = ChemAmber)
                                            }
                                        }
                                    }
                                }

                                val hasAnswer = if (isTextQuestion) {
                                    !(shortTextAnswers[currentIndex].isNullOrBlank())
                                } else {
                                    selectedIndexAnswers[currentIndex] != null
                                }

                                if (!isLocked && hasAnswer) {
                                    OutlinedButton(
                                        onClick = {
                                            lockedQuestions[currentIndex] = true
                                            val ok = isQuestionCorrect(currentIndex)
                                            if (ok && state.settings.confettiEnabled) showConfetti = true
                                            onPlayFeedback(ok)
                                        },
                                        modifier = Modifier.fillMaxWidth().testTag("quiz_check_answer_btn")
                                    ) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                                        Spacer(Modifier.size(6.dp))
                                        Text(strings.checkAnswer)
                                    }
                                }

                                AnimatedVisibility(visible = isLocked) {
                                    val ok = isQuestionCorrect(currentIndex)
                                    Surface(
                                        color = (if (ok) ChemEmerald else ChemAmber).copy(alpha = 0.16f),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text(
                                                text = if (ok) strings.correctFeedback else strings.tryAgainFeedback,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = if (ok) ChemEmerald else ChemAmber
                                            )
                                            Text(
                                                text = if (isArabic) q.explanationAr else q.explanationEn,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(
                                onClick = {
                                    if (currentIndex > 0) {
                                        currentIndex -= 1
                                        questionDeadlineMs = SystemClock.elapsedRealtime() + effectivePerQSeconds * 1000L
                                    }
                                },
                                enabled = currentIndex > 0,
                                modifier = Modifier.weight(1f)
                            ) { Text(strings.prevQuestion) }

                            if (currentIndex < questions.lastIndex) {
                                Button(
                                    onClick = {
                                        currentIndex += 1
                                        questionDeadlineMs = SystemClock.elapsedRealtime() + effectivePerQSeconds * 1000L
                                    },
                                    modifier = Modifier.weight(1f)
                                ) { Text(strings.nextQuestion) }
                            } else {
                                Button(
                                    onClick = { submitNow(timedOut = false) },
                                    modifier = Modifier.weight(1f).testTag("submit_quiz_btn")
                                ) { Text(strings.submitQuiz) }
                            }
                        }
                    }
                }

                QuizPhase.RESULTS -> {
                    val score = questions.indices.count { isQuestionCorrect(it) }
                    val pct = if (questions.isEmpty()) 0 else (score * 100) / questions.size

                    if (autoSubmitted) {
                        Surface(color = ChemAmber.copy(alpha = 0.2f), shape = MaterialTheme.shapes.medium, modifier = Modifier.fillMaxWidth()) {
                            Text(strings.autoSubmittedNotice, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = ChemAmber, modifier = Modifier.padding(14.dp))
                        }
                    }

                    Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(strings.quizResultsTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(
                                text = "$score / ${questions.size} ($pct%)",
                                style = MaterialTheme.typography.displaySmall,
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold,
                                color = if (pct >= 60) ChemEmerald else ChemAmber
                            )
                            Text(
                                text = if (pct >= 60) strings.correctFeedback else strings.tryAgainFeedback,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            if (pct >= 80 && questions.isNotEmpty()) {
                                Surface(
                                    color = ChemGold.copy(alpha = 0.16f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth().border(1.dp, ChemGold.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = ChemGold)
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (isArabic) "مبروك! تم إصدار شهادة إنجاز إلكترونية فورية 🎉" else "E-Certificate Earned Instantly! 🎉",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = if (isArabic) "تم حفظ الشهادة في سجل الأوسمة والشهادات ($pct%)" else "Saved to your Badges & Certificates vault ($pct%)",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        OutlinedButton(onClick = onOpenBadges) {
                                            Text(if (isArabic) "عرض" else "View", style = MaterialTheme.typography.labelSmall)
                                        }
                                    }
                                }
                            }
                            Button(
                                onClick = {
                                    showConfetti = false
                                    phase = QuizPhase.CONFIG
                                },
                                modifier = Modifier.testTag("retake_quiz_btn")
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null)
                                Spacer(Modifier.size(6.dp))
                                Text(strings.retakeQuiz)
                            }
                        }
                    }

                    // Strengths & Weaknesses Diagnostic Report by Unit + Direct Weak Lesson Links
                    val unitStats = questions.mapIndexed { idx, q -> q.unitId to isQuestionCorrect(idx) }
                        .groupBy { it.first }
                        .map { (uId, pairs) ->
                            val uObj = state.units.find { it.id == uId }
                            val correctCount = pairs.count { it.second }
                            val totalCount = pairs.size
                            val uPct = if (totalCount == 0) 0 else (correctCount * 100) / totalCount
                            Triple(uId, uObj, Triple(correctCount, totalCount, uPct))
                        }
                    val weakLessons = questions.mapIndexedNotNull { idx, q ->
                        if (!isQuestionCorrect(idx) && q.lessonId.isNotBlank()) q.lessonId else null
                    }.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }

                    if (unitStats.isNotEmpty() || weakLessons.isNotEmpty()) {
                        Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = if (isArabic) "تقرير نقاط القوة والضعف وروابط الدروس" else "Strengths & Weaknesses Diagnostic Report",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                unitStats.forEach { (uId, uObj, metrics) ->
                                    val (cCnt, tCnt, uPct) = metrics
                                    val isStrong = uPct >= 75
                                    val uTitle = if (isArabic) (uObj?.titleAr ?: uId) else (uObj?.titleEn ?: uId)
                                    Surface(
                                        color = (if (isStrong) ChemEmerald else ChemAmber).copy(alpha = 0.12f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(uTitle, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                                Text(
                                                    text = if (isStrong) {
                                                        if (isArabic) "نقطة قوة ✓ ($cCnt/$tCnt • $uPct%)" else "Strength ✓ ($cCnt/$tCnt • $uPct%)"
                                                    } else {
                                                        if (isArabic) "تحتاج مراجعة ($cCnt/$tCnt • $uPct%)" else "Needs Review ($cCnt/$tCnt • $uPct%)"
                                                    },
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = if (isStrong) ChemEmerald else ChemAmber,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                            if (!isStrong) {
                                                OutlinedButton(onClick = { onOpenUnit(uId) }) {
                                                    Text(if (isArabic) "مراجعة الوحدة" else "Review Unit", style = MaterialTheme.typography.labelSmall)
                                                }
                                            }
                                        }
                                    }
                                }
                                if (weakLessons.isNotEmpty()) {
                                    Text(
                                        text = if (isArabic) "دروس مقترحة للمراجعة الفورية:" else "Recommended Lessons to Review:",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    weakLessons.take(4).forEach { (lessonId, missCount) ->
                                        val lessonObj = state.lessons.find { it.id == lessonId }
                                        val lTitle = if (lessonObj != null) {
                                            if (isArabic) lessonObj.titleAr else lessonObj.titleEn
                                        } else lessonId
                                        Surface(
                                            color = ChemAmber.copy(alpha = 0.10f),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(lTitle, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                                    Text(
                                                        text = if (isArabic) "أخطاء في هذا الدرس: $missCount" else "Missed items from this lesson: $missCount",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = ChemAmber
                                                    )
                                                }
                                                OutlinedButton(onClick = { onOpenLesson(lessonId) }) {
                                                    Text(if (isArabic) "افتح الدرس" else "Open Lesson", style = MaterialTheme.typography.labelSmall)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !showMistakesOnly,
                            onClick = { showMistakesOnly = false },
                            label = { Text(if (isArabic) "عرض الكل (${questions.size})" else "All (${questions.size})") }
                        )
                        FilterChip(
                            selected = showMistakesOnly,
                            onClick = { showMistakesOnly = true },
                            label = {
                                val errCount = questions.indices.count { !isQuestionCorrect(it) }
                                Text(if (isArabic) "الأخطاء فقط ($errCount)" else "Mistakes Only ($errCount)")
                            }
                        )
                    }

                    questions.forEachIndexed { idx, q ->
                        val ok = isQuestionCorrect(idx)
                        if (showMistakesOnly && ok) return@forEachIndexed
                        val opts = (if (isArabic) q.optionsAr else q.optionsEn).split("|").filter { it.isNotBlank() }
                        val correctText = if (usesTextInput(q)) q.correctAnswer.replace("|", " / ")
                        else opts.getOrElse(q.correctAnswer.toIntOrNull() ?: 0) { q.correctAnswer }

                        Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(
                                        imageVector = if (ok) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                        contentDescription = if (ok) "Correct" else "Incorrect",
                                        tint = if (ok) ChemEmerald else ChemAmber,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text("${idx + 1}. ${if (isArabic) q.questionAr else q.questionEn}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                }
                                Text(
                                    text = "${if (isArabic) "الإجابة الصحيحة" else "Correct Answer"}: $correctText",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (ok) ChemEmerald else MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text("${strings.questionExplanation}: ${if (isArabic) q.explanationAr else q.explanationEn}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        zoomVisual?.let { (resId, title) ->
            ZoomableVisualDialog(
                resId = resId,
                title = title,
                isArabic = isArabic,
                onDismiss = { zoomVisual = null }
            )
        }

        CelebrationConfettiOverlay(visible = showConfetti && state.settings.confettiEnabled && state.settings.animationsEnabled)
    }
}
