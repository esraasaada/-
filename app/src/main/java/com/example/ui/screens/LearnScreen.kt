package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Text
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.NavigateBefore
import androidx.compose.material.icons.filled.NavigateNext
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonEntity
import com.example.data.local.LessonStudyNoteEntity
import com.example.domain.model.ChemCurriculum5E
import com.example.domain.model.ChemSeedExtendedLessons
import com.example.ui.ChemUiState
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.components.LessonDigitalBookCover
import com.example.ui.components.LessonTopicIllustration
import com.example.ui.components.UnitTopicIllustration
import com.example.ui.components.ZoomableVisualDialog
import com.example.ui.components.lessonVisualDiagramRes
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LearnScreen(
    state: ChemUiState,
    strings: AppStrings,
    onSelectUnitFilter: (String) -> Unit,
    onToggleComplete: (LessonEntity) -> Unit,
    onActivityComplete: (LessonEntity) -> Unit,
    onSaveStudyNote: (LessonStudyNoteEntity) -> Unit,
    onMarkLessonOpened: (String) -> Unit,
    onOpenVirtualLab: (String) -> Unit,
    onSpeakText: (String) -> Unit,
    onPauseAudio: () -> Unit,
    onReplayAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onPlayFeedback: (Boolean) -> Unit,
    onStartUnitQuiz: (String) -> Unit,
    onOpenCertificates: () -> Unit = {},
    onConsumePendingLesson: () -> Unit = {},
    onPlayArabicIntro: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isArabic = state.settings.language.isRtl
    val isDark = state.settings.isDarkMode
    var selectedLessonId by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(state.pendingOpenLessonId, state.lessons) {
        val targetId = state.pendingOpenLessonId
        if (!targetId.isNullOrBlank() && state.lessons.any { it.id == targetId }) {
            selectedLessonId = targetId
            onConsumePendingLesson()
        }
    }
    val activeLesson = state.lessons.find { it.id == selectedLessonId }

    LaunchedEffect(activeLesson?.id) {
        if (activeLesson != null) {
            onStopAudio()
        }
    }
    if (activeLesson != null) {
        BackHandler { selectedLessonId = null }
        val note = state.studyNotes.find { it.lessonId == activeLesson.id }
            ?: LessonStudyNoteEntity(lessonId = activeLesson.id)
        val unitEntity = state.units.find { it.id == activeLesson.unitId }
        val unitTitle = if (unitEntity == null) {
            "Unit ${activeLesson.unitOrder}"
        } else if (isArabic) {
            unitEntity.titleAr
        } else {
            unitEntity.titleEn
        }
        val unitLessons = state.lessons.filter { it.unitId == activeLesson.unitId }
        val unitFullyCompleted = unitLessons.isNotEmpty() && unitLessons.all { it.isCompleted }
        LaunchedEffect(activeLesson.id) {
            onMarkLessonOpened(activeLesson.id)
        }
        LessonDetailView(
            lesson = activeLesson,
            unitTitle = unitTitle,
            unitFullyCompleted = unitFullyCompleted,
            studyNote = note,
            simplifiedModeDefault = state.settings.simplifiedReadingMode,
            isArabic = isArabic,
            isDarkMode = isDark,
            animationsEnabled = state.settings.animationsEnabled,
            isSpeaking = state.isSpeaking,
            isAudioPaused = state.isAudioPaused,
            confettiEnabled = state.settings.confettiEnabled,
            strings = strings,
            onBack = { selectedLessonId = null },
            onToggleComplete = { onToggleComplete(activeLesson) },
            onActivityComplete = { onActivityComplete(activeLesson) },
            onSaveStudyNote = onSaveStudyNote,
            onOpenVirtualLab = onOpenVirtualLab,
            onOpenCertificates = onOpenCertificates,
            onSpeak = onSpeakText,
            onPauseAudio = onPauseAudio,
            onReplayAudio = onReplayAudio,
            onStopAudio = onStopAudio,
            onPlayFeedback = onPlayFeedback
        )
        return
    }

    val selectedUnit = state.units.find { it.id == state.selectedUnitFilter }
    val filteredLessons = if (state.selectedUnitFilter == "all") {
        state.lessons
    } else {
        state.lessons.filter { it.unitId == state.selectedUnitFilter }
    }
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)

    Column(modifier = Modifier.fillMaxSize()) {
        if (isArabic) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "مكتبة الدروس (${state.lessons.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                OutlinedButton(
                    onClick = onPlayArabicIntro,
                    modifier = Modifier.testTag("learn_intro_audio_btn")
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
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = state.selectedUnitFilter == "all",
                onClick = { onSelectUnitFilter("all") },
                label = { Text(strings.allUnits) },
                modifier = Modifier.testTag("filter_all_units")
            )
            state.units.forEach { unit ->
                FilterChip(
                    selected = state.selectedUnitFilter == unit.id,
                    onClick = { onSelectUnitFilter(unit.id) },
                    label = {
                        Text(
                            if (isArabic) "و${unit.orderIndex}: ${unit.titleAr.take(16)}…"
                            else "U${unit.orderIndex}: ${unit.titleEn.take(16)}…"
                        )
                    },
                    modifier = Modifier.testTag("filter_${unit.id}")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                OutlinedButton(
                    onClick = { onStartUnitQuiz(state.selectedUnitFilter) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("learn_start_unit_quiz_btn")
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null)
                    Spacer(Modifier.size(8.dp))
                    Text(strings.startQuiz)
                }
            }

            items(filteredLessons, key = { it.id }) { lesson ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                        .testTag("lesson_card_${lesson.id}")
                        .clickable { selectedLessonId = lesson.id },
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Unique 3D cartoon book cover per Lesson ID
                        LessonDigitalBookCover(
                            lesson = lesson,
                            unitTitle = "U${lesson.unitOrder}.${lesson.lessonOrder}",
                            isArabic = isArabic,
                            isDarkMode = isDark,
                            currentPage = 0,
                            totalPages = 5,
                            heightDp = 114,
                            showPageCounter = false
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "U${lesson.unitOrder}.${lesson.lessonOrder}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontFamily = JetBrainsMonoFamily,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                if (lesson.isCustomByTeacher) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = strings.customTeacherTag,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                            IconButton(
                                onClick = { onToggleComplete(lesson) },
                                modifier = Modifier.testTag("toggle_lesson_${lesson.id}")
                            ) {
                                Icon(
                                    imageVector = if (lesson.isCompleted) {
                                        Icons.Default.CheckCircle
                                    } else {
                                        Icons.Default.RadioButtonUnchecked
                                    },
                                    contentDescription = strings.markComplete,
                                    tint = if (lesson.isCompleted) ChemEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Text(
                            text = if (isArabic) lesson.titleAr else lesson.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isArabic) lesson.summaryAr else lesson.summaryEn,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = lesson.keyEquation,
                                style = MaterialTheme.typography.labelLarge,
                                fontFamily = JetBrainsMonoFamily,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // Unit Final Summary Card with unit visual & full narration playback controls
            if (selectedUnit != null) {
                item {
                    Card(
                        modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.large),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            UnitTopicIllustration(
                                unit = selectedUnit,
                                isArabic = isArabic,
                                isDarkMode = isDark,
                                animationsEnabled = state.settings.animationsEnabled,
                                height = 84.dp
                            )
                            Text(
                                text = "${strings.unitFinalSummary}: ${if (isArabic) selectedUnit.titleAr else selectedUnit.titleEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = if (isArabic) selectedUnit.summaryAr else selectedUnit.summaryEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        if (state.isSpeaking) onPauseAudio()
                                        else onSpeakText(if (isArabic) selectedUnit.summaryAr else selectedUnit.summaryEn)
                                    }
                                ) {
                                    Icon(
                                        if (state.isSpeaking) Icons.Default.Pause else Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.size(4.dp))
                                    Text(if (state.isSpeaking) strings.pauseAudio else strings.listenLesson)
                                }
                                IconButton(onClick = onReplayAudio) {
                                    Icon(Icons.Default.Replay, contentDescription = strings.replayAudio)
                                }
                                IconButton(onClick = onStopAudio) {
                                    Icon(Icons.Default.Stop, contentDescription = strings.stopAudio)
                                }
                                Button(onClick = { onStartUnitQuiz(selectedUnit.id) }) {
                                    Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text(strings.startQuiz)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun LessonDetailView(
    lesson: LessonEntity,
    unitTitle: String,
    unitFullyCompleted: Boolean,
    studyNote: LessonStudyNoteEntity,
    simplifiedModeDefault: Boolean,
    isArabic: Boolean,
    isDarkMode: Boolean,
    animationsEnabled: Boolean,
    isSpeaking: Boolean,
    isAudioPaused: Boolean,
    confettiEnabled: Boolean,
    strings: AppStrings,
    onBack: () -> Unit,
    onToggleComplete: () -> Unit,
    onActivityComplete: () -> Unit,
    onSaveStudyNote: (LessonStudyNoteEntity) -> Unit,
    onOpenVirtualLab: (String) -> Unit,
    onOpenCertificates: () -> Unit,
    onSpeak: (String) -> Unit,
    onPauseAudio: () -> Unit,
    onReplayAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    val title = if (isArabic) lesson.titleAr else lesson.titleEn
    val objectives = if (isArabic) lesson.objectivesAr else lesson.objectivesEn
    val vocab = if (isArabic) lesson.vocabularyAr else lesson.vocabularyEn
    val summary = if (isArabic) lesson.summaryAr else lesson.summaryEn
    val body = if (isArabic) lesson.contentAr else lesson.contentEn
    val review = if (isArabic) lesson.reviewAr else lesson.reviewEn
    val bundle5e = remember(lesson.id, title) {
        ChemCurriculum5E.bundleFor(lesson.id, lesson.titleEn, lesson.titleAr)
    }
    val workedExample = remember(lesson.id) { ChemSeedExtendedLessons.workedExamples[lesson.id] }
    val miniQuizItems = remember(lesson.id) { ChemSeedExtendedLessons.miniQuizForLesson(lesson.id) }
    val options = remember(lesson, isArabic) {
        val raw = if (isArabic) lesson.activityOptionsAr else lesson.activityOptionsEn
        raw.split("|").filter { it.isNotBlank() }
    }
    var selectedOpt by remember(lesson.id) { mutableIntStateOf(-1) }
    var checked by remember(lesson.id) { mutableStateOf(false) }
    var exitChoice by remember(lesson.id) { mutableIntStateOf(-1) }
    var exitChecked by remember(lesson.id) { mutableStateOf(false) }
    var miniQuizSelected by remember(lesson.id) { mutableStateOf<Map<Int, Int>>(emptyMap()) }
    var showConfetti by remember { mutableStateOf(false) }
    var noteDraft by remember(lesson.id, studyNote.personalNote) { mutableStateOf(studyNote.personalNote) }
    var simplifiedMode by remember(lesson.id, simplifiedModeDefault) { mutableStateOf(simplifiedModeDefault) }
    var zoomVisual by remember { mutableStateOf<Pair<Int, String>?>(null) }
    val pagerState = rememberPagerState(
        initialPage = studyNote.lastPageIndex.coerceIn(0, 4),
        pageCount = { 5 }
    )
    val scope = rememberCoroutineScope()
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDarkMode) 0.4f else 0.55f)

    // Persist last read digital textbook page per lesson
    LaunchedEffect(pagerState.currentPage, lesson.id) {
        if (studyNote.lastPageIndex != pagerState.currentPage) {
            onSaveStudyNote(studyNote.copy(lastPageIndex = pagerState.currentPage))
        }
    }

    LaunchedEffect(showConfetti) {
        if (showConfetti) {
            delay(2000L)
            showConfetti = false
        }
    }

    val chapterTitles = if (isArabic) {
        listOf("1. التهيئة و 5E", "2. المفهوم والمثال", "3. الإمارات والمعجم", "4. النشاط والتذكرة", "5. الاختبار والملاحظات")
    } else {
        listOf("1. 5E & Goals", "2. Concept & Example", "3. UAE & EAL", "4. Activity & Exit", "5. Mini-Quiz & Notes")
    }

    val lessonProgressFraction = remember(pagerState.currentPage, lesson.activityCompleted, studyNote.exitTicketDone, lesson.isCompleted) {
        val p1 = (pagerState.currentPage + 1) / 5f * 0.45f
        val p2 = if (lesson.activityCompleted) 0.20f else 0f
        val p3 = if (studyNote.exitTicketDone) 0.15f else 0f
        val p4 = if (lesson.isCompleted) 0.20f else 0f
        (p1 + p2 + p3 + p4).coerceIn(0.08f, 1f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_btn")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(
                        onClick = { onSaveStudyNote(studyNote.copy(isBookmarked = !studyNote.isBookmarked)) },
                        modifier = Modifier.testTag("lesson_bookmark_btn")
                    ) {
                        Icon(
                            imageVector = if (studyNote.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = if (isArabic) "إشارة مرجعية" else "Bookmark Lesson",
                            tint = if (studyNote.isBookmarked) ChemAmber else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "U${lesson.unitOrder}.${lesson.lessonOrder}",
                        style = MaterialTheme.typography.labelLarge,
                        fontFamily = JetBrainsMonoFamily,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Styled Digital Textbook Cover per Lesson
            LessonDigitalBookCover(
                lesson = lesson,
                unitTitle = unitTitle,
                isArabic = isArabic,
                isDarkMode = isDarkMode,
                currentPage = pagerState.currentPage,
                totalPages = 5
            )

            // Lesson Completion Progress Bar inside Digital Book
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isArabic) "تقدم قراءة الدرس وإتقانه" else "Lesson Mastery Progress",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${(lessonProgressFraction * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                LinearProgressIndicator(
                    progress = { lessonProgressFraction },
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                )
            }

            // Topic-Specific Interactive Chemistry Visual
            LessonTopicIllustration(
                lesson = lesson,
                isArabic = isArabic,
                isDarkMode = isDarkMode,
                animationsEnabled = animationsEnabled,
                height = 176.dp,
                compact = false
            )

            // Audio Bar + Virtual Lab Launcher
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f))
            ) {
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Button(
                        onClick = {
                            if (isSpeaking) onPauseAudio()
                            else onSpeak("$title. $objectives. $summary. $body")
                        },
                        modifier = Modifier.testTag("lesson_listen_btn")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Default.Pause else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.size(4.dp))
                        Text(
                            if (isSpeaking) strings.pauseAudio
                            else if (isAudioPaused) strings.resumeSim
                            else strings.listenLesson,
                            maxLines = 1
                        )
                    }
                    IconButton(onClick = onReplayAudio, modifier = Modifier.testTag("lesson_replay_btn")) {
                        Icon(Icons.Default.Replay, contentDescription = strings.replayAudio)
                    }
                    IconButton(onClick = onStopAudio, modifier = Modifier.testTag("lesson_stop_btn")) {
                        Icon(Icons.Default.Stop, contentDescription = strings.stopAudio)
                    }
                    OutlinedButton(
                        onClick = { onPlayFeedback(true) },
                        modifier = Modifier.testTag("lesson_encourage_btn")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(strings.encourageMe, maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { onOpenVirtualLab(lesson.id) },
                        modifier = Modifier.testTag("lesson_open_lab_btn")
                    ) {
                        Icon(Icons.Default.Science, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.size(4.dp))
                        Text(if (isArabic) "افتح التجربة" else "Open Lab", maxLines = 1)
                    }
                }
            }

            // Interactive Swipeable E-Book Chapter Tabs
            PrimaryScrollableTabRow(selectedTabIndex = pagerState.currentPage, edgePadding = 4.dp) {
                chapterTitles.forEachIndexed { index, chTitle ->
                    Tab(
                        selected = pagerState.currentPage == index,
                        onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                        text = { Text(chTitle, maxLines = 1) }
                    )
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxWidth()
            ) { pageIndex ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (pageIndex) {
                        0 -> {
                            SectionCard(
                                title = if (isArabic) "التحقق القبلي والتمهيد" else "Prior Knowledge & Warm-Up",
                                body = if (isArabic) "${bundle5e.priorCheckAr}\n\n${bundle5e.warmUpAr}" else "${bundle5e.priorCheckEn}\n\n${bundle5e.warmUpEn}",
                                accent = MaterialTheme.colorScheme.secondary,
                                borderColor = cardBorder
                            )
                            if (objectives.isNotBlank()) {
                                SectionCard(title = strings.lessonObjectives, body = objectives, accent = MaterialTheme.colorScheme.primary, borderColor = cardBorder)
                            }
                            val criteria = if (isArabic) bundle5e.successCriteriaAr else bundle5e.successCriteriaEn
                            SectionCard(
                                title = if (isArabic) "معايير النجاح" else "Success Criteria",
                                body = criteria.joinToString("\n") { "✓ $it" },
                                accent = ChemEmerald,
                                borderColor = cardBorder
                            )
                            SectionCard(
                                title = if (isArabic) "نموذج 5E التعليمي (تفاعلي)" else "5E Learning Cycle",
                                body = if (isArabic) {
                                    "1) التهيئة: ${bundle5e.engageAr}\n2) الاستكشاف: ${bundle5e.exploreAr}\n3) الشرح: ${bundle5e.explainAr}\n4) التوسع: ${bundle5e.elaborateAr}\n5) التقييم: ${bundle5e.evaluateAr}"
                                } else {
                                    "1) Engage: ${bundle5e.engageEn}\n2) Explore: ${bundle5e.exploreEn}\n3) Explain: ${bundle5e.explainEn}\n4) Elaborate: ${bundle5e.elaborateEn}\n5) Evaluate: ${bundle5e.evaluateEn}"
                                },
                                accent = MaterialTheme.colorScheme.primary,
                                borderColor = cardBorder
                            )
                        }

                        1 -> {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Text(
                                    text = lesson.keyEquation,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                            SectionCard(title = strings.lessonSummary, body = summary, accent = MaterialTheme.colorScheme.primary, borderColor = cardBorder)
                            // Bundled scientific concept diagram with Tap-to-Zoom
                            val diagRes = remember(lesson.id) { lessonVisualDiagramRes(lesson.id) }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                                    .clickable { zoomVisual = diagRes to title },
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = if (isArabic) "مخطط المفهوم العلمي (اضغط للتكبير)" else "Concept Diagram (Tap to Zoom)",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "🔍",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                    androidx.compose.foundation.Image(
                                        painter = androidx.compose.ui.res.painterResource(id = diagRes),
                                        contentDescription = title,
                                        contentScale = androidx.compose.ui.layout.ContentScale.Fit,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(10.dp))
                                    )
                                }
                            }
                            SectionCard(title = strings.fullExplanation, body = body, accent = MaterialTheme.colorScheme.secondary, borderColor = cardBorder)
                            if (workedExample != null) {
                                SectionCard(
                                    title = if (isArabic) "مثال محلول خطوة بخطوة" else "Step-by-Step Worked Example",
                                    body = if (isArabic) {
                                        "المسألة: ${workedExample.problemAr}\n\nالحل:\n${workedExample.solutionAr}"
                                    } else {
                                        "Problem: ${workedExample.problemEn}\n\nSolution:\n${workedExample.solutionEn}"
                                    },
                                    accent = ChemEmerald,
                                    borderColor = cardBorder
                                )
                            }
                            if (review.isNotBlank()) {
                                SectionCard(title = strings.shortReview, body = review, accent = ChemEmerald, borderColor = cardBorder)
                            }
                        }

                        2 -> {
                            SectionCard(
                                title = if (isArabic) "الربط بواقع دولة الإمارات والحياة اليومية" else "UAE & Daily-Life Connection",
                                body = if (isArabic) "${bundle5e.uaeConnectionAr}\n\n${bundle5e.dailyLifeAr}" else "${bundle5e.uaeConnectionEn}\n\n${bundle5e.dailyLifeEn}",
                                accent = ChemEmerald,
                                borderColor = cardBorder
                            )
                            SectionCard(
                                title = if (isArabic) "تصحيح خطأ شائع" else "Common Misconception Fix",
                                body = if (isArabic) bundle5e.misconceptionAr else bundle5e.misconceptionEn,
                                accent = ChemAmber,
                                borderColor = cardBorder
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    selected = simplifiedMode,
                                    onClick = { simplifiedMode = !simplifiedMode },
                                    label = { Text(if (isArabic) "القراءة المبسطة (SOD)" else "Simplified Reading (SOD)") }
                                )
                                FilterChip(
                                    selected = studyNote.isHighlighted,
                                    onClick = { onSaveStudyNote(studyNote.copy(isHighlighted = !studyNote.isHighlighted)) },
                                    label = { Text(if (isArabic) "تمييز هام" else "Highlight Key Concept") }
                                )
                            }
                            if (simplifiedMode) {
                                SectionCard(
                                    title = if (isArabic) "نسخة القراءة المبسطة والمدعومة" else "Simplified Inclusive Reading Guide",
                                    body = if (isArabic) bundle5e.sodSimplifiedAr else bundle5e.sodSimplifiedEn,
                                    accent = ChemEmerald,
                                    borderColor = cardBorder
                                )
                            }
                            if (vocab.isNotBlank()) {
                                SectionCard(title = strings.keyVocabulary, body = vocab, accent = MaterialTheme.colorScheme.tertiary, borderColor = cardBorder)
                            }
                            SectionCard(
                                title = if (isArabic) "المعجم العلمي الثنائي (EAL)" else "Bilingual EAL Chemistry Glossary",
                                body = bundle5e.glossary.joinToString("\n\n") { entry ->
                                    "${entry.termEn} (${entry.termAr}):\n• EN: ${entry.definitionEn}\n• AR: ${entry.definitionAr}"
                                },
                                accent = MaterialTheme.colorScheme.primary,
                                borderColor = cardBorder
                            )
                            SectionCard(
                                title = if (isArabic) "أسئلة التفكير المتدرج (DOK 1–3)" else "DOK 1–3 Challenge Prompts",
                                body = if (isArabic) {
                                    "${bundle5e.dok1Ar}\n\n${bundle5e.dok2Ar}\n\n${bundle5e.dok3Ar}"
                                } else {
                                    "${bundle5e.dok1En}\n\n${bundle5e.dok2En}\n\n${bundle5e.dok3En}"
                                },
                                accent = MaterialTheme.colorScheme.secondary,
                                borderColor = cardBorder
                            )
                        }

                        3 -> {
                            // Formative Interactive Activity
                            if (options.isNotEmpty()) {
                                Card(
                                    modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                                    shape = MaterialTheme.shapes.medium,
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                                ) {
                                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = "${strings.interactiveActivity}: ${if (isArabic) lesson.activityPromptAr else lesson.activityPromptEn}",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = if (isArabic) lesson.activityQuestionAr else lesson.activityQuestionEn,
                                            style = MaterialTheme.typography.bodyLarge
                                        )

                                        options.forEachIndexed { idx, opt ->
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(
                                                        if (selectedOpt == idx) {
                                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                                        } else {
                                                            MaterialTheme.colorScheme.surface
                                                        }
                                                    )
                                                    .clickable {
                                                        selectedOpt = idx
                                                        checked = false
                                                    }
                                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                RadioButton(
                                                    selected = selectedOpt == idx,
                                                    onClick = {
                                                        selectedOpt = idx
                                                        checked = false
                                                    }
                                                )
                                                Text(text = opt, style = MaterialTheme.typography.bodyMedium)
                                            }
                                        }

                                        Button(
                                            onClick = {
                                                checked = true
                                                val isCorrect = selectedOpt == lesson.activityCorrectIndex
                                                if (isCorrect) {
                                                    onActivityComplete()
                                                    if (confettiEnabled) showConfetti = true
                                                }
                                                onPlayFeedback(isCorrect)
                                            },
                                            enabled = selectedOpt >= 0,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("lesson_check_activity_btn")
                                        ) {
                                            Icon(Icons.Default.PlayArrow, contentDescription = null)
                                            Spacer(Modifier.size(6.dp))
                                            Text(strings.checkAnswer)
                                        }

                                        AnimatedVisibility(visible = checked) {
                                            val isCorrect = selectedOpt == lesson.activityCorrectIndex
                                            Surface(
                                                color = (if (isCorrect) ChemEmerald else ChemAmber).copy(alpha = 0.16f),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                Text(
                                                    text = if (isCorrect) strings.correctFeedback else strings.tryAgainFeedback,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = if (isCorrect) ChemEmerald else ChemAmber,
                                                    modifier = Modifier.padding(12.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Exit Ticket Card
                            val exitOpts = if (isArabic) bundle5e.exitTicketOptionsAr else bundle5e.exitTicketOptionsEn
                            Card(
                                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = if (isArabic) "تذكرة الخروج السريعة" else "Lesson Exit Ticket",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = if (isArabic) bundle5e.exitTicketQAr else bundle5e.exitTicketQEn,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    exitOpts.forEachIndexed { idx, opt ->
                                        FilterChip(
                                            selected = exitChoice == idx,
                                            onClick = {
                                                exitChoice = idx
                                                exitChecked = true
                                                val ok = idx == bundle5e.exitTicketCorrectIndex
                                                if (ok) onSaveStudyNote(studyNote.copy(exitTicketDone = true))
                                                onPlayFeedback(ok)
                                            },
                                            label = { Text(opt) }
                                        )
                                    }
                                    if (exitChecked || studyNote.exitTicketDone) {
                                        val ok = exitChoice == bundle5e.exitTicketCorrectIndex || studyNote.exitTicketDone
                                        Text(
                                            text = if (ok) strings.correctFeedback else strings.tryAgainFeedback,
                                            color = if (ok) ChemEmerald else ChemAmber,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            // End of Page 3
                        }

                        4 -> {
                            // End-of-Lesson Short Quiz with Explanations
                            Card(
                                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text(
                                        text = if (isArabic) "اختبار نهاية الدرس القصير مع التفسيرات" else "End-of-Lesson Mini-Quiz & Explanations",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    miniQuizItems.forEachIndexed { qIdx, q ->
                                        val chosen = miniQuizSelected[qIdx]
                                        val opts = if (isArabic) q.optionsAr else q.optionsEn
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                                                .padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = "${qIdx + 1}. ${if (isArabic) q.questionAr else q.questionEn}",
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            opts.forEachIndexed { oIdx, optText ->
                                                FilterChip(
                                                    selected = chosen == oIdx,
                                                    onClick = {
                                                        miniQuizSelected = miniQuizSelected + (qIdx to oIdx)
                                                        val ok = oIdx == q.correctIndex
                                                        onPlayFeedback(ok)
                                                        if (ok && confettiEnabled) showConfetti = true
                                                    },
                                                    label = { Text(optText) }
                                                )
                                            }
                                            if (chosen != null) {
                                                val ok = chosen == q.correctIndex
                                                Text(
                                                    text = (if (ok) "✓ " else "✗ ") + (if (isArabic) q.explanationAr else q.explanationEn),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = if (ok) ChemEmerald else ChemAmber
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Personal E-Book Study Note Editor
                            Card(
                                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = if (isArabic) "ملاحظاتي الشخصية حول الدرس" else "Personal Lesson Study Notes",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    OutlinedTextField(
                                        value = noteDraft,
                                        onValueChange = { noteDraft = it },
                                        label = { Text(if (isArabic) "دوّن ملخصك أو أسئلتك هنا" else "Write your summary or questions") },
                                        minLines = 2,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    OutlinedButton(
                                        onClick = { onSaveStudyNote(studyNote.copy(personalNote = noteDraft)) },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(if (isArabic) "حفظ الملاحظة" else "Save Note")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Explicit Previous / Next Book Page Navigation Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (pagerState.currentPage > 0) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                        }
                    },
                    enabled = pagerState.currentPage > 0,
                    modifier = Modifier.weight(1f).testTag("lesson_prev_page_btn")
                ) {
                    Icon(Icons.Default.NavigateBefore, contentDescription = null)
                    Spacer(Modifier.size(4.dp))
                    Text(if (isArabic) "الصفحة السابقة" else "Previous Page")
                }
                Button(
                    onClick = {
                        if (pagerState.currentPage < 4) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                        }
                    },
                    enabled = pagerState.currentPage < 4,
                    modifier = Modifier.weight(1f).testTag("lesson_next_page_btn")
                ) {
                    Text(if (isArabic) "الصفحة التالية" else "Next Page")
                    Spacer(Modifier.size(4.dp))
                    Icon(Icons.Default.NavigateNext, contentDescription = null)
                }
            }

            if (unitFullyCompleted) {
                Card(
                    modifier = Modifier.border(1.5.dp, ChemEmerald, MaterialTheme.shapes.medium),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = ChemEmerald.copy(alpha = 0.14f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isArabic) "شهادة إتمام الوحدة جاهزة!" else "Unit Completion Certificate Ready!",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = ChemEmerald
                            )
                            Text(
                                text = if (isArabic) "أكملت جميع دروس هذه الوحدة بنجاح." else "You completed all lessons in this unit.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Button(onClick = onOpenCertificates, modifier = Modifier.testTag("unit_certificate_btn")) {
                            Icon(Icons.Default.EmojiEvents, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "الشهادة" else "Certificate")
                        }
                    }
                }
            }

            Button(
                onClick = onToggleComplete,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (lesson.isCompleted) ChemEmerald else MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_mark_complete_btn")
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text(if (lesson.isCompleted) strings.markIncomplete else strings.markComplete)
            }
        }

        CelebrationConfettiOverlay(visible = showConfetti && confettiEnabled && animationsEnabled)
        zoomVisual?.let { (resId, label) ->
            ZoomableVisualDialog(
                resId = resId,
                title = label,
                isArabic = isArabic,
                onDismiss = { zoomVisual = null }
            )
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    body: String,
    accent: androidx.compose.ui.graphics.Color,
    borderColor: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, MaterialTheme.shapes.medium),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = accent
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
