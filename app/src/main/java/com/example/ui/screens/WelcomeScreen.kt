package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.TeacherAttribution
import com.example.ui.ChemUiState
import com.example.ui.components.AnimatedAtomBadge
import com.example.ui.components.AnimatedMoleculeBackdrop
import com.example.ui.i18n.AppStrings

@Composable
fun WelcomeScreen(
    state: ChemUiState,
    strings: AppStrings,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onEnterStudent: () -> Unit,
    onEnterTeacher: () -> Unit,
    onPlayArabicWelcome: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isDark = state.settings.isDarkMode
    val isArabic = state.settings.language.isRtl

    val bgBrush = if (isDark) {
        Brush.verticalGradient(listOf(Color(0xFF070E1F), Color(0xFF0E1B3A)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFF3FBFD), Color(0xFFFFFFFF), Color(0xFFF4F1FE)))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgBrush)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        if (state.settings.animationsEnabled) {
            AnimatedMoleculeBackdrop(alphaScale = if (isDark) 0.30f else 0.16f)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar controls (Offline badge, Theme & Language switch)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            Icons.Default.OfflinePin,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = strings.offlineReady,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Row {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("welcome_theme_btn")
                    ) {
                        Icon(
                            imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = if (isDark) strings.dayMode else strings.nightMode
                        )
                    }
                    IconButton(
                        onClick = onToggleLanguage,
                        modifier = Modifier.testTag("welcome_lang_btn")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Translate, contentDescription = strings.switchLangLabel, modifier = Modifier.size(18.dp))
                            Text(
                                text = strings.switchLangLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = 2.dp)
                            )
                        }
                    }
                }
            }

            // Center Chemistry Hero Visual & Identity
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.padding(vertical = 14.dp)
            ) {
                if (state.settings.animationsEnabled) {
                    AnimatedAtomBadge(modifier = Modifier.size(72.dp))
                }

                Text(
                    text = "Chemistry Universe | عالم الكيمياء",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = strings.welcomeTagline,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Text(
                        text = if (isArabic) "${TeacherAttribution.NAME_AR} • ${TeacherAttribution.NAME_EN}"
                        else "${TeacherAttribution.NAME_EN} • ${TeacherAttribution.NAME_AR}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                if (isArabic) {
                    OutlinedButton(
                        onClick = onPlayArabicWelcome,
                        modifier = Modifier.testTag("welcome_intro_audio_btn")
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "استمع للمقدمة",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.size(8.dp))
                        Text("استمع للمقدمة", fontWeight = FontWeight.SemiBold)
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(204.dp)
                        .border(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                            MaterialTheme.shapes.large
                        ),
                    shape = MaterialTheme.shapes.large,
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_ebook_cover_3d),
                            contentDescription = if (isArabic) {
                                "مشهد ثلاثي الأبعاد لمعلم الكيمياء وطالب وطالبة محتشمة بالحجاب يستكشفان كتاب الكيمياء التفاعلي والذرات والجزيئات"
                            } else {
                                "3D cartoon chemistry teacher, male student, and modest hijab female student exploring an interactive digital chemistry textbook with glowing atoms and molecules"
                            },
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, Color(0xFF0A243E).copy(alpha = 0.78f))
                                    )
                                ),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            Text(
                                text = if (isArabic) {
                                    "الصف العاشر • الدروس • المختبر الآمن • الاختبارات • تقارير PDF"
                                } else {
                                    "Grade 10 • Interactive Lessons • Safe Virtual Lab • Quizzes • PDF Reports"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            // Role Selection Entry Buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onEnterStudent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("welcome_enter_student_btn"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Person, contentDescription = null)
                    Spacer(Modifier.size(10.dp))
                    Text(
                        text = strings.enterStudentMode,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedButton(
                    onClick = onEnterTeacher,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.secondary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("welcome_enter_teacher_btn"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.School, contentDescription = null)
                    Spacer(Modifier.size(10.dp))
                    Text(
                        text = strings.enterTeacherMode,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
