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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.ui.ChemUiState
import com.example.ui.components.AnimatedAtomBadge
import com.example.ui.components.UnitTopicIllustration
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.roundToInt

@Composable
fun HomeDashboardScreen(
    state: ChemUiState,
    strings: AppStrings,
    onOpenUnit: (String) -> Unit,
    onNavigateLab: () -> Unit,
    onNavigateQuiz: () -> Unit,
    onNavigateReports: () -> Unit,
    onNavigateBadges: () -> Unit,
    onNavigateTeacher: () -> Unit,
    onNavigateChat: () -> Unit,
    onNavigateSettings: () -> Unit,
    onRefreshConnectivity: () -> Unit
) {
    val isArabic = state.settings.language.isRtl
    val isDark = state.settings.isDarkMode
    val latestAttempt = state.quizAttempts.firstOrNull()
    val latestReport = state.labReports.firstOrNull()
    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)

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
                                    "${strings.studentMode}: ${state.settings.studentName} • Lv.${state.explorerLevel} (${state.xpPoints} XP)"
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

        // Progress Metrics Row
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
                    value = "${state.completedLabsCount}/2",
                    accent = if (state.completedLabsCount > 0) ChemEmerald else ChemAmber,
                    icon = Icons.Default.Science
                )
                StatPillCard(
                    modifier = Modifier.weight(1f).border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                    label = strings.xpPointsLabel,
                    value = "${state.xpPoints}",
                    accent = ChemGold,
                    icon = Icons.Default.Bolt
                )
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
                            .testTag("home_virtual_lab_tile"),
                        title = strings.virtualLabCardTitle,
                        subtitle = strings.virtualLabCardSub,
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
                        OnlineOnlyPill(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.CloudQueue,
                            label = strings.cloudSyncLabel,
                            badge = strings.internetFeatureBadge
                        )
                        OnlineOnlyPill(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.Forum,
                            label = strings.liveChatLabel,
                            badge = strings.internetFeatureBadge
                        )
                    }
                }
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
