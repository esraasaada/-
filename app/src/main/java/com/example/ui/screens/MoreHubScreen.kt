package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.model.TeacherAttribution
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemGold

@Composable
fun MoreHubScreen(
    isArabic: Boolean,
    strings: AppStrings,
    onNavigateGames: () -> Unit,
    onNavigateAiTeacher: () -> Unit,
    onNavigateTools: () -> Unit,
    onNavigateStudentDash: () -> Unit,
    onNavigateReports: () -> Unit,
    onNavigateBadges: () -> Unit,
    onNavigateTeacher: () -> Unit,
    onNavigateChat: () -> Unit,
    onNavigateSettings: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            HubRowCard(
                if (isArabic) "مدينة ألعاب الكيمياء (18 لعبة)" else "Chemistry Game City (18 Games)",
                if (isArabic) "تحديات الذرات، المعايرة، الترتيب الدوري، غرفة الهروب والمليونير" else "Interactive atoms, titration, periodic sorting, pH & escape room challenges",
                Icons.Default.SportsEsports,
                onNavigateGames,
                "more_games_btn"
            )
        }
        item {
            HubRowCard(
                if (isArabic) "المعلم الذكي للكيمياء" else "AI Chemistry Teacher",
                if (isArabic) "شرح الدروس، حساب الكتلة المولية، تشخيص الأخطاء والتلميحات" else "Offline tutor, molar mass steps, quiz diagnostics & voice",
                Icons.Default.Psychology,
                onNavigateAiTeacher,
                "more_ai_teacher_btn"
            )
        }
        item {
            HubRowCard(
                if (isArabic) "الأدوات العلمية والجدول الدوري" else "Chem Tools & Periodic Table",
                if (isArabic) "35 عنصراً، حاسبة الكتلة المولية، التخفيف وpH والمول" else "35 interactive elements, molar mass, M1V1=M2V2, pH & mole converter",
                Icons.Default.Calculate,
                onNavigateTools,
                "more_tools_btn"
            )
        }
        item {
            HubRowCard(
                if (isArabic) "لوحة تحكم وإنجازات الطالب" else "Student Dashboard & Assignments",
                if (isArabic) "الرتب الست، الرسوم البيانية للوحدات، الواجبات والملاحظات" else "6 ranks, unit mastery chart, homework submission & bookmarks",
                Icons.Default.TrendingUp,
                onNavigateStudentDash,
                "more_student_dash_btn"
            )
        }
        item {
            HubRowCard(strings.labReportsTitle, strings.labReportsSub, Icons.Default.Description, onNavigateReports, "more_reports_btn")
        }
        item {
            HubRowCard(strings.badgesCertsTitle, strings.badgesCertsSub, Icons.Default.EmojiEvents, onNavigateBadges, "more_badges_btn")
        }
        item {
            HubRowCard(strings.teacherStudioTitle, strings.teacherStudioSub, Icons.Default.School, onNavigateTeacher, "more_teacher_btn")
        }
        item {
            HubRowCard(strings.chatCardTitle, strings.chatCardSub, Icons.Default.Forum, onNavigateChat, "more_chat_btn")
        }
        item {
            HubRowCard(strings.settingsCardTitle, strings.settingsCardSub, Icons.Default.Settings, onNavigateSettings, "more_settings_btn")
        }
        item {
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.CloudOff, contentDescription = null, tint = ChemAmber)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(strings.onlineOnlyTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(strings.onlineOnlyDesc, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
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
private fun HubRowCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    testTag: String
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag(testTag).clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(icon, contentDescription = null, tint = ChemGold, modifier = Modifier.size(28.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
        }
    }
}
