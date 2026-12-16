package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Surface
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.audio.ArabicIntroClip
import com.example.ui.ChemViewModel
import com.example.ui.components.AnimatedMoleculeBackdrop
import com.example.ui.i18n.stringsFor
import com.example.ui.screens.AiTeacherScreen
import com.example.ui.screens.AnimatedChemSplash
import com.example.ui.screens.BadgesCertificatesScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.ChemToolsScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.LabReportScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.MoreHubScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StudentDashboardScreen
import com.example.ui.screens.TeacherScreen
import com.example.ui.screens.VirtualLabScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.screens.games.GameCityScreen
import com.example.ui.theme.ChemUniverseTheme

object ChemRoutes {
    const val HOME = "home"
    const val LEARN = "learn"
    const val LAB = "lab"
    const val QUIZ = "quiz"
    const val MORE = "more"
    const val REPORTS = "reports"
    const val BADGES = "badges"
    const val TEACHER = "teacher"
    const val CHAT = "chat"
    const val SETTINGS = "settings"
    const val GAMES = "games"
    const val AI_TEACHER = "ai_teacher"
    const val TOOLS = "tools"
    const val STUDENT_DASH = "student_dash"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChemistryUniverseApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChemistryUniverseApp(viewModel: ChemViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isArabic = state.settings.language.isRtl
    val strings = remember(isArabic) { stringsFor(isArabic) }
    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.onAppForegroundChanged(true)
                Lifecycle.Event.ON_PAUSE -> viewModel.onAppForegroundChanged(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ChemRoutes.HOME

    var showSplash by rememberSaveable { mutableStateOf(true) }
    var showAudioSheet by remember { mutableStateOf(false) }
    var quizUnitScope by remember { mutableStateOf("all") }
    var labExperimentScope by remember { mutableStateOf<String?>(null) }
    var showTeacherPinDialog by remember { mutableStateOf(false) }
    var pendingTeacherAction by remember { mutableStateOf<(() -> Unit)?>(null) }

    LaunchedEffect(currentRoute) {
        viewModel.stopAudio()
    }

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun requestTeacherAccess(action: () -> Unit) {
        if (state.settings.teacherLockEnabled && !state.settings.isTeacherMode) {
            pendingTeacherAction = action
            showTeacherPinDialog = true
        } else {
            action()
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        ChemUniverseTheme(
            darkTheme = state.settings.isDarkMode,
            isArabic = isArabic,
            highContrast = state.settings.highContrastMode,
            fontScale = state.settings.fontScale
        ) {
            if (showSplash) {
                AnimatedChemSplash(
                    isArabic = isArabic,
                    animationsEnabled = state.settings.animationsEnabled,
                    onFinished = { showSplash = false }
                )
                return@ChemUniverseTheme
            }

            if (!state.settings.hasCompletedOnboarding) {
                WelcomeScreen(
                    state = state,
                    strings = strings,
                    onToggleLanguage = viewModel::toggleLanguage,
                    onToggleTheme = { viewModel.setDarkMode(!state.settings.isDarkMode) },
                    onEnterStudent = {
                        viewModel.stopAudio()
                        viewModel.completeOnboarding(asTeacher = false)
                    },
                    onEnterTeacher = {
                        viewModel.stopAudio()
                        viewModel.completeOnboarding(asTeacher = true)
                    },
                    onPlayArabicWelcome = { viewModel.playArabicClip(ArabicIntroClip.WELCOME) },
                    onStopAudio = viewModel::stopAudio
                )
                return@ChemUniverseTheme
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                val navItems = listOf(
                    Triple(ChemRoutes.HOME, strings.navHome, Icons.Default.Home),
                    Triple(ChemRoutes.LEARN, strings.navLearn, Icons.Default.MenuBook),
                    Triple(ChemRoutes.LAB, strings.navLab, Icons.Default.Science),
                    Triple(ChemRoutes.QUIZ, strings.navQuiz, Icons.Default.Quiz),
                    Triple(ChemRoutes.MORE, strings.navMore, Icons.Default.Apps)
                )

                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                            ),
                            title = {
                                Column {
                                    Text(
                                        text = strings.appTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = strings.grade10Tag,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            },
                            actions = {
                                FilterChip(
                                    selected = state.settings.isTeacherMode,
                                    onClick = {
                                        val next = !state.settings.isTeacherMode
                                        if (next) {
                                            requestTeacherAccess {
                                                viewModel.setTeacherMode(true)
                                                navController.navigate(ChemRoutes.TEACHER)
                                            }
                                        } else {
                                            viewModel.setTeacherMode(false)
                                        }
                                    },
                                    label = {
                                        Text(
                                            text = if (state.settings.isTeacherMode) strings.teacherMode else strings.studentMode,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(Icons.Default.School, contentDescription = null, modifier = Modifier.size(16.dp))
                                    },
                                    modifier = Modifier
                                        .widthIn(max = 112.dp)
                                        .testTag("role_switch_btn")
                                )

                                IconButton(
                                    onClick = { showAudioSheet = true },
                                    modifier = Modifier.testTag("audio_sheet_btn")
                                ) {
                                    Icon(
                                        imageVector = if (state.settings.musicMuted) Icons.Default.MusicOff else Icons.Default.MusicNote,
                                        contentDescription = strings.audioControls,
                                        tint = if (state.settings.musicMuted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary
                                    )
                                }

                                IconButton(
                                    onClick = { viewModel.setDarkMode(!state.settings.isDarkMode) },
                                    modifier = Modifier.testTag("theme_switch_btn")
                                ) {
                                    Icon(
                                        imageVector = if (state.settings.isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                                        contentDescription = if (state.settings.isDarkMode) strings.dayMode else strings.nightMode
                                    )
                                }

                                IconButton(
                                    onClick = { viewModel.toggleLanguage() },
                                    modifier = Modifier
                                        .widthIn(min = 48.dp)
                                        .testTag("language_switch_btn")
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Translate, contentDescription = strings.switchLangLabel, modifier = Modifier.size(16.dp))
                                        Text(
                                            text = strings.switchLangLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            modifier = Modifier.padding(start = 2.dp)
                                        )
                                    }
                                }
                            }
                        )
                    },
                    bottomBar = {
                        if (!useRail) {
                            NavigationBar {
                                navItems.forEach { (route, label, icon) ->
                                    NavigationBarItem(
                                        selected = currentRoute == route,
                                        onClick = { navigateTopTab(route) },
                                        icon = { Icon(icon, contentDescription = label) },
                                        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                        modifier = Modifier.testTag("nav_$route")
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (state.settings.animationsEnabled) {
                            AnimatedMoleculeBackdrop(
                                alphaScale = if (state.settings.isDarkMode) 0.25f else 0.14f
                            )
                        }

                        Row(modifier = Modifier.fillMaxSize()) {
                            if (useRail) {
                                NavigationRail(containerColor = Color.Transparent) {
                                    navItems.forEach { (route, label, icon) ->
                                        NavigationRailItem(
                                            selected = currentRoute == route,
                                            onClick = { navigateTopTab(route) },
                                            icon = { Icon(icon, contentDescription = label) },
                                            label = { Text(label, maxLines = 1) },
                                            modifier = Modifier.testTag("rail_$route")
                                        )
                                    }
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxSize(),
                                contentAlignment = Alignment.TopCenter
                            ) {
                                Box(
                                    modifier = Modifier
                                        .widthIn(max = 880.dp)
                                        .fillMaxSize()
                                ) {
                                    NavHost(
                                        navController = navController,
                                        startDestination = ChemRoutes.HOME,
                                        enterTransition = {
                                            if (state.settings.animationsEnabled) fadeIn(tween(240)) else EnterTransition.None
                                        },
                                        exitTransition = {
                                            if (state.settings.animationsEnabled) fadeOut(tween(180)) else ExitTransition.None
                                        }
                                    ) {
                                        composable(ChemRoutes.HOME) {
                                            HomeDashboardScreen(
                                                state = state,
                                                strings = strings,
                                                onOpenUnit = { unitId ->
                                                    viewModel.setUnitFilter(unitId)
                                                    navigateTopTab(ChemRoutes.LEARN)
                                                },
                                                onOpenLesson = { lessonId ->
                                                    viewModel.requestOpenLesson(lessonId)
                                                    navigateTopTab(ChemRoutes.LEARN)
                                                },
                                                onNavigateLab = { navigateTopTab(ChemRoutes.LAB) },
                                                onNavigateQuiz = {
                                                    quizUnitScope = "all"
                                                    navigateTopTab(ChemRoutes.QUIZ)
                                                },
                                                onNavigateGames = { navController.navigate(ChemRoutes.GAMES) },
                                                onNavigateAiTeacher = { navController.navigate(ChemRoutes.AI_TEACHER) },
                                                onNavigateTools = { navController.navigate(ChemRoutes.TOOLS) },
                                                onNavigateStudentDash = { navController.navigate(ChemRoutes.STUDENT_DASH) },
                                                onNavigateReports = { navController.navigate(ChemRoutes.REPORTS) },
                                                onNavigateBadges = { navController.navigate(ChemRoutes.BADGES) },
                                                onNavigateTeacher = {
                                                    requestTeacherAccess {
                                                        viewModel.setTeacherMode(true)
                                                        navController.navigate(ChemRoutes.TEACHER)
                                                    }
                                                },
                                                onNavigateChat = { navController.navigate(ChemRoutes.CHAT) },
                                                onNavigateSettings = { navController.navigate(ChemRoutes.SETTINGS) },
                                                onSpeakText = viewModel::speakText,
                                                onAnswerDailyChallenge = viewModel::logDailyChallenge,
                                                onRefreshConnectivity = { viewModel.refreshConnectivity() },
                                                onPlayArabicWelcome = { viewModel.playArabicClip(ArabicIntroClip.WELCOME) },
                                                onStopAudio = viewModel::stopAudio
                                            )
                                        }
                                        composable(ChemRoutes.LEARN) {
                                            LearnScreen(
                                                state = state,
                                                strings = strings,
                                                onSelectUnitFilter = viewModel::setUnitFilter,
                                                onToggleComplete = viewModel::toggleLessonCompletion,
                                                onActivityComplete = viewModel::completeLessonActivity,
                                                onSaveStudyNote = viewModel::saveStudyNote,
                                                onMarkLessonOpened = viewModel::setLastOpenedLessonId,
                                                onOpenVirtualLab = { lessonOrUnitId ->
                                                    labExperimentScope = mapLessonOrUnitToExperimentId(lessonOrUnitId)
                                                    navigateTopTab(ChemRoutes.LAB)
                                                },
                                                onSpeakText = viewModel::speakText,
                                                onPauseAudio = viewModel::pauseOrResumeAudio,
                                                onReplayAudio = viewModel::replayAudio,
                                                onStopAudio = viewModel::stopAudio,
                                                onPlayFeedback = viewModel::playFeedback,
                                                onStartUnitQuiz = { unitId ->
                                                    quizUnitScope = unitId
                                                    navigateTopTab(ChemRoutes.QUIZ)
                                                },
                                                onOpenCertificates = { navController.navigate(ChemRoutes.BADGES) },
                                                onConsumePendingLesson = viewModel::consumePendingLesson,
                                                onPlayArabicIntro = { viewModel.playArabicClip(ArabicIntroClip.LESSONS) }
                                            )
                                        }
                                        composable(ChemRoutes.LAB) {
                                            VirtualLabScreen(
                                                state = state,
                                                strings = strings,
                                                initialExperimentId = labExperimentScope,
                                                onUpdateLab = viewModel::updateVirtualLab,
                                                onCreateLabReport = { reportDraft ->
                                                    viewModel.setReportDraft(reportDraft)
                                                    navController.navigate(ChemRoutes.REPORTS)
                                                },
                                                onSpeakText = viewModel::speakText,
                                                onPlayFeedback = viewModel::playFeedback,
                                                onPlayLabSfx = viewModel::playLabSfx,
                                                onPlayArabicIntro = { viewModel.playArabicClip(ArabicIntroClip.LAB) },
                                                onStopAudio = viewModel::stopAudio
                                            )
                                        }
                                        composable(ChemRoutes.QUIZ) {
                                            QuizScreen(
                                                state = state,
                                                strings = strings,
                                                initialUnitId = quizUnitScope,
                                                onSetDuration = viewModel::setQuizDuration,
                                                onSetPerQuestionTimer = viewModel::setPerQuestionTimer,
                                                onRecordAttempt = viewModel::recordQuizAttempt,
                                                onSpeakText = viewModel::speakText,
                                                onPlayFeedback = viewModel::playFeedback,
                                                onOpenUnit = { unitId ->
                                                    viewModel.setUnitFilter(unitId)
                                                    navigateTopTab(ChemRoutes.LEARN)
                                                },
                                                onOpenLesson = { lessonId ->
                                                    viewModel.requestOpenLesson(lessonId)
                                                    navigateTopTab(ChemRoutes.LEARN)
                                                },
                                                onAwardCertificate = viewModel::saveCertificateRecord,
                                                onOpenBadges = { navController.navigate(ChemRoutes.BADGES) },
                                                onPlayArabicIntro = { viewModel.playArabicClip(ArabicIntroClip.QUIZ) },
                                                onStopAudio = viewModel::stopAudio
                                            )
                                        }
                                        composable(ChemRoutes.MORE) {
                                            MoreHubScreen(
                                                isArabic = isArabic,
                                                strings = strings,
                                                onNavigateGames = { navController.navigate(ChemRoutes.GAMES) },
                                                onNavigateAiTeacher = { navController.navigate(ChemRoutes.AI_TEACHER) },
                                                onNavigateTools = { navController.navigate(ChemRoutes.TOOLS) },
                                                onNavigateStudentDash = { navController.navigate(ChemRoutes.STUDENT_DASH) },
                                                onNavigateReports = { navController.navigate(ChemRoutes.REPORTS) },
                                                onNavigateBadges = { navController.navigate(ChemRoutes.BADGES) },
                                                onNavigateTeacher = {
                                                    requestTeacherAccess {
                                                        viewModel.setTeacherMode(true)
                                                        navController.navigate(ChemRoutes.TEACHER)
                                                    }
                                                },
                                                onNavigateChat = { navController.navigate(ChemRoutes.CHAT) },
                                                onNavigateSettings = { navController.navigate(ChemRoutes.SETTINGS) }
                                            )
                                        }
                                        composable(ChemRoutes.GAMES) {
                                            GameCityScreen(
                                                state = state,
                                                onRecordGameScore = viewModel::recordGameScore,
                                                onSpeakText = viewModel::speakText,
                                                onPlayFeedback = viewModel::playFeedback,
                                                onPlayArabicIntro = { viewModel.playArabicClip(ArabicIntroClip.GAMES) },
                                                onStopAudio = viewModel::stopAudio
                                            )
                                        }
                                        composable(ChemRoutes.AI_TEACHER) {
                                            AiTeacherScreen(
                                                state = state,
                                                onAskQuestion = viewModel::askAiTeacher,
                                                onSetPreferCloudGemini = viewModel::setPreferCloudGemini,
                                                onSpeakText = viewModel::speakText,
                                                onOpenSuggestedRoute = { routeKey ->
                                                    when (routeKey) {
                                                        "tools" -> navController.navigate(ChemRoutes.TOOLS)
                                                        "lab" -> navigateTopTab(ChemRoutes.LAB)
                                                        "learn" -> navigateTopTab(ChemRoutes.LEARN)
                                                        "quiz" -> navigateTopTab(ChemRoutes.QUIZ)
                                                        "games" -> navController.navigate(ChemRoutes.GAMES)
                                                        else -> navigateTopTab(ChemRoutes.LEARN)
                                                    }
                                                }
                                            )
                                        }
                                        composable(ChemRoutes.TOOLS) {
                                            ChemToolsScreen(isArabic = isArabic)
                                        }
                                        composable(ChemRoutes.STUDENT_DASH) {
                                            StudentDashboardScreen(
                                                state = state,
                                                onSubmitAssignment = viewModel::submitAssignment,
                                                onOpenUnit = { unitId ->
                                                    viewModel.setUnitFilter(unitId)
                                                    navigateTopTab(ChemRoutes.LEARN)
                                                },
                                                onOpenLesson = { lessonId ->
                                                    viewModel.requestOpenLesson(lessonId)
                                                    navigateTopTab(ChemRoutes.LEARN)
                                                },
                                                onOpenAiTeacher = { navController.navigate(ChemRoutes.AI_TEACHER) },
                                                onSaveCloudSyncConfig = viewModel::setCloudSyncConfig,
                                                onPushCloudSync = viewModel::syncPushToCloud,
                                                onPullCloudSync = viewModel::syncPullFromCloud,
                                                onPlayArabicIntro = { viewModel.playArabicClip(ArabicIntroClip.DASHBOARD) },
                                                onStopAudio = viewModel::stopAudio
                                            )
                                        }
                                        composable(ChemRoutes.REPORTS) {
                                            LabReportScreen(
                                                state = state,
                                                strings = strings,
                                                onSelectDraft = viewModel::setReportDraft,
                                                onSaveReport = { viewModel.saveLabReport(it) },
                                                onDeleteReport = viewModel::deleteLabReport
                                            )
                                        }
                                        composable(ChemRoutes.BADGES) {
                                            BadgesCertificatesScreen(
                                                state = state,
                                                strings = strings,
                                                onUpdateStudentName = viewModel::setStudentName,
                                                onUpdateTeacherName = viewModel::setTeacherName,
                                                onSaveCertificateRecord = viewModel::saveCertificateRecord,
                                                onPlayArabicIntro = { viewModel.playArabicClip(ArabicIntroClip.CERTIFICATE) },
                                                onStopAudio = viewModel::stopAudio
                                            )
                                        }
                                        composable(ChemRoutes.TEACHER) {
                                            TeacherScreen(
                                                state = state,
                                                strings = strings,
                                                onSaveUnit = viewModel::saveUnit,
                                                onDeleteUnit = viewModel::deleteUnit,
                                                onSwapUnits = viewModel::swapUnitOrder,
                                                onSaveLesson = viewModel::saveLesson,
                                                onDeleteLesson = viewModel::deleteLesson,
                                                onSwapLessons = viewModel::swapLessonOrder,
                                                onSavePlan = viewModel::saveLessonPlan,
                                                onDeletePlan = viewModel::deleteLessonPlan,
                                                onSaveQuestion = viewModel::saveQuizQuestion,
                                                onDeleteQuestion = viewModel::deleteQuizQuestion,
                                                onSaveStudent = viewModel::saveStudent,
                                                onSelectStudent = viewModel::selectStudent,
                                                onDeleteStudent = viewModel::deleteStudent,
                                                onSaveClass = viewModel::saveClass,
                                                onDeleteClass = viewModel::deleteClass,
                                                onSaveAssignment = viewModel::saveAssignment,
                                                onDeleteAssignment = viewModel::deleteAssignment,
                                                onUpdateTeacherName = viewModel::setTeacherName,
                                                onSaveCloudSyncConfig = viewModel::setCloudSyncConfig,
                                                onPushCloudSync = viewModel::syncPushToCloud,
                                                onPullCloudSync = viewModel::syncPullFromCloud,
                                                onOpenReportEditor = { report ->
                                                    viewModel.setReportDraft(report)
                                                    navController.navigate(ChemRoutes.REPORTS)
                                                }
                                            )
                                        }
                                        composable(ChemRoutes.CHAT) {
                                            ChatScreen(
                                                state = state,
                                                strings = strings,
                                                onSwitchRole = viewModel::setTeacherMode,
                                                onSendMessage = viewModel::sendChatMessage
                                            )
                                        }
                                        composable(ChemRoutes.SETTINGS) {
                                            SettingsScreen(
                                                state = state,
                                                strings = strings,
                                                onToggleLanguage = viewModel::toggleLanguage,
                                                onSetDarkMode = viewModel::setDarkMode,
                                                onSetHighContrast = viewModel::setHighContrastMode,
                                                onSetFontScale = viewModel::setFontScale,
                                                onSetSimplifiedReading = viewModel::setSimplifiedReadingMode,
                                                onSetExtraQuizTime = viewModel::setExtraQuizTimeMultiplier,
                                                onSetMusicMuted = viewModel::setMusicMuted,
                                                onSetMusicVolume = viewModel::setMusicVolume,
                                                onSetVoiceMuted = viewModel::setVoiceMuted,
                                                onSetVoiceVolume = viewModel::setVoiceVolume,
                                                onSetVoiceLanguage = viewModel::setVoiceLanguage,
                                                onSetSpeechRate = viewModel::setSpeechRate,
                                                onPreviewEnglishVoice = viewModel::previewEnglishVoice,
                                                onPreviewArabicVoice = viewModel::previewArabicVoice,
                                                onSetSfxMuted = viewModel::setSfxMuted,
                                                onSetSfxVolume = viewModel::setSfxVolume,
                                                onSetConfetti = viewModel::setConfettiEnabled,
                                                onSetAnimations = viewModel::setAnimationsEnabled,
                                                onSetPreferCloudGemini = viewModel::setPreferCloudGemini,
                                                onSaveCloudSyncConfig = viewModel::setCloudSyncConfig,
                                                onPushCloudSync = viewModel::syncPushToCloud,
                                                onPullCloudSync = viewModel::syncPullFromCloud,
                                                onReopenWelcome = viewModel::reopenOnboarding,
                                                onResetData = viewModel::resetAllLocalData,
                                                onSetTeacherLockEnabled = viewModel::setTeacherLockEnabled,
                                                onSetTeacherPinCode = viewModel::setTeacherPinCode
                                            )
                                        }
                                    }
                                    // Live Voice Transcript Bar while speaking or paused
                                    androidx.compose.animation.AnimatedVisibility(
                                        visible = (state.isSpeaking || state.isAudioPaused) && state.currentTranscript.isNotBlank(),
                                        enter = fadeIn() + slideInVertically { it / 2 },
                                        exit = fadeOut() + slideOutVertically { it / 2 },
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Surface(
                                            shape = MaterialTheme.shapes.medium,
                                            tonalElevation = 6.dp,
                                            shadowElevation = 6.dp,
                                            color = MaterialTheme.colorScheme.inverseSurface,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("live_voice_transcript_pill")
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.inversePrimary,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Text(
                                                    text = state.currentTranscript,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.inverseOnSurface,
                                                    maxLines = 2,
                                                    overflow = TextOverflow.Ellipsis,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                IconButton(
                                                    onClick = viewModel::pauseOrResumeAudio,
                                                    modifier = Modifier.size(36.dp).testTag("transcript_pause_btn")
                                                ) {
                                                    Icon(
                                                        imageVector = if (state.isAudioPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                                                        contentDescription = if (state.isAudioPaused) "Resume" else "Pause",
                                                        tint = MaterialTheme.colorScheme.inversePrimary
                                                    )
                                                }
                                                IconButton(
                                                    onClick = viewModel::stopAudio,
                                                    modifier = Modifier.size(36.dp).testTag("transcript_stop_btn")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Stop,
                                                        contentDescription = "Stop",
                                                        tint = MaterialTheme.colorScheme.errorContainer
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (showAudioSheet) {
                    ModalBottomSheet(onDismissRequest = { showAudioSheet = false }) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(strings.audioControls, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(strings.backgroundMusic, style = MaterialTheme.typography.bodyLarge)
                                Switch(checked = !state.settings.musicMuted, onCheckedChange = { viewModel.setMusicMuted(!it) })
                            }
                            Text("${strings.musicVolume}: ${(state.settings.musicVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                            Slider(value = state.settings.musicVolume, onValueChange = viewModel::setMusicVolume, valueRange = 0f..1f)

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(strings.voiceNarration, style = MaterialTheme.typography.bodyLarge)
                                Switch(checked = !state.settings.voiceMuted, onCheckedChange = { viewModel.setVoiceMuted(!it) })
                            }
                            Text("${strings.voiceVolume}: ${(state.settings.voiceVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                            Slider(value = state.settings.voiceVolume, onValueChange = viewModel::setVoiceVolume, valueRange = 0f..1f)

                            Text("${strings.narrationSpeed}: ${"%.2f".format(state.settings.speechRate)}x", style = MaterialTheme.typography.labelLarge)
                            Slider(value = state.settings.speechRate, onValueChange = viewModel::setSpeechRate, valueRange = 0.70f..1.25f)

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(strings.soundEffects, style = MaterialTheme.typography.bodyLarge)
                                Switch(checked = !state.settings.sfxMuted, onCheckedChange = { viewModel.setSfxMuted(!it) })
                            }
                            Text("${strings.sfxVolume}: ${(state.settings.sfxVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                            Slider(value = state.settings.sfxVolume, onValueChange = viewModel::setSfxVolume, valueRange = 0f..1f)

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { viewModel.previewEnglishVoice() }, modifier = Modifier.weight(1f)) {
                                    Text("Preview EN", maxLines = 1)
                                }
                                OutlinedButton(onClick = { viewModel.previewArabicVoice() }, modifier = Modifier.weight(1f)) {
                                    Text("Preview AR", maxLines = 1)
                                }
                            }

                            Button(onClick = { viewModel.playFeedback(true) }, modifier = Modifier.fillMaxWidth()) {
                                Text(strings.encourageMe)
                            }
                            Spacer(Modifier.size(12.dp))
                        }
                    }
                }
                if (showTeacherPinDialog) {
                    var pinEntry by remember { mutableStateOf("") }
                    var pinErr by remember { mutableStateOf(false) }
                    AlertDialog(
                        onDismissRequest = {
                            showTeacherPinDialog = false
                            pendingTeacherAction = null
                        },
                        title = { Text(if (isArabic) "أدخل رمز PIN للمعلم" else "Enter Teacher PIN") },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = if (isArabic) "هذه اللوحة محمية برمز سري خاص بالمعلم." else "Teacher Studio is protected by your PIN code.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                OutlinedTextField(
                                    value = pinEntry,
                                    onValueChange = {
                                        if (it.length <= 8 && it.all(Char::isDigit)) {
                                            pinEntry = it
                                            pinErr = false
                                        }
                                    },
                                    label = { Text("PIN") },
                                    singleLine = true,
                                    isError = pinErr
                                )
                                if (pinErr) {
                                    Text(
                                        text = if (isArabic) "الرمز غير صحيح، حاول مرة أخرى." else "Incorrect PIN, please try again.",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        },
                        confirmButton = {
                            Button(onClick = {
                                if (pinEntry == state.settings.teacherPinCode) {
                                    showTeacherPinDialog = false
                                    val act = pendingTeacherAction
                                    pendingTeacherAction = null
                                    act?.invoke()
                                } else {
                                    pinErr = true
                                    viewModel.playFeedback(false)
                                }
                            }) { Text(if (isArabic) "دخول" else "Unlock") }
                        },
                        dismissButton = {
                            TextButton(onClick = {
                                showTeacherPinDialog = false
                                pendingTeacherAction = null
                            }) { Text(strings.cancel) }
                        }
                    )
                }
            }
        }
    }
}

private fun mapLessonOrUnitToExperimentId(lessonOrUnitId: String): String = when (lessonOrUnitId) {
    "u1_l1" -> "atom_isotopes_lab"
    "u1_l2" -> "electron_config_lab"
    "u1_l3" -> "periodic_trends_lab"
    "u1_l4" -> "flame_test_spectra"
    "u1_l5" -> "periodic_trends_lab"
    "u2_l1" -> "ionic_covalent_lab"
    "u2_l2" -> "vsepr_shapes_lab"
    "u2_l3" -> "imf_boiling_lab"
    "u2_l4" -> "electrolyte_conductivity"
    "u2_l5" -> "crystal_lattice_melt"
    "u3_l1" -> "conservation_balance_lab"
    "u3_l2" -> "single_replacement_series"
    "u3_l3" -> "limiting_reactant_balloon"
    "u3_l4" -> "physical_chemical_changes_lab"
    "u3_l5" -> "limiting_reactant_balloon"
    "u4_l1" -> "indicators_dissolving"
    "u4_l2" -> "vinegar_baking_soda"
    "u4_l3", "u4_l5" -> "titration_burette"
    "u4_l4" -> "ph_dilution_series"
    "u5_l1" -> "boyles_law_piston"
    "u5_l2" -> "calorimetry_exo_endo"
    "u5_l3" -> "catalyst_energy_hill"
    "u5_l4" -> "charles_law_balloon"
    "u5_l5" -> "reversible_equilibrium"
    "unit_1" -> "flame_test_spectra"
    "unit_2" -> "electrolyte_conductivity"
    "unit_3" -> "double_replacement_precip"
    "unit_4" -> "titration_burette"
    "unit_5" -> "boyles_law_piston"
    else -> "vinegar_baking_soda"
}

