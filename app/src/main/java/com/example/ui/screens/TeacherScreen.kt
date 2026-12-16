package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TableView
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.TeacherClassEntity
import com.example.data.local.UnitEntity
import com.example.domain.model.TeacherAttribution
import com.example.ui.ChemUiState
import com.example.ui.components.CloudSyncPanel
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.utils.CsvExportHelper
import com.example.utils.PdfExportHelper
import java.io.File
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherScreen(
    state: ChemUiState,
    strings: AppStrings,
    onSaveUnit: (UnitEntity) -> Unit,
    onDeleteUnit: (String) -> Unit,
    onSwapUnits: (UnitEntity, UnitEntity) -> Unit,
    onSaveLesson: (LessonEntity) -> Unit,
    onDeleteLesson: (String) -> Unit,
    onSwapLessons: (LessonEntity, LessonEntity) -> Unit,
    onSavePlan: (LessonPlanEntity) -> Unit,
    onDeletePlan: (Long) -> Unit,
    onSaveQuestion: (QuizQuestionEntity) -> Unit,
    onDeleteQuestion: (String) -> Unit,
    onSaveStudent: (StudentProfileEntity) -> Unit,
    onSelectStudent: (StudentProfileEntity) -> Unit,
    onDeleteStudent: (Long) -> Unit,
    onSaveClass: (TeacherClassEntity) -> Unit,
    onDeleteClass: (Long) -> Unit,
    onSaveAssignment: (TeacherAssignmentEntity) -> Unit,
    onDeleteAssignment: (Long) -> Unit,
    onUpdateTeacherName: (String) -> Unit,
    onSaveCloudSyncConfig: (url: String, classCode: String, token: String) -> Unit,
    onPushCloudSync: () -> Unit,
    onPullCloudSync: () -> Unit,
    onOpenReportEditor: (LabReportEntity) -> Unit
) {
    val isArabic = state.settings.language.isRtl
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }

    var editingUnit by remember { mutableStateOf<UnitEntity?>(null) }
    var editingLesson by remember { mutableStateOf<LessonEntity?>(null) }
    var editingPlan by remember { mutableStateOf<LessonPlanEntity?>(null) }
    var editingQuestion by remember { mutableStateOf<QuizQuestionEntity?>(null) }
    var editingStudent by remember { mutableStateOf<StudentProfileEntity?>(null) }
    var editingClass by remember { mutableStateOf<TeacherClassEntity?>(null) }
    var editingAssignment by remember { mutableStateOf<TeacherAssignmentEntity?>(null) }

    var pendingPdfFile by remember { mutableStateOf<File?>(null) }
    val savePdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val src = pendingPdfFile
        if (uri != null && src != null) {
            val ok = PdfExportHelper.copyFileToUri(context, src, uri)
            Toast.makeText(
                context,
                if (ok) (if (isArabic) "تم حفظ ملف PDF" else "PDF saved")
                else (if (isArabic) "تعذر حفظ الملف" else "Save failed"),
                Toast.LENGTH_SHORT
            ).show()
        }
        pendingPdfFile = null
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Text(
                    text = if (isArabic) "${TeacherAttribution.NAME_AR}  •  إدارة المعلم المتكاملة"
                    else "${TeacherAttribution.NAME_EN}  •  Teacher Studio",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        PrimaryScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text(strings.teacherPrepTab) }, modifier = Modifier.testTag("teacher_tab_prep"))
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text(strings.teacherPlansTab) }, modifier = Modifier.testTag("teacher_tab_plans"))
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text(strings.teacherRosterTab) }, modifier = Modifier.testTag("teacher_tab_roster"))
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text(strings.teacherQuizBankTab) }, modifier = Modifier.testTag("teacher_tab_quizbank"))
            Tab(
                selected = selectedTab == 4,
                onClick = { selectedTab = 4 },
                text = { Text(if (isArabic) "الصفوف والواجبات والتحليلات" else "Classes & Analytics") },
                modifier = Modifier.testTag("teacher_tab_classes")
            )
        }

        when (selectedTab) {
            0 -> TeacherCourseTab(
                units = state.units,
                lessons = state.lessons,
                isArabic = isArabic,
                strings = strings,
                onNewUnit = {
                    editingUnit = UnitEntity(
                        id = "unit_custom_${UUID.randomUUID().toString().take(6)}",
                        orderIndex = (state.units.maxOfOrNull { it.orderIndex } ?: 0) + 1,
                        titleEn = "",
                        titleAr = "",
                        subtitleEn = "",
                        subtitleAr = "",
                        summaryEn = "",
                        summaryAr = "",
                        formulaBadge = "Chem",
                        isCustomByTeacher = true
                    )
                },
                onEditUnit = { editingUnit = it },
                onDeleteUnit = onDeleteUnit,
                onSwapUnits = onSwapUnits,
                onNewLesson = {
                    val firstUnit = state.units.firstOrNull()
                    editingLesson = LessonEntity(
                        id = "lesson_${UUID.randomUUID().toString().take(6)}",
                        unitId = firstUnit?.id ?: "unit_1",
                        unitOrder = firstUnit?.orderIndex ?: 1,
                        lessonOrder = state.lessons.size + 1,
                        titleEn = "",
                        titleAr = "",
                        objectivesEn = "",
                        objectivesAr = "",
                        vocabularyEn = "",
                        vocabularyAr = "",
                        summaryEn = "",
                        summaryAr = "",
                        contentEn = "",
                        contentAr = "",
                        keyEquation = "A + B → C",
                        reviewEn = "",
                        reviewAr = "",
                        activityPromptEn = "Check",
                        activityPromptAr = "تحقق",
                        activityQuestionEn = "",
                        activityQuestionAr = "",
                        activityOptionsEn = "Option A|Option B|Option C|Option D",
                        activityOptionsAr = "خيار أ|خيار ب|خيار ج|خيار د",
                        activityCorrectIndex = 0,
                        isCustomByTeacher = true
                    )
                },
                onEditLesson = { editingLesson = it },
                onDeleteLesson = onDeleteLesson,
                onSwapLessons = onSwapLessons
            )

            1 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Button(
                        onClick = {
                            editingPlan = LessonPlanEntity(
                                unitId = state.units.firstOrNull()?.id ?: "unit_1",
                                topicTitle = "",
                                learningObjectives = "",
                                keyVocabulary = "",
                                lessonSteps = "",
                                teachingResources = "",
                                studentActivities = "",
                                differentiation = "",
                                formativeAssessment = "",
                                safetyNotes = "",
                                uaeConnection = ""
                            )
                        },
                        modifier = Modifier.fillMaxWidth().testTag("teacher_add_plan_btn")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.size(8.dp))
                        Text(strings.addNewPlan)
                    }
                }
                items(state.lessonPlans, key = { it.id }) { plan ->
                    val unitObj = state.units.find { it.id == plan.unitId }
                    val unitLabel = if (isArabic) unitObj?.titleAr ?: plan.unitId else unitObj?.titleEn ?: plan.unitId
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(plan.topicTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(unitLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                Row {
                                    IconButton(onClick = { editingPlan = plan }) { Icon(Icons.Default.Edit, contentDescription = strings.editLesson) }
                                    IconButton(onClick = { onDeletePlan(plan.id) }) { Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error) }
                                }
                            }
                            Text(plan.learningObjectives, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("UAE: ${plan.uaeConnection}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        val pdf = PdfExportHelper.generateLessonPlanPdf(context, plan, unitLabel, state.settings.teacherName, isArabic)
                                        pendingPdfFile = pdf
                                        savePdfLauncher.launch("LessonPlan_${plan.id}.pdf")
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text(strings.exportPdf, maxLines = 1)
                                }
                                OutlinedButton(
                                    onClick = {
                                        val pdf = PdfExportHelper.generateLessonPlanPdf(context, plan, unitLabel, state.settings.teacherName, isArabic)
                                        PdfExportHelper.printPdf(context, pdf, "LessonPlan_${plan.id}")
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text(strings.printPdf, maxLines = 1)
                                }
                                Button(
                                    onClick = {
                                        val pdf = PdfExportHelper.generateLessonPlanPdf(context, plan, unitLabel, state.settings.teacherName, isArabic)
                                        PdfExportHelper.sharePdf(context, pdf)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text(strings.sharePdf, maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }

            2 -> TeacherRosterTab(
                state = state,
                isArabic = isArabic,
                strings = strings,
                onUpdateTeacherName = onUpdateTeacherName,
                onSaveCloudSyncConfig = onSaveCloudSyncConfig,
                onPushCloudSync = onPushCloudSync,
                onPullCloudSync = onPullCloudSync,
                onNewStudent = {
                    editingStudent = StudentProfileEntity(name = "", gradeSection = "Grade 10 - A")
                },
                onEditStudent = { editingStudent = it },
                onSelectStudent = onSelectStudent,
                onDeleteStudent = onDeleteStudent,
                onOpenReportEditor = onOpenReportEditor
            )

            3 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Button(
                        onClick = {
                            editingQuestion = QuizQuestionEntity(
                                id = "q_custom_${UUID.randomUUID().toString().take(6)}",
                                unitId = state.units.firstOrNull()?.id ?: "unit_1",
                                questionType = "MCQ",
                                questionEn = "",
                                questionAr = "",
                                optionsEn = "Choice 1|Choice 2|Choice 3|Choice 4",
                                optionsAr = "خيار 1|خيار 2|خيار 3|خيار 4",
                                correctAnswer = "0",
                                explanationEn = "",
                                explanationAr = "",
                                isCustomByTeacher = true
                            )
                        },
                        modifier = Modifier.fillMaxWidth().testTag("teacher_add_question_btn")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.size(8.dp))
                        Text(strings.addNewQuestion)
                    }
                }
                items(state.quizQuestions, key = { it.id }) { q ->
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${q.questionType} • ${q.unitId}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontFamily = JetBrainsMonoFamily,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isArabic) q.questionAr else q.questionEn,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Row {
                                IconButton(onClick = { editingQuestion = q }) { Icon(Icons.Default.Edit, contentDescription = strings.editLesson) }
                                IconButton(onClick = { onDeleteQuestion(q.id) }) { Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error) }
                            }
                        }
                    }
                }
            }

            4 -> TeacherClassesAndAnalyticsTab(
                state = state,
                isArabic = isArabic,
                strings = strings,
                onNewClass = {
                    editingClass = TeacherClassEntity(
                        className = "",
                        gradeSection = "Grade 10 - B",
                        joinCode = "CHEM10B",
                        teacherNotes = "",
                        announcementText = ""
                    )
                },
                onEditClass = { editingClass = it },
                onDeleteClass = onDeleteClass,
                onNewAssignment = {
                    editingAssignment = TeacherAssignmentEntity(
                        titleEn = "",
                        titleAr = "",
                        unitId = state.units.firstOrNull()?.id ?: "unit_1",
                        descriptionEn = "",
                        descriptionAr = "",
                        dueDateText = "Next Sunday",
                        targetStudentName = "ALL",
                        differentiationTrack = "STANDARD"
                    )
                },
                onEditAssignment = { editingAssignment = it },
                onDeleteAssignment = onDeleteAssignment,
                onExportClassPdf = {
                    val pdf = PdfExportHelper.generateClassReportPdf(
                        context = context,
                        teacherName = state.settings.teacherName,
                        units = state.units,
                        students = state.students,
                        attempts = state.quizAttempts,
                        assignments = state.assignments,
                        completedLessons = state.completedLessonsCount,
                        totalLessons = state.totalLessonsCount,
                        completedLabs = state.completedLabsCount,
                        isArabic = isArabic
                    )
                    pendingPdfFile = pdf
                    savePdfLauncher.launch("ChemistryUniverse_ClassReport.pdf")
                },
                onShareClassPdf = {
                    val pdf = PdfExportHelper.generateClassReportPdf(
                        context = context,
                        teacherName = state.settings.teacherName,
                        units = state.units,
                        students = state.students,
                        attempts = state.quizAttempts,
                        assignments = state.assignments,
                        completedLessons = state.completedLessonsCount,
                        totalLessons = state.totalLessonsCount,
                        completedLabs = state.completedLabsCount,
                        isArabic = isArabic
                    )
                    PdfExportHelper.sharePdf(context, pdf)
                }
            )
        }
    }

    editingUnit?.let { u ->
        UnitEditorDialog(u, isArabic, strings, { editingUnit = null }) { saved ->
            onSaveUnit(saved)
            editingUnit = null
        }
    }
    editingLesson?.let { l ->
        LessonEditorDialog(l, state.units, strings, { editingLesson = null }) { saved ->
            onSaveLesson(saved)
            editingLesson = null
        }
    }
    editingPlan?.let { p ->
        LessonPlanEditorDialog(p, state.units, isArabic, strings, { editingPlan = null }) { saved ->
            onSavePlan(saved)
            editingPlan = null
        }
    }
    editingQuestion?.let { q ->
        QuestionEditorDialog(q, state.units, isArabic, strings, { editingQuestion = null }) { saved ->
            onSaveQuestion(saved)
            editingQuestion = null
        }
    }
    editingStudent?.let { s ->
        StudentEditorDialog(s, isArabic, strings, { editingStudent = null }) { saved ->
            onSaveStudent(saved)
            editingStudent = null
        }
    }
    editingClass?.let { c ->
        ClassEditorDialog(c, isArabic, strings, { editingClass = null }) { saved ->
            onSaveClass(saved)
            editingClass = null
        }
    }
    editingAssignment?.let { a ->
        AssignmentEditorDialog(a, state.units, isArabic, strings, { editingAssignment = null }) { saved ->
            onSaveAssignment(saved)
            editingAssignment = null
        }
    }
}

