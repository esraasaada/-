package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.TeacherClassEntity
import com.example.data.local.UnitEntity
import com.example.ui.i18n.AppStrings

@Composable
fun UnitEditorDialog(
    initial: UnitEntity,
    isArabic: Boolean,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (UnitEntity) -> Unit
) {
    var titleEn by remember { mutableStateOf(initial.titleEn) }
    var titleAr by remember { mutableStateOf(initial.titleAr) }
    var subtitleEn by remember { mutableStateOf(initial.subtitleEn) }
    var subtitleAr by remember { mutableStateOf(initial.subtitleAr) }
    var summaryEn by remember { mutableStateOf(initial.summaryEn) }
    var summaryAr by remember { mutableStateOf(initial.summaryAr) }
    var formulaBadge by remember { mutableStateOf(initial.formulaBadge) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "تحرير الوحدة" else "Edit Chemistry Unit") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Unit Title (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleAr, onValueChange = { titleAr = it }, label = { Text("عنوان الوحدة (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subtitleEn, onValueChange = { subtitleEn = it }, label = { Text("Subtitle (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subtitleAr, onValueChange = { subtitleAr = it }, label = { Text("الوصف المختصر (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = formulaBadge, onValueChange = { formulaBadge = it }, label = { Text("Formula Badge") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summaryEn, onValueChange = { summaryEn = it }, label = { Text("Unit Final Summary (EN)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summaryAr, onValueChange = { summaryAr = it }, label = { Text("ملخص الوحدة النهائي (AR)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val en = titleEn.ifBlank { titleAr.ifBlank { "New Chemistry Unit" } }
                    val ar = titleAr.ifBlank { en }
                    onSave(
                        initial.copy(
                            titleEn = en,
                            titleAr = ar,
                            subtitleEn = subtitleEn.ifBlank { en },
                            subtitleAr = subtitleAr.ifBlank { ar },
                            summaryEn = summaryEn.ifBlank { en },
                            summaryAr = summaryAr.ifBlank { ar },
                            formulaBadge = formulaBadge.ifBlank { "Chem" },
                            isCustomByTeacher = true
                        )
                    )
                },
                modifier = Modifier.testTag("save_unit_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonEditorDialog(
    initial: LessonEntity,
    units: List<UnitEntity>,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (LessonEntity) -> Unit
) {
    var unitId by remember { mutableStateOf(initial.unitId) }
    var unitOrder by remember { mutableIntStateOf(initial.unitOrder) }
    var titleEn by remember { mutableStateOf(initial.titleEn) }
    var titleAr by remember { mutableStateOf(initial.titleAr) }
    var objectivesEn by remember { mutableStateOf(initial.objectivesEn) }
    var objectivesAr by remember { mutableStateOf(initial.objectivesAr) }
    var vocabEn by remember { mutableStateOf(initial.vocabularyEn) }
    var vocabAr by remember { mutableStateOf(initial.vocabularyAr) }
    var summaryEn by remember { mutableStateOf(initial.summaryEn) }
    var summaryAr by remember { mutableStateOf(initial.summaryAr) }
    var contentEn by remember { mutableStateOf(initial.contentEn) }
    var contentAr by remember { mutableStateOf(initial.contentAr) }
    var reviewEn by remember { mutableStateOf(initial.reviewEn) }
    var reviewAr by remember { mutableStateOf(initial.reviewAr) }
    var keyEquation by remember { mutableStateOf(initial.keyEquation) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial.titleEn.isBlank()) strings.addNewLesson else strings.editLesson) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    units.forEach { u ->
                        FilterChip(
                            selected = unitId == u.id,
                            onClick = {
                                unitId = u.id
                                unitOrder = u.orderIndex
                            },
                            label = { Text("U${u.orderIndex}") }
                        )
                    }
                }
                OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Title (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleAr, onValueChange = { titleAr = it }, label = { Text("العنوان (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = objectivesEn, onValueChange = { objectivesEn = it }, label = { Text("Objectives (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = objectivesAr, onValueChange = { objectivesAr = it }, label = { Text("الأهداف (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = vocabEn, onValueChange = { vocabEn = it }, label = { Text("Vocabulary (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = vocabAr, onValueChange = { vocabAr = it }, label = { Text("المفردات (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = keyEquation, onValueChange = { keyEquation = it }, label = { Text("Key Equation") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summaryEn, onValueChange = { summaryEn = it }, label = { Text("Summary (EN)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summaryAr, onValueChange = { summaryAr = it }, label = { Text("الملخص (AR)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = contentEn, onValueChange = { contentEn = it }, label = { Text("Explanation (EN)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = contentAr, onValueChange = { contentAr = it }, label = { Text("الشرح (AR)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = reviewEn, onValueChange = { reviewEn = it }, label = { Text("Short Review (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = reviewAr, onValueChange = { reviewAr = it }, label = { Text("مراجعة قصيرة (AR)") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val safeEn = titleEn.ifBlank { titleAr.ifBlank { "Custom Lesson" } }
                    val safeAr = titleAr.ifBlank { safeEn }
                    onSave(
                        initial.copy(
                            unitId = unitId,
                            unitOrder = unitOrder,
                            titleEn = safeEn,
                            titleAr = safeAr,
                            objectivesEn = objectivesEn,
                            objectivesAr = objectivesAr,
                            vocabularyEn = vocabEn,
                            vocabularyAr = vocabAr,
                            summaryEn = summaryEn.ifBlank { safeEn },
                            summaryAr = summaryAr.ifBlank { safeAr },
                            contentEn = contentEn.ifBlank { summaryEn.ifBlank { safeEn } },
                            contentAr = contentAr.ifBlank { summaryAr.ifBlank { safeAr } },
                            reviewEn = reviewEn,
                            reviewAr = reviewAr,
                            keyEquation = keyEquation.ifBlank { "H₂O" },
                            isCustomByTeacher = true
                        )
                    )
                },
                modifier = Modifier.testTag("save_lesson_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonPlanEditorDialog(
    initial: LessonPlanEntity,
    units: List<UnitEntity>,
    isArabic: Boolean,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (LessonPlanEntity) -> Unit
) {
    var unitId by remember { mutableStateOf(initial.unitId) }
    var topicTitle by remember { mutableStateOf(initial.topicTitle) }
    var objectives by remember { mutableStateOf(initial.learningObjectives) }
    var vocabulary by remember { mutableStateOf(initial.keyVocabulary) }
    var steps by remember { mutableStateOf(initial.lessonSteps) }
    var resources by remember { mutableStateOf(initial.teachingResources) }
    var activities by remember { mutableStateOf(initial.studentActivities) }
    var differentiation by remember { mutableStateOf(initial.differentiation) }
    var assessment by remember { mutableStateOf(initial.formativeAssessment) }
    var safetyNotes by remember { mutableStateOf(initial.safetyNotes) }
    var uaeConnection by remember { mutableStateOf(initial.uaeConnection) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "قالب خطة الدرس (مع الربط الإماراتي)" else "Teacher Lesson Plan Template") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    units.forEach { u ->
                        FilterChip(
                            selected = unitId == u.id,
                            onClick = { unitId = u.id },
                            label = { Text("U${u.orderIndex}") }
                        )
                    }
                }
                OutlinedTextField(value = topicTitle, onValueChange = { topicTitle = it }, label = { Text(if (isArabic) "موضوع الدرس" else "Topic Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = objectives, onValueChange = { objectives = it }, label = { Text(if (isArabic) "أهداف التعلم" else "Learning Objectives") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = vocabulary, onValueChange = { vocabulary = it }, label = { Text(if (isArabic) "المفردات الأساسية" else "Key Vocabulary") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = steps, onValueChange = { steps = it }, label = { Text(if (isArabic) "خطوات الدرس" else "Lesson Steps") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = resources, onValueChange = { resources = it }, label = { Text(if (isArabic) "مصادر التدريس" else "Teaching Resources") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = activities, onValueChange = { activities = it }, label = { Text(if (isArabic) "أنشطة الطالب" else "Student Activities") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = differentiation, onValueChange = { differentiation = it }, label = { Text(if (isArabic) "التمايز" else "Differentiation") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = assessment, onValueChange = { assessment = it }, label = { Text(if (isArabic) "التقويم التكويني" else "Formative Assessment") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = safetyNotes, onValueChange = { safetyNotes = it }, label = { Text(if (isArabic) "ملاحظات السلامة" else "Safety Notes") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = uaeConnection, onValueChange = { uaeConnection = it }, label = { Text(if (isArabic) "الربط بواقع دولة الإمارات" else "UAE Real-Life Connection") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        initial.copy(
                            unitId = unitId,
                            topicTitle = topicTitle.ifBlank { "Grade 10 Chemistry Lesson Plan" },
                            learningObjectives = objectives,
                            keyVocabulary = vocabulary,
                            lessonSteps = steps,
                            teachingResources = resources,
                            studentActivities = activities,
                            differentiation = differentiation,
                            formativeAssessment = assessment,
                            safetyNotes = safetyNotes,
                            uaeConnection = uaeConnection
                        )
                    )
                },
                modifier = Modifier.testTag("save_plan_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionEditorDialog(
    initial: QuizQuestionEntity,
    units: List<UnitEntity>,
    isArabic: Boolean,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (QuizQuestionEntity) -> Unit
) {
    var unitId by remember { mutableStateOf(initial.unitId) }
    var qType by remember { mutableStateOf(initial.questionType) }
    var qEn by remember { mutableStateOf(initial.questionEn) }
    var qAr by remember { mutableStateOf(initial.questionAr) }
    var optEn by remember { mutableStateOf(initial.optionsEn) }
    var optAr by remember { mutableStateOf(initial.optionsAr) }
    var correct by remember { mutableStateOf(initial.correctAnswer) }
    var expEn by remember { mutableStateOf(initial.explanationEn) }
    var expAr by remember { mutableStateOf(initial.explanationAr) }

    val questionTypes = listOf(
        "MCQ",
        "TRUE_FALSE",
        "MATCHING",
        "SHORT_ANSWER",
        "FILL_BLANK",
        "ORDERING",
        "EQUATION_BALANCE",
        "STOICHIOMETRY"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "تحرير سؤال الاختبار" else "Edit Quiz Question") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    questionTypes.forEach { t ->
                        FilterChip(selected = qType == t, onClick = { qType = t }, label = { Text(t) })
                    }
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    units.forEach { u ->
                        FilterChip(selected = unitId == u.id, onClick = { unitId = u.id }, label = { Text("U${u.orderIndex}") })
                    }
                }
                OutlinedTextField(value = qEn, onValueChange = { qEn = it }, label = { Text("Question (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = qAr, onValueChange = { qAr = it }, label = { Text("السؤال (AR)") }, modifier = Modifier.fillMaxWidth())
                if (qType != "SHORT_ANSWER") {
                    OutlinedTextField(value = optEn, onValueChange = { optEn = it }, label = { Text("Options EN (use | separator)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optAr, onValueChange = { optAr = it }, label = { Text("الخيارات AR (افصل بـ |)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = correct, onValueChange = { correct = it }, label = { Text("Correct Index (0, 1, 2, 3)") }, modifier = Modifier.fillMaxWidth())
                } else {
                    OutlinedTextField(value = correct, onValueChange = { correct = it }, label = { Text("Accepted Keywords (use | separator)") }, modifier = Modifier.fillMaxWidth())
                }
                OutlinedTextField(value = expEn, onValueChange = { expEn = it }, label = { Text("Explanation (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = expAr, onValueChange = { expAr = it }, label = { Text("التفسير (AR)") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val safeEn = qEn.ifBlank { qAr.ifBlank { "Chemistry Check" } }
                    val safeAr = qAr.ifBlank { safeEn }
                    onSave(
                        initial.copy(
                            unitId = unitId,
                            questionType = qType,
                            questionEn = safeEn,
                            questionAr = safeAr,
                            optionsEn = optEn,
                            optionsAr = optAr,
                            correctAnswer = correct.ifBlank { "0" },
                            explanationEn = expEn.ifBlank { safeEn },
                            explanationAr = expAr.ifBlank { safeAr },
                            isCustomByTeacher = true
                        )
                    )
                },
                modifier = Modifier.testTag("save_question_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

@Composable
fun StudentEditorDialog(
    initial: StudentProfileEntity,
    isArabic: Boolean,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (StudentProfileEntity) -> Unit
) {
    var name by remember { mutableStateOf(initial.name) }
    var gradeSection by remember { mutableStateOf(initial.gradeSection) }
    var notes by remember { mutableStateOf(initial.localNotes) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "بيانات الطالب (محلي)" else "Local Student Record") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text(strings.studentNameLabel) }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = gradeSection, onValueChange = { gradeSection = it }, label = { Text(if (isArabic) "الصف والشعبة" else "Grade & Section") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text(if (isArabic) "ملاحظات المعلم" else "Teacher Notes") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        initial.copy(
                            name = name.ifBlank { "Grade 10 Student" },
                            gradeSection = gradeSection.ifBlank { "Grade 10" },
                            localNotes = notes
                        )
                    )
                },
                modifier = Modifier.testTag("save_student_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

@Composable
fun ClassEditorDialog(
    initial: TeacherClassEntity,
    isArabic: Boolean,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (TeacherClassEntity) -> Unit
) {
    var className by remember { mutableStateOf(initial.className) }
    var gradeSection by remember { mutableStateOf(initial.gradeSection) }
    var joinCode by remember { mutableStateOf(initial.joinCode) }
    var notes by remember { mutableStateOf(initial.teacherNotes) }
    var announcement by remember { mutableStateOf(initial.announcementText) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "إدارة الشعبة الصفية" else "Manage Classroom Section") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = className, onValueChange = { className = it }, label = { Text(if (isArabic) "اسم الصف" else "Class Name") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = gradeSection, onValueChange = { gradeSection = it }, label = { Text(if (isArabic) "الصف والشعبة" else "Grade & Section") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = joinCode, onValueChange = { joinCode = it }, label = { Text(if (isArabic) "رمز الانضمام المحلي" else "Local Class Code") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = announcement, onValueChange = { announcement = it }, label = { Text(if (isArabic) "إعلان الصف" else "Class Announcement") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text(if (isArabic) "ملاحظات المعلم" else "Teacher Notes") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        initial.copy(
                            className = className.ifBlank { "Grade 10 Chemistry" },
                            gradeSection = gradeSection.ifBlank { "10-A" },
                            joinCode = joinCode.ifBlank { "CHEM10" },
                            teacherNotes = notes,
                            announcementText = announcement
                        )
                    )
                },
                modifier = Modifier.testTag("save_class_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssignmentEditorDialog(
    initial: TeacherAssignmentEntity,
    units: List<UnitEntity>,
    isArabic: Boolean,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (TeacherAssignmentEntity) -> Unit
) {
    var titleEn by remember { mutableStateOf(initial.titleEn) }
    var titleAr by remember { mutableStateOf(initial.titleAr) }
    var unitId by remember { mutableStateOf(initial.unitId) }
    var descEn by remember { mutableStateOf(initial.descriptionEn) }
    var descAr by remember { mutableStateOf(initial.descriptionAr) }
    var dueDate by remember { mutableStateOf(initial.dueDateText) }
    var targetStudent by remember { mutableStateOf(initial.targetStudentName) }
    var track by remember { mutableStateOf(initial.differentiationTrack) }
    var teacherGrade by remember { mutableStateOf(initial.teacherGrade) }
    var teacherFeedback by remember { mutableStateOf(initial.teacherFeedback) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "الواجب والتقويم الفردي" else "Assignment & Grading Editor") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    units.forEach { u ->
                        FilterChip(selected = unitId == u.id, onClick = { unitId = u.id }, label = { Text("U${u.orderIndex}") })
                    }
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("STANDARD", "REMEDIAL", "ENRICHMENT").forEach { tier ->
                        FilterChip(selected = track == tier, onClick = { track = tier }, label = { Text(tier) })
                    }
                }
                OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Assignment Title (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleAr, onValueChange = { titleAr = it }, label = { Text("عنوان الواجب (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = descEn, onValueChange = { descEn = it }, label = { Text("Instructions (EN)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = descAr, onValueChange = { descAr = it }, label = { Text("التعليمات (AR)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = dueDate, onValueChange = { dueDate = it }, label = { Text(if (isArabic) "الموعد" else "Due Date") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = targetStudent, onValueChange = { targetStudent = it }, label = { Text(if (isArabic) "الطالب" else "Target") }, modifier = Modifier.weight(1f))
                }
                if (initial.isSubmitted && initial.studentSubmissionText.isNotBlank()) {
                    Text(
                        text = (if (isArabic) "إجابة الطالب: " else "Student Answer: ") + initial.studentSubmissionText,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                OutlinedTextField(value = teacherGrade, onValueChange = { teacherGrade = it }, label = { Text(if (isArabic) "الدرجة / التقدير (مثال 10/10)" else "Grade (e.g. 10/10)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = teacherFeedback, onValueChange = { teacherFeedback = it }, label = { Text(if (isArabic) "تغذية المعلم الراجعة" else "Teacher Feedback") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val safeEn = titleEn.ifBlank { titleAr.ifBlank { "Chemistry Task" } }
                    val safeAr = titleAr.ifBlank { safeEn }
                    onSave(
                        initial.copy(
                            titleEn = safeEn,
                            titleAr = safeAr,
                            unitId = unitId,
                            descriptionEn = descEn.ifBlank { safeEn },
                            descriptionAr = descAr.ifBlank { safeAr },
                            dueDateText = dueDate.ifBlank { "Next Class" },
                            targetStudentName = targetStudent.ifBlank { "ALL" },
                            differentiationTrack = track,
                            teacherGrade = teacherGrade,
                            teacherFeedback = teacherFeedback,
                            updatedAt = System.currentTimeMillis()
                        )
                    )
                },
                modifier = Modifier.testTag("save_assignment_dialog_btn")
            ) { Text(strings.saveLesson) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(strings.cancel) } }
    )
}

