package com.example.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.UnitEntity
import com.example.data.ai.GeminiChemClient
import com.example.domain.model.ChemCurriculum5E
import com.example.domain.model.TeacherAttribution
import com.example.ui.ChemUiState
import com.example.ui.components.AnimatedAtomBadge
import com.example.ui.components.AnimatedTeacherAvatar
import com.example.ui.components.TeacherExpressionState
import com.example.ui.components.UnitTopicIllustration
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import java.util.Calendar
import kotlin.math.roundToInt

@Composable
fun HomeDashboardScreen(
    state: ChemUiState,
    strings: AppStrings,
    onOpenUnit: (String) -> Unit,
    onOpenLesson: (String) -> Unit = {},
    onNavigateLab: () -> Unit,
    onNavigateQuiz: () -> Unit,
    onNavigateGames: () -> Unit,
    onNavigateAiTeacher: () -> Unit,
    onNavigateTools: () -> Unit,
    onNavigateStudentDash: () -> Unit,
    onNavigateReports: () -> Unit,
    onNavigateBadges: () -> Unit,
    onNavigateTeacher: () -> Unit,
    onNavigateChat: () -> Unit,
    onNavigateSettings: () -> Unit,
    onSpeakText: (String) -> Unit,
    onAnswerDailyChallenge: (String, Boolean) -> Unit,
    onRefreshConnectivity: () -> Unit,
    onPlayArabicWelcome: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isArabic = state.settings.language.isRtl
    val isDark = state.settings.isDarkMode
    val latestAttempt = state.quizAttempts.firstOrNull()
    val latestReport = state.labReports.firstOrNull()
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)
    val dayIndex = remember { Calendar.getInstance().get(Calendar.DAY_OF_YEAR) }
    val dailyFact = remember(dayIndex) {
        ChemCurriculum5E.dailyFacts[dayIndex % ChemCurriculum5E.dailyFacts.size]
    }
    val dailyQuestion = remember(dayIndex, state.quizQuestions) {
        val mcqPool = state.quizQuestions.filter { it.questionType == "MCQ" || it.questionType == "TRUE_FALSE" }
        mcqPool.getOrNull(dayIndex % mcqPool.size.coerceAtLeast(1))
    }
    var selectedDailyChoice by remember { mutableIntStateOf(-1) }
    var dailyFeedbackShown by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Bright Welcoming Student Hero Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, cardBorder, MaterialTheme.shapes.large)
                    .testTag("home_hero_card"),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(defaultElevation = if (isDark) 2.dp else 3.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Box(modifier = Modifier.fillMaxWidth().height(210.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_student_learning_light_1796294246883),
                        contentDescription = if (isArabic) {
                            "طالب ببشرة فاتحة يدرس الكيمياء مع جزيئات الماء والميثان والجدول الدوري"
                        } else {
                            "Grade 10 student exploring molecules, periodic table, and interactive chemistry"
                        },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFF0B2B45).copy(alpha = 0.25f),
                                        Color(0xFF0A223D).copy(alpha = 0.88f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.90f),
                                shape = RoundedCornerShape(50.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.OfflinePin,
                                        contentDescription = null,
                                        tint = Color(0xFF008B84),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = strings.offlineReady,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0F2038)
                                    )
                                }
                            }
                            if (state.settings.animationsEnabled) {
                                AnimatedAtomBadge(modifier = Modifier.size(44.dp))
                            }
                        }

                        Column {
                            Text(
                                text = "Chemistry Universe | عالم الكيمياء",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = if (state.settings.isTeacherMode) {
                                    "${strings.teacherMode}: ${state.settings.teacherName}"
                                } else {
                                    val rankLabel = if (isArabic) state.currentRank.titleAr else state.currentRank.titleEn
                                    "${state.settings.studentName} • $rankLabel (${state.xpPoints} XP)"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFB8F8F4)
                            )
                            Spacer(Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                LinearProgressIndicator(
                                    progress = { state.overallProgress },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(9.dp)
                                        .clip(RoundedCornerShape(50.dp)),
                                    color = Color(0xFF2DD4BF),
                                    trackColor = Color.White.copy(alpha = 0.25f),
                                    strokeCap = StrokeCap.Round
                                )
                                Text(
                                    text = "${(state.overallProgress * 100).roundToInt()}%",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontFamily = JetBrainsMonoFamily,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3D Chemistry Teacher Card + Voice Greeting (Prepared by: Mrs. Israa Abu Saada)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val homeGreeting = if (isArabic) {
                        "مرحباً بك في تطبيق عالم الكيمياء، إعداد المعلمة: إسراء أبو سعادة. هيا نكتشف الذرات والتفاعلات!"
                    } else {
                        "Welcome to Chemistry Universe, prepared by: Mrs. Israa Abu Saada. Let's explore atoms and reactions!"
                    }
                    AnimatedTeacherAvatar(
                        expression = if (state.isSpeaking) TeacherExpressionState.SPEAKING else TeacherExpressionState.TEACHING,
                        animationsEnabled = state.settings.animationsEnabled,
                        isArabic = isArabic,
                        size = 66.dp,
                        onTap = {
                            if (isArabic) onPlayArabicWelcome() else onSpeakText(homeGreeting)
                        }
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (isArabic) TeacherAttribution.NAME_AR else TeacherAttribution.NAME_EN,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isArabic) "أهلاً بك في عالم الكيمياء! جرّب 18 لعبة تعليمية و28 تجربة مختبر والمعلم الذكي."
                            else "Welcome to Grade 10 Chemistry! Explore 28 virtual labs, 18 games & AI tutor.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = {
                            if (isArabic) onPlayArabicWelcome() else onSpeakText(homeGreeting)
                        },
                        modifier = Modifier.testTag("home_teacher_voice_greeting_btn")
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = if (isArabic) "استمع للمقدمة" else "Play voice welcome",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // Progress Metrics Row (with Rank + Streak)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatPillCard(
                    modifier = Modifier.weight(1f).border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    label = strings.lessonsCompleted,
                    value = "${state.completedLessonsCount}/${state.totalLessonsCount}",
                    accent = MaterialTheme.colorScheme.primary,
                    icon = Icons.Default.MenuBook
                )
                StatPillCard(
                    modifier = Modifier.weight(1f).border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    label = strings.quizBestScore,
                    value = "${state.bestQuizPercent}%",
                    accent = MaterialTheme.colorScheme.secondary,
                    icon = Icons.Default.Quiz
                )
                StatPillCard(
                    modifier = Modifier.weight(1f).border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    label = strings.labStatus,
                    value = "${state.completedLabsCount}/28",
                    accent = if (state.completedLabsCount > 0) ChemEmerald else ChemAmber,
                    icon = Icons.Default.Science
                )
                StatPillCard(
                    modifier = Modifier.weight(1f).border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    label = if (isArabic) "السلسلة" else "Streak",
                    value = "${state.settings.streakDays}d",
                    accent = ChemGold,
                    icon = Icons.Default.LocalFireDepartment
                )
            }
        }

        // Resume Last Lesson + Daily Chemistry Fact & Daily Challenge
        item {
            val resumeLesson = state.lessons.find { it.id == state.settings.lastOpenedLessonId }
                ?: state.lessons.firstOrNull { !it.isCompleted }
                ?: state.lessons.firstOrNull()
            if (resumeLesson != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                        .clickable { onOpenLesson(resumeLesson.id) },
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hijab_student_3d),
                            contentDescription = if (isArabic) "طالبة كيمياء ترتدي معطف المختبر ونظارات السلامة" else "Grade 10 student in lab coat and safety goggles",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(54.dp).clip(RoundedCornerShape(12.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (isArabic) "استئناف آخر درس" else "Resume Learning",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "U${resumeLesson.unitOrder}.${resumeLesson.lessonOrder}: ${if (isArabic) resumeLesson.titleAr else resumeLesson.titleEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Button(onClick = { onOpenLesson(resumeLesson.id) }) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "متابعة" else "Continue")
                        }
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = ChemAmber)
                        Text(
                            text = if (isArabic) "معلومة اليوم: ${dailyFact.titleAr}" else "Fact of the Day: ${dailyFact.titleEn}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = if (isArabic) dailyFact.bodyAr else dailyFact.bodyEn,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (dailyQuestion != null) {
            item {
                val opts = (if (isArabic) dailyQuestion.optionsAr else dailyQuestion.optionsEn)
                    .split("|").filter { it.isNotBlank() }
                val correctIdx = dailyQuestion.correctAnswer.toIntOrNull() ?: 0
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text(
                                    text = if (isArabic) "تحدي اليوم (+40 XP)" else "Daily Chemistry Challenge (+40 XP)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (state.isTodayChallengeDone) {
                                Surface(color = ChemEmerald.copy(alpha = 0.18f), shape = RoundedCornerShape(50.dp)) {
                                    Text(
                                        text = if (isArabic) "مكتمل ✓" else "Done ✓",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ChemEmerald,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            text = if (isArabic) dailyQuestion.questionAr else dailyQuestion.questionEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (!state.isTodayChallengeDone && !dailyFeedbackShown) {
                            opts.forEachIndexed { idx, opt ->
                                OutlinedButton(
                                    onClick = {
                                        selectedDailyChoice = idx
                                        dailyFeedbackShown = true
                                        onAnswerDailyChallenge(dailyQuestion.id, idx == correctIdx)
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(opt, modifier = Modifier.fillMaxWidth())
                                }
                            }
                        } else if (dailyFeedbackShown) {
                            val ok = selectedDailyChoice == correctIdx
                            Text(
                                text = if (ok) strings.correctFeedback else (if (isArabic) dailyQuestion.explanationAr else dailyQuestion.explanationEn),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (ok) ChemEmerald else ChemAmber
                            )
                        }
                    }
                }
            }
        }

        // Recent Activity & Achievements Summary
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                    .animateContentSize(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isArabic) "النشاط الأخير والإنجازات" else "Recent Activity & Achievements",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    val unlockedBadges = state.badges.count { it.isUnlocked }
                    Text(
                        text = if (isArabic) {
                            "الأوسمة المفتوحة: $unlockedBadges/${state.badges.size} • أحدث تقرير: ${latestReport?.title ?: "لا يوجد بعد"}"
                        } else {
                            "Badges unlocked: $unlockedBadges/${state.badges.size} • Latest report: ${latestReport?.title ?: "None yet"}"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (latestAttempt != null) {
                        Text(
                            text = if (isArabic) {
                                "آخر اختبار: ${latestAttempt.score}/${latestAttempt.totalQuestions} (${latestAttempt.unitTitleAr})"
                            } else {
                                "Latest quiz: ${latestAttempt.score}/${latestAttempt.totalQuestions} (${latestAttempt.unitTitleEn})"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        // Quick Action Workspaces
        item {
            Text(
                text = strings.quickActions,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_games_tile"),
                        title = if (isArabic) "مدينة الألعاب (18)" else "Game City (18 Games)",
                        subtitle = if (isArabic) "الذرة، المعايرة، الترتيب، الهروب والمليونير" else "Atoms, titration, sorting & escape rooms",
                        icon = Icons.Default.SportsEsports,
                        accent = ChemGold,
                        onClick = onNavigateGames
                    )
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_ai_teacher_tile"),
                        title = if (isArabic) "المعلم الذكي" else "AI Chem Teacher",
                        subtitle = if (isArabic) "شرح، صيغ مولية، تشخيص وتلميحات" else "Step tutor, molar mass & diagnostics",
                        icon = Icons.Default.Psychology,
                        accent = MaterialTheme.colorScheme.secondary,
                        onClick = onNavigateAiTeacher
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_tools_tile"),
                        title = if (isArabic) "الأدوات والجدول الدوري" else "Periodic & Calculators",
                        subtitle = if (isArabic) "35 عنصراً، الكتلة المولية، التخفيف وpH" else "35 elements, M1V1=M2V2, pH & moles",
                        icon = Icons.Default.Calculate,
                        accent = MaterialTheme.colorScheme.primary,
                        onClick = onNavigateTools
                    )
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_student_dash_tile"),
                        title = if (isArabic) "لوحة الطالب والواجبات" else "Student Dashboard",
                        subtitle = if (isArabic) "الرتب الست، الرسوم البيانية والواجبات" else "6 ranks, mastery charts & assignments",
                        icon = Icons.Default.TrendingUp,
                        accent = ChemEmerald,
                        onClick = onNavigateStudentDash
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_virtual_lab_tile"),
                        title = strings.virtualLabCardTitle,
                        subtitle = if (isArabic) "28 تجربة + المعايرة بالسحاحة" else "28 Virtual Labs + Burette Titration",
                        icon = Icons.Default.Science,
                        accent = MaterialTheme.colorScheme.primary,
                        onClick = onNavigateLab
                    )
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_quiz_tile"),
                        title = strings.quizArenaTitle,
                        subtitle = strings.quizArenaSub,
                        icon = Icons.Default.Quiz,
                        accent = MaterialTheme.colorScheme.secondary,
                        onClick = onNavigateQuiz
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_reports_tile"),
                        title = strings.labReportsTitle,
                        subtitle = strings.labReportsSub,
                        icon = Icons.Default.Description,
                        accent = MaterialTheme.colorScheme.tertiary,
                        onClick = onNavigateReports
                    )
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_badges_tile"),
                        title = strings.badgesCertsTitle,
                        subtitle = strings.badgesCertsSub,
                        icon = Icons.Default.EmojiEvents,
                        accent = ChemGold,
                        onClick = onNavigateBadges
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_chat_tile"),
                        title = strings.chatCardTitle,
                        subtitle = strings.chatCardSub,
                        icon = Icons.Default.Forum,
                        accent = MaterialTheme.colorScheme.primary,
                        onClick = onNavigateChat
                    )
                    ActionTileCard(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                            .testTag("home_settings_tile"),
                        title = strings.settingsCardTitle,
                        subtitle = strings.settingsCardSub,
                        icon = Icons.Default.Settings,
                        accent = MaterialTheme.colorScheme.onSurfaceVariant,
                        onClick = onNavigateSettings
                    )
                }
                ActionTileCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                        .testTag("home_teacher_tile"),
                    title = strings.teacherStudioTitle,
                    subtitle = strings.teacherStudioSub,
                    icon = Icons.Default.School,
                    accent = MaterialTheme.colorScheme.secondary,
                    onClick = onNavigateTeacher
                )
            }
        }

        // Editable Grade 10 Chemistry Units
        item {
            Text(
                text = strings.unitsHeader,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold
            )
        }

        items(state.units, key = { it.id }) { unit ->
            val unitLessons = state.lessons.filter { it.unitId == unit.id }
            val done = unitLessons.count { it.isCompleted }
            UnitProgressCard(
                unit = unit,
                completed = done,
                total = unitLessons.size,
                isArabic = isArabic,
                isDarkMode = isDark,
                animationsEnabled = state.settings.animationsEnabled,
                borderColor = cardBorder,
                strings = strings,
                onClick = { onOpenUnit(unit.id) }
            )
        }

        // Optional Internet-Only Features Section
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, cardBorder, MaterialTheme.shapes.medium)
                    .testTag("online_only_card")
                    .clickable { onRefreshConnectivity() },
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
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
                                imageVector = if (state.isOnline) Icons.Default.CloudQueue else Icons.Default.CloudOff,
                                contentDescription = null,
                                tint = if (state.isOnline) ChemEmerald else ChemAmber
                            )
                            Text(
                                text = strings.onlineOnlyTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Surface(
                            color = (if (state.isOnline) ChemEmerald else ChemAmber).copy(alpha = 0.18f),
                            shape = RoundedCornerShape(50.dp)
                        ) {
                            Text(
                                text = if (state.isOnline) strings.deviceOnline else strings.deviceOffline,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (state.isOnline) ChemEmerald else ChemAmber,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = strings.onlineOnlyDesc,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val syncConfigured = state.settings.cloudSyncUrl.startsWith("https://", ignoreCase = true)
                        val geminiConfigured = remember { GeminiChemClient.isApiKeyConfigured() }
                        OnlineOnlyPill(
                            modifier = Modifier.weight(1f).clickable { onNavigateSettings() },
                            icon = Icons.Default.CloudQueue,
                            label = if (syncConfigured) (if (isArabic) "مزامنة الصف (مُعدّ)" else "Cloud Sync (Ready)") else strings.cloudSyncLabel,
                            badge = if (syncConfigured) (if (isArabic) "اضغط للمزامنة" else "Open Sync") else strings.internetFeatureBadge
                        )
                        OnlineOnlyPill(
                            modifier = Modifier.weight(1f).clickable { onNavigateAiTeacher() },
                            icon = Icons.Default.Psychology,
                            label = if (geminiConfigured) "Gemini 2.5 Cloud" else strings.liveChatLabel,
                            badge = if (geminiConfigured) (if (isArabic) "سحابي + محلي" else "Cloud + Offline") else strings.internetFeatureBadge
                        )
                    }
                }
            }
        }

        // Permanent Teacher Attribution Footer
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = "${TeacherAttribution.NAME_EN}  |  ${TeacherAttribution.NAME_AR}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }
    }
}

@Composable
private fun StatPillCard(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    accent: Color,
    icon: ImageVector
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(16.dp))
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ActionTileCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accent.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun UnitProgressCard(
    unit: UnitEntity,
    completed: Int,
    total: Int,
    isArabic: Boolean,
    isDarkMode: Boolean,
    animationsEnabled: Boolean,
    borderColor: Color,
    strings: AppStrings,
    onClick: () -> Unit
) {
    val progress = if (total == 0) 0f else completed.toFloat() / total
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, MaterialTheme.shapes.medium)
            .testTag("unit_card_${unit.id}")
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            UnitTopicIllustration(
                unit = unit,
                isArabic = isArabic,
                isDarkMode = isDarkMode,
                animationsEnabled = animationsEnabled,
                height = 76.dp
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = unit.formulaBadge,
                        style = MaterialTheme.typography.labelLarge,
                        fontFamily = JetBrainsMonoFamily,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "$completed / $total ${strings.lessonsCount}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = if (isArabic) unit.titleAr else unit.titleEn,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = if (isArabic) unit.subtitleAr else unit.subtitleEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(50.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )
        }
    }
}

@Composable
private fun OnlineOnlyPill(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    badge: String
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.small
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = ChemAmber
            )
        }
    }
}