@Composable
private fun TeacherCourseTab(
    units: List<UnitEntity>,
    lessons: List<LessonEntity>,
    isArabic: Boolean,
    strings: AppStrings,
    onNewUnit: () -> Unit,
    onEditUnit: (UnitEntity) -> Unit,
    onDeleteUnit: (String) -> Unit,
    onSwapUnits: (UnitEntity, UnitEntity) -> Unit,
    onNewLesson: () -> Unit,
    onEditLesson: (LessonEntity) -> Unit,
    onDeleteLesson: (String) -> Unit,
    onSwapLessons: (LessonEntity, LessonEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = onNewUnit,
                    modifier = Modifier.weight(1f).testTag("teacher_add_unit_btn")
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(strings.addNewUnit)
                }
                Button(
                    onClick = onNewLesson,
                    modifier = Modifier.weight(1f).testTag("teacher_add_lesson_btn")
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(strings.addNewLesson)
                }
            }
        }

        itemsIndexed(units, key = { _, u -> u.id }) { idx, unit ->
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Unit ${unit.orderIndex} (${unit.formulaBadge})",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFamily,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isArabic) unit.titleAr else unit.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Row {
                        IconButton(onClick = { if (idx > 0) onSwapUnits(unit, units[idx - 1]) }, enabled = idx > 0) {
                            Icon(Icons.Default.ArrowUpward, contentDescription = "Move Up", modifier = Modifier.size(18.dp))
                        }
                        IconButton(onClick = { if (idx < units.lastIndex) onSwapUnits(unit, units[idx + 1]) }, enabled = idx < units.lastIndex) {
                            Icon(Icons.Default.ArrowDownward, contentDescription = "Move Down", modifier = Modifier.size(18.dp))
                        }
                        IconButton(onClick = { onEditUnit(unit) }) {
                            Icon(Icons.Default.Edit, contentDescription = strings.editLesson, modifier = Modifier.size(18.dp))
                        }
                        if (units.size > 1) {
                            IconButton(onClick = { onDeleteUnit(unit.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }

        items(lessons, key = { it.id }) { lesson ->
            val sameUnitLessons = lessons.filter { it.unitId == lesson.unitId }
            val posInUnit = sameUnitLessons.indexOfFirst { it.id == lesson.id }
            val canMoveUp = posInUnit > 0
            val canMoveDown = posInUnit in 0 until sameUnitLessons.lastIndex
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "U${lesson.unitOrder}.${lesson.lessonOrder} • ${if (isArabic) lesson.titleAr else lesson.titleEn}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isArabic) lesson.summaryAr else lesson.summaryEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row {
                        IconButton(
                            onClick = { if (canMoveUp) onSwapLessons(lesson, sameUnitLessons[posInUnit - 1]) },
                            enabled = canMoveUp
                        ) {
                            Icon(Icons.Default.ArrowUpward, contentDescription = "Up", modifier = Modifier.size(18.dp))
                        }
                        IconButton(
                            onClick = { if (canMoveDown) onSwapLessons(lesson, sameUnitLessons[posInUnit + 1]) },
                            enabled = canMoveDown
                        ) {
                            Icon(Icons.Default.ArrowDownward, contentDescription = "Down", modifier = Modifier.size(18.dp))
                        }
                        IconButton(onClick = { onEditLesson(lesson) }, modifier = Modifier.testTag("teacher_edit_${lesson.id}")) {
                            Icon(Icons.Default.Edit, contentDescription = strings.editLesson, modifier = Modifier.size(18.dp))
                        }
                        IconButton(onClick = { onDeleteLesson(lesson.id) }, modifier = Modifier.testTag("teacher_delete_${lesson.id}")) {
                            Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TeacherRosterTab(
    state: ChemUiState,
    isArabic: Boolean,
    strings: AppStrings,
    onUpdateTeacherName: (String) -> Unit,
    onSaveCloudSyncConfig: (url: String, classCode: String, token: String) -> Unit,
    onPushCloudSync: () -> Unit,
    onPullCloudSync: () -> Unit,
    onNewStudent: () -> Unit,
    onEditStudent: (StudentProfileEntity) -> Unit,
    onSelectStudent: (StudentProfileEntity) -> Unit,
    onDeleteStudent: (Long) -> Unit,
    onOpenReportEditor: (LabReportEntity) -> Unit
) {
    var teacherInput by remember(state.settings.teacherName) { mutableStateOf(state.settings.teacherName) }
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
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
        item {
            OutlinedTextField(
                value = teacherInput,
                onValueChange = {
                    teacherInput = it
                    onUpdateTeacherName(it)
                },
                label = { Text(strings.teacherNameLabel) },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.size(8.dp))
            Button(onClick = onNewStudent, modifier = Modifier.fillMaxWidth().testTag("teacher_add_student_btn")) {
                Icon(Icons.Default.PersonAdd, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text(strings.addNewStudent)
            }
        }
        item {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isArabic) {
                        "ملفات الطلاب الافتراضية هنا بيانات تجريبية محلية للعرض؛ يمكنك تعديل أي طالب أو حذفه بالكامل أو إضافة صفك الفعلي."
                    } else {
                        "Sample demo roster profiles are local starter entries — you can edit, add, or delete all of them freely."
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
        if (state.students.isEmpty()) {
            item {
                Text(
                    text = if (isArabic) "القائمة فارغة حالياً. اضغط \"إضافة طالب\" لإدخال أول طالب حقيقي."
                    else "Roster is empty. Tap Add Student above to create a real student profile.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        items(state.students, key = { it.id }) { st ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onSelectStudent(st) },
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = if (st.isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            if (st.isSelected) Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ChemEmerald, modifier = Modifier.size(16.dp))
                            Text(st.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                        Text("${st.gradeSection} • ${st.localNotes}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Row {
                        IconButton(onClick = { onEditStudent(st) }) { Icon(Icons.Default.Edit, contentDescription = strings.editLesson) }
                        IconButton(
                            onClick = { onDeleteStudent(st.id) },
                            modifier = Modifier.testTag("teacher_delete_student_${st.id}")
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = if (isArabic) "تقارير المختبر المحفوظة (${state.labReports.size})" else "Saved Local Lab Reports (${state.labReports.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }
        items(state.labReports, key = { "rep_${it.id}" }) { report ->
            Card(
                shape = MaterialTheme.shapes.small,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(report.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("${report.studentName} • ${report.dateText}", style = MaterialTheme.typography.labelSmall)
                    }
                    Row {
                        IconButton(onClick = { onOpenReportEditor(report) }) { Icon(Icons.Default.Edit, contentDescription = strings.editReport) }
                        IconButton(onClick = {
                            val pdf = PdfExportHelper.generateLabReportPdf(context, report, isArabic)
                            PdfExportHelper.sharePdf(context, pdf)
                        }) { Icon(Icons.Default.Share, contentDescription = strings.sharePdf) }
                    }
                }
            }
        }
    }
}

@Composable
private fun TeacherClassesAndAnalyticsTab(
    state: ChemUiState,
    isArabic: Boolean,
    strings: AppStrings,
    onNewClass: () -> Unit,
    onEditClass: (TeacherClassEntity) -> Unit,
    onDeleteClass: (Long) -> Unit,
    onNewAssignment: () -> Unit,
    onEditAssignment: (TeacherAssignmentEntity) -> Unit,
    onDeleteAssignment: (Long) -> Unit,
    onExportClassPdf: () -> Unit,
    onShareClassPdf: () -> Unit
) {
    val context = LocalContext.current
    val unitAvgScores = remember(state.units, state.quizAttempts) {
        state.units.map { unit ->
            val attemptsForUnit = state.quizAttempts.filter { it.unitId == unit.id }
            val avg = if (attemptsForUnit.isEmpty()) 0f else {
                attemptsForUnit.map { if (it.totalQuestions == 0) 0f else (it.score * 100f) / it.totalQuestions }.average().toFloat()
            }
            "U${unit.orderIndex}" to avg
        }
    }
    val submittedCount = state.assignments.count { it.isSubmitted }
    val primaryColor = MaterialTheme.colorScheme.primary
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isArabic) "تحليلات أداء الوحدات والدرجات" else "Unit Quiz Analytics & Assignments Overview",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isArabic)
                            "الطلاب: ${state.students.size} • الواجبات المسلّمة: $submittedCount/${state.assignments.size} • الدروس المكتملة: ${state.completedLessonsCount}/${state.totalLessonsCount}"
                        else
                            "Students: ${state.students.size} • Submitted Assignments: $submittedCount/${state.assignments.size} • Lessons: ${state.completedLessonsCount}/${state.totalLessonsCount}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                            .padding(top = 6.dp)
                    ) {
                        val barCount = unitAvgScores.size.coerceAtLeast(1)
                        val slotW = size.width / barCount
                        val barW = slotW * 0.5f
                        unitAvgScores.forEachIndexed { idx, (_, avgPct) ->
                            val x = idx * slotW + (slotW - barW) / 2f
                            drawRect(
                                color = trackColor,
                                topLeft = Offset(x, 4f),
                                size = Size(barW, size.height - 8f)
                            )
                            val fillH = ((avgPct / 100f) * (size.height - 8f)).coerceAtLeast(6f)
                            val barColor: Color = if (avgPct >= 75f) ChemEmerald else primaryColor
                            drawRect(
                                color = barColor,
                                topLeft = Offset(x, size.height - 4f - fillH),
                                size = Size(barW, fillH)
                            )
                        }
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        unitAvgScores.forEach { (label, avg) ->
                            Text(
                                text = "$label (${avg.toInt()}%)",
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = JetBrainsMonoFamily
                            )
                        }
                    }
                    Button(
                        onClick = {
                            val csv = CsvExportHelper.buildStudentProgressCsv(
                                students = state.students,
                                attempts = state.quizAttempts,
                                assignments = state.assignments
                            )
                            val res = CsvExportHelper.exportAndShareCsv(context, "ChemistryUniverse_Grades", csv)
                            Toast.makeText(
                                context,
                                if (res.isSuccess) (if (isArabic) "تم تصدير ملف الدرجات CSV" else "Grades CSV exported")
                                else (if (isArabic) "تعذر تصدير CSV" else "CSV export failed"),
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.fillMaxWidth().testTag("teacher_export_csv_btn")
                    ) {
                        Icon(Icons.Default.TableView, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(8.dp))
                        Text(if (isArabic) "تصدير الدرجات والتحليلات (Excel CSV)" else "Export Grades & Analytics (CSV)")
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = onExportClassPdf,
                            modifier = Modifier.weight(1f).testTag("teacher_export_class_pdf_btn")
                        ) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "تقرير الصف PDF" else "Class Report PDF", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = onShareClassPdf,
                            modifier = Modifier.weight(1f).testTag("teacher_share_class_pdf_btn")
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(strings.sharePdf, maxLines = 1)
                        }
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isArabic) "الشعب الصفية (${state.teacherClasses.size})" else "Classroom Sections (${state.teacherClasses.size})",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                OutlinedButton(onClick = onNewClass, modifier = Modifier.testTag("teacher_add_class_btn")) {
                    Icon(Icons.Default.Groups, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isArabic) "إضافة صف" else "Add Class")
                }
            }
        }

        items(state.teacherClasses, key = { "cls_${it.id}" }) { cls ->
            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("${cls.className} • ${cls.gradeSection}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            text = if (isArabic) "الرمز: ${cls.joinCode} | ${cls.announcementText}" else "Code: ${cls.joinCode} | ${cls.announcementText}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row {
                        IconButton(onClick = { onEditClass(cls) }) { Icon(Icons.Default.Edit, contentDescription = strings.editLesson) }
                        if (state.teacherClasses.size > 1) {
                            IconButton(onClick = { onDeleteClass(cls.id) }) { Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error) }
                        }
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isArabic) "الواجبات والتمايز (${state.assignments.size})" else "Differentiated Assignments (${state.assignments.size})",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Button(onClick = onNewAssignment, modifier = Modifier.testTag("teacher_add_assignment_btn")) {
                    Icon(Icons.Default.Assignment, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isArabic) "واجب جديد" else "New Task")
                }
            }
        }

        items(state.assignments, key = { "asg_${it.id}" }) { task ->
            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = if (isArabic) task.titleAr else task.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${task.differentiationTrack} • ${task.dueDateText} • ${if (task.isSubmitted) (if (isArabic) "مُسلّم" else "Submitted") else (if (isArabic) "معلّق" else "Pending")}" +
                                if (task.teacherGrade.isNotBlank()) " • ${task.teacherGrade}" else "",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (task.isSubmitted) ChemEmerald else MaterialTheme.colorScheme.primary
                        )
                        if (task.studentSubmissionText.isNotBlank()) {
                            Text(
                                text = (if (isArabic) "إجابة: " else "Ans: ") + task.studentSubmissionText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Row {
                        IconButton(onClick = { onEditAssignment(task) }) { Icon(Icons.Default.Edit, contentDescription = strings.editLesson) }
                        IconButton(onClick = { onDeleteAssignment(task.id) }) { Icon(Icons.Default.Delete, contentDescription = strings.deleteLesson, tint = MaterialTheme.colorScheme.error) }
                    }
                }
            }
        }
    }
}

