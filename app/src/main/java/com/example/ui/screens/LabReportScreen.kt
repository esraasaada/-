package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.LabReportEntity
import com.example.ui.ChemUiState
import com.example.ui.i18n.AppStrings
import com.example.utils.PdfExportHelper
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LabReportScreen(
    state: ChemUiState,
    strings: AppStrings,
    onSelectDraft: (LabReportEntity?) -> Unit,
    onSaveReport: (LabReportEntity) -> Unit,
    onDeleteReport: (Long) -> Unit
) {
    val isArabic = state.settings.language.isRtl
    val context = LocalContext.current
    var pendingPdfFile by remember { mutableStateOf<File?>(null) }

    val savePdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val src = pendingPdfFile
        if (uri != null && src != null) {
            val ok = PdfExportHelper.copyFileToUri(context, src, uri)
            Toast.makeText(
                context,
                if (ok) (if (isArabic) "تم حفظ PDF" else "PDF saved")
                else (if (isArabic) "تعذر الحفظ" else "Could not save PDF"),
                Toast.LENGTH_SHORT
            ).show()
        }
        pendingPdfFile = null
    }

    val draft = state.activeReportDraft
    if (draft != null) {
        BackHandler { onSelectDraft(null) }
        LabReportEditorView(
            initial = draft,
            isArabic = isArabic,
            strings = strings,
            onBack = { onSelectDraft(null) },
            onSave = { saved ->
                onSaveReport(saved)
                Toast.makeText(context, if (isArabic) "تم الحفظ محلياً" else "Saved locally", Toast.LENGTH_SHORT).show()
            },
            onExportPdf = { current ->
                val file = PdfExportHelper.generateLabReportPdf(context, current, isArabic)
                pendingPdfFile = file
                savePdfLauncher.launch("ChemLabReport_${System.currentTimeMillis()}.pdf")
            },
            onPrintPdf = { current ->
                val file = PdfExportHelper.generateLabReportPdf(context, current, isArabic)
                PdfExportHelper.printPdf(context, file, "LabReport_${current.id}")
            },
            onSharePdf = { current ->
                val file = PdfExportHelper.generateLabReportPdf(context, current, isArabic)
                PdfExportHelper.sharePdf(context, file)
            }
        )
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(strings.reportsTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Button(
                    onClick = {
                        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                        onSelectDraft(
                            LabReportEntity(
                                title = "",
                                studentName = state.settings.studentName,
                                gradeSection = "Grade 10",
                                dateText = today,
                                unitName = "Unit 4",
                                experimentName = "Vinegar + Baking Soda",
                                purpose = "",
                                materials = "",
                                safety = "Goggles required; virtual simulation only.",
                                procedure = "",
                                hypothesis = "",
                                observations = "",
                                results = "",
                                conclusion = "",
                                analysisQuestions = ""
                            )
                        )
                    },
                    modifier = Modifier.testTag("new_lab_report_btn")
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.size(6.dp))
                    Text(strings.newReport)
                }
            }
        }

        items(state.labReports, key = { it.id }) { report ->
            Card(
                modifier = Modifier.fillMaxWidth().testTag("report_card_${report.id}").clickable { onSelectDraft(report) },
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(report.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("${report.studentName} • ${report.dateText} • ${report.unitName}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        IconButton(onClick = { onDeleteReport(report.id) }, modifier = Modifier.testTag("delete_report_${report.id}")) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                    Text(report.conclusion, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = {
                                val file = PdfExportHelper.generateLabReportPdf(context, report, isArabic)
                                pendingPdfFile = file
                                savePdfLauncher.launch("ChemLabReport_${report.id}.pdf")
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(strings.exportPdf, maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = {
                                val file = PdfExportHelper.generateLabReportPdf(context, report, isArabic)
                                PdfExportHelper.printPdf(context, file, "LabReport_${report.id}")
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(strings.printPdf, maxLines = 1)
                        }
                        Button(
                            onClick = {
                                val file = PdfExportHelper.generateLabReportPdf(context, report, isArabic)
                                PdfExportHelper.sharePdf(context, file)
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
}

@Composable
private fun LabReportEditorView(
    initial: LabReportEntity,
    isArabic: Boolean,
    strings: AppStrings,
    onBack: () -> Unit,
    onSave: (LabReportEntity) -> Unit,
    onExportPdf: (LabReportEntity) -> Unit,
    onPrintPdf: (LabReportEntity) -> Unit,
    onSharePdf: (LabReportEntity) -> Unit
) {
    var title by remember(initial) { mutableStateOf(initial.title) }
    var studentName by remember(initial) { mutableStateOf(initial.studentName) }
    var gradeSection by remember(initial) { mutableStateOf(initial.gradeSection) }
    var dateText by remember(initial) { mutableStateOf(initial.dateText) }
    var unitName by remember(initial) { mutableStateOf(initial.unitName) }
    var experimentName by remember(initial) { mutableStateOf(initial.experimentName) }
    var purpose by remember(initial) { mutableStateOf(initial.purpose) }
    var materials by remember(initial) { mutableStateOf(initial.materials) }
    var safety by remember(initial) { mutableStateOf(initial.safety) }
    var procedure by remember(initial) { mutableStateOf(initial.procedure) }
    var hypothesis by remember(initial) { mutableStateOf(initial.hypothesis) }
    var observations by remember(initial) { mutableStateOf(initial.observations) }
    var results by remember(initial) { mutableStateOf(initial.results) }
    var conclusion by remember(initial) { mutableStateOf(initial.conclusion) }
    var analysisQuestions by remember(initial) { mutableStateOf(initial.analysisQuestions) }

    fun currentEntity() = initial.copy(
        title = title.ifBlank { if (isArabic) "تقرير مختبر كيمياء" else "Chemistry Lab Report" },
        studentName = studentName.ifBlank { "Student" },
        gradeSection = gradeSection.ifBlank { "Grade 10" },
        dateText = dateText,
        unitName = unitName,
        experimentName = experimentName.ifBlank { "Experiment" },
        purpose = purpose,
        materials = materials,
        safety = safety,
        procedure = procedure,
        hypothesis = hypothesis,
        observations = observations,
        results = results,
        conclusion = conclusion,
        analysisQuestions = analysisQuestions
    )

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
            Text(strings.editReport, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text(if (isArabic) "عنوان التقرير" else "Report Title") }, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = studentName, onValueChange = { studentName = it }, label = { Text(strings.studentNameLabel) }, modifier = Modifier.weight(1f))
            OutlinedTextField(value = gradeSection, onValueChange = { gradeSection = it }, label = { Text(if (isArabic) "الصف" else "Class") }, modifier = Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = dateText, onValueChange = { dateText = it }, label = { Text(if (isArabic) "التاريخ" else "Date") }, modifier = Modifier.weight(1f))
            OutlinedTextField(value = unitName, onValueChange = { unitName = it }, label = { Text(if (isArabic) "الوحدة" else "Unit") }, modifier = Modifier.weight(1f))
        }
        OutlinedTextField(value = experimentName, onValueChange = { experimentName = it }, label = { Text(if (isArabic) "عنوان التجربة" else "Experiment Title") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = purpose, onValueChange = { purpose = it }, label = { Text(strings.tabPurpose) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = materials, onValueChange = { materials = it }, label = { Text(strings.tabMaterials) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = safety, onValueChange = { safety = it }, label = { Text(strings.tabSafety) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = hypothesis, onValueChange = { hypothesis = it }, label = { Text(strings.tabPrediction) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = procedure, onValueChange = { procedure = it }, label = { Text(if (isArabic) "الخطوات" else "Steps / Procedure") }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = observations, onValueChange = { observations = it }, label = { Text(strings.tabObservations) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = results, onValueChange = { results = it }, label = { Text(strings.tabResults) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = conclusion, onValueChange = { conclusion = it }, label = { Text(strings.tabConclusion) }, minLines = 2, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = analysisQuestions, onValueChange = { analysisQuestions = it }, label = { Text(if (isArabic) "أسئلة التحليل" else "Analysis Questions") }, minLines = 2, modifier = Modifier.fillMaxWidth())

        Button(onClick = { onSave(currentEntity()) }, modifier = Modifier.fillMaxWidth().testTag("save_lab_report_btn")) {
            Icon(Icons.Default.Save, contentDescription = null)
            Spacer(Modifier.size(8.dp))
            Text(strings.saveReportLocal)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onExportPdf(currentEntity()) }, modifier = Modifier.weight(1f).testTag("export_lab_report_pdf_btn")) {
                Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(4.dp))
                Text(strings.exportPdf, maxLines = 1)
            }
            OutlinedButton(onClick = { onPrintPdf(currentEntity()) }, modifier = Modifier.weight(1f).testTag("print_lab_report_pdf_btn")) {
                Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(4.dp))
                Text(strings.printPdf, maxLines = 1)
            }
            OutlinedButton(onClick = { onSharePdf(currentEntity()) }, modifier = Modifier.weight(1f).testTag("share_lab_report_pdf_btn")) {
                Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(4.dp))
                Text(strings.sharePdf, maxLines = 1)
            }
        }
    }
}
