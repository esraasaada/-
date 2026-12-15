package com.example.ui.screens

import android.os.SystemClock
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Warning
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
import com.example.domain.model.InvestigationCatalog
import com.example.ui.ChemUiState
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.components.QuizVisualDiagramCard
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

private enum class QuizPhase { CONFIG, ACTIVE, RESULTS }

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
    onOpenUnit: (String) -> Unit = {}
) {
    val isArabic = state.settings.language.isRtl
    var phase by rememberSaveable { mutableStateOf(QuizPhase.CONFIG) }
    var isTimedMode by rememberSaveable { mutableStateOf(true) }
    var quizTypeTag by rememberSaveable { mutableStateOf("ASSESSMENT") } // PRE_TEST, POST_TEST, ASSESSMENT, ADAPTIVE
    var dokFilter by rememberSaveable { mutableStateOf("ALL") } // ALL, DOK2, DOK3
    var showMistakesOnly by rememberSaveable { mutableStateOf(false) }
    var selectedUnitId by rememberSaveable(initialUnitId) { mutableStateOf(initialUnitId) }
    var questions by remember { mutableStateOf<List<QuizQuestionEntity>>(emptyList()) }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }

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
        val uTitleEn = unitObj?.titleEn ?: "All Grade 10 Units"
        val uTitleAr = unitObj?.titleAr ?: "جميع وحدات الصف العاشر"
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
                    Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Text(strings.quizConfigTitle, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)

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

                            Text(if (isArabic) "مستوى التفكير (DOK)" else "Depth of Knowledge Filter", style = MaterialTheme.typography.labelLarge)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(
                                    "ALL" to (if (isArabic) "الكل (DOK 1–3)" else "All (DOK 1–3)"),
                                    "DOK2" to "DOK 2",
                                    "DOK3" to (if (isArabic) "تحدي DOK 3" else "DOK 3 Challenge")
                                ).forEach { (key, label) ->
                                    FilterChip(selected = dokFilter == key, onClick = { dokFilter = key }, label = { Text(label) })
                                }
                            }

                            Text(strings.selectUnitTopic, style = MaterialTheme.typography.labelLarge)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(selected = selectedUnitId == "all", onClick = { selectedUnitId = "all" }, label = { Text(strings.allUnits) })
                                state.units.forEach { u ->
                                    FilterChip(selected = selectedUnitId == u.id, onClick = { selectedUnitId = u.id }, label = { Text("U${u.orderIndex}") })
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

                            Button(
                                onClick = {
                                    val unitPool = (if (selectedUnitId == "all") state.quizQuestions
                                    else state.quizQuestions.filter { it.unitId == selectedUnitId })
                                        .distinctBy { it.id }
                                    val dokFiltered = when (dokFilter) {
                                        "DOK2" -> unitPool.filter { "DOK2" in it.explanationEn || "DOK2" in it.questionEn }
                                        "DOK3" -> unitPool.filter { "DOK3" in it.explanationEn || "DOK3" in it.questionEn }
                                        else -> unitPool
                                    }
                                    val basePool = dokFiltered.ifEmpty { unitPool.ifEmpty { state.quizQuestions.distinctBy { it.id } } }
                                    questions = when (quizTypeTag) {
                                        "PRE_TEST" -> basePool.take(6)
                                        "ADAPTIVE" -> basePool.sortedByDescending {
                                            when {
                                                "DOK3" in it.explanationEn || it.questionType in listOf("STOICHIOMETRY", "EQUATION_BALANCE") -> 3
                                                "DOK2" in it.explanationEn -> 2
                                                else -> 1
                                            }
                                        }.take(12)
                                        else -> {
                                            val visuals = basePool.filter { it.id.startsWith("q_vis_") }
                                            val others = (basePool - visuals.toSet()).shuffled()
                                            (visuals + others).distinctBy { it.id }.take(15)
                                        }
                                    }
                                    selectedIndexAnswers.clear()
                                    shortTextAnswers.clear()
                                    lockedQuestions.clear()
                                    currentIndex = 0
                                    autoSubmitted = false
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
                                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(8.dp)) {
                                        Text(
                                            text = q.questionType,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontFamily = JetBrainsMonoFamily,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    OutlinedButton(onClick = { onSpeakText(if (isArabic) q.questionAr else q.questionEn) }) {
                                        Text(strings.listenLesson, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                                QuizVisualDiagramCard(
                                    questionId = q.id,
                                    isArabic = isArabic,
                                    isDarkMode = state.settings.isDarkMode
                                )
                                Text(
                                    text = if (isArabic) q.questionAr else q.questionEn,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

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
                                                .padding(10.dp),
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

                    // Strengths & Weaknesses Diagnostic Report by Unit
                    val unitStats = questions.mapIndexed { idx, q -> q.unitId to isQuestionCorrect(idx) }
                        .groupBy { it.first }
                        .map { (uId, pairs) ->
                            val uObj = state.units.find { it.id == uId }
                            val correctCount = pairs.count { it.second }
                            val totalCount = pairs.size
                            val uPct = if (totalCount == 0) 0 else (correctCount * 100) / totalCount
                            Triple(uId, uObj, Triple(correctCount, totalCount, uPct))
                        }
                    if (unitStats.isNotEmpty()) {
                        Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = if (isArabic) "تقرير نقاط القوة والضعف حسب الوحدة" else "Strengths & Weaknesses Diagnostic Report",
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

        CelebrationConfettiOverlay(visible = showConfetti && state.settings.confettiEnabled && state.settings.animationsEnabled)
    }
}
