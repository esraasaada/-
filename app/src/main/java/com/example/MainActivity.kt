package com.example

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Translate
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.ui.ChemViewModel
import com.example.ui.components.AnimatedMoleculeBackdrop
import com.example.ui.i18n.stringsFor
import com.example.ui.screens.BadgesCertificatesScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.LabReportScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.MoreHubScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TeacherScreen
import com.example.ui.screens.VirtualLabScreen
import com.example.ui.screens.WelcomeScreen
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

    val context = LocalContext.current
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ChemRoutes.HOME

    var showAudioSheet by remember { mutableStateOf(false) }
    var quizUnitScope by remember { mutableStateOf("all") }

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        ChemUniverseTheme(
            darkTheme = state.settings.isDarkMode,
            isArabic = isArabic
        ) {
            if (!state.settings.hasCompletedOnboarding) {
                WelcomeScreen(
                    state = state,
                    strings = strings,
                    onToggleLanguage = viewModel::toggleLanguage,
                    onToggleTheme = { viewModel.setDarkMode(!state.settings.isDarkMode) },
                    onEnterStudent = { viewModel.completeOnboarding(asTeacher = false) },
                    onEnterTeacher = {
                        viewModel.completeOnboarding(asTeacher = true)
                    }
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
                                        viewModel.setTeacherMode(next)
                                        if (next) navController.navigate(ChemRoutes.TEACHER)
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
                                        .widthIn(max = 840.dp)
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
                                                onNavigateLab = { navigateTopTab(ChemRoutes.LAB) },
                                                onNavigateQuiz = {
                                                    quizUnitScope = "all"
                                                    navigateTopTab(ChemRoutes.QUIZ)
                                                },
                                                onNavigateReports = { navController.navigate(ChemRoutes.REPORTS) },
                                                onNavigateBadges = { navController.navigate(ChemRoutes.BADGES) },
                                                onNavigateTeacher = { navController.navigate(ChemRoutes.TEACHER) },
                                                onNavigateChat = { navController.navigate(ChemRoutes.CHAT) },
                                                onNavigateSettings = { navController.navigate(ChemRoutes.SETTINGS) },
                                                onRefreshConnectivity = { viewModel.refreshConnectivity() }
                                            )
                                        }
                                        composable(ChemRoutes.LEARN) {
                                            LearnScreen(
                                                state = state,
                                                strings = strings,
                                                onSelectUnitFilter = viewModel::setUnitFilter,
                                                onToggleComplete = viewModel::toggleLessonCompletion,
                                                onActivityComplete = viewModel::completeLessonActivity,
                                                onSpeakText = viewModel::speakText,
                                                onPauseAudio = viewModel::pauseOrResumeAudio,
                                                onReplayAudio = viewModel::replayAudio,
                                                onStopAudio = viewModel::stopAudio,
                                                onPlayFeedback = viewModel::playFeedback,
                                                onStartUnitQuiz = { unitId ->
                                                    quizUnitScope = unitId
                                                    navigateTopTab(ChemRoutes.QUIZ)
                                                }
                                            )
                                        }
                                        composable(ChemRoutes.LAB) {
                                            VirtualLabScreen(
                                                state = state,
                                                strings = strings,
                                                onUpdateLab = viewModel::updateVirtualLab,
                                                onCreateLabReport = { reportDraft ->
                                                    viewModel.setReportDraft(reportDraft)
                                                    navController.navigate(ChemRoutes.REPORTS)
                                                },
                                                onSpeakText = viewModel::speakText,
                                                onPlayFeedback = viewModel::playFeedback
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
                                                onPlayFeedback = viewModel::playFeedback
                                            )
                                        }
                                        composable(ChemRoutes.MORE) {
                                            MoreHubScreen(
                                                strings = strings,
                                                onNavigateReports = { navController.navigate(ChemRoutes.REPORTS) },
                                                onNavigateBadges = { navController.navigate(ChemRoutes.BADGES) },
                                                onNavigateTeacher = { navController.navigate(ChemRoutes.TEACHER) },
                                                onNavigateChat = { navController.navigate(ChemRoutes.CHAT) },
                                                onNavigateSettings = { navController.navigate(ChemRoutes.SETTINGS) }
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
                                                onUpdateTeacherName = viewModel::setTeacherName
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
                                                onUpdateTeacherName = viewModel::setTeacherName,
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
                                                onReopenWelcome = viewModel::reopenOnboarding,
                                                onResetData = viewModel::resetAllLocalData
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (state.missingArabicVoiceAlert) {
                    AlertDialog(
                        onDismissRequest = viewModel::dismissMissingArabicAlert,
                        title = { Text(strings.missingArabicVoiceTitle) },
                        text = { Text(strings.missingArabicVoiceBody) },
                        confirmButton = {
                            Button(
                                onClick = {
                                    viewModel.dismissMissingArabicAlert()
                                    runCatching {
                                        val intent = Intent("com.android.settings.TTS_SETTINGS").apply {
                                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        }
                                        context.startActivity(intent)
                                    }
                                }
                            ) {
                                Text(strings.openTtsSettingsBtn)
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = viewModel::dismissMissingArabicAlert) {
                                Text(strings.cancel)
                            }
                        }
                    )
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
                                androidx.compose.material3.OutlinedButton(onClick = { viewModel.previewEnglishVoice() }, modifier = Modifier.weight(1f)) {
                                    Text("Preview EN", maxLines = 1)
                                }
                                androidx.compose.material3.OutlinedButton(onClick = { viewModel.previewArabicVoice() }, modifier = Modifier.weight(1f)) {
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
            }
        }
    }
}
