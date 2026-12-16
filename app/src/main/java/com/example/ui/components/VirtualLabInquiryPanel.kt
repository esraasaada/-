package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.lab.LabChartSeries
import com.example.domain.lab.LabEvaluationQuestion
import com.example.domain.lab.LabTrialEntry
import com.example.domain.lab.VirtualExperimentSpec
import com.example.domain.lab.VirtualLabExtended8
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VirtualLabInquiryPanel(
    experiment: VirtualExperimentSpec,
    isArabic: Boolean,
    isDark: Boolean,
    predictionText: String,
    onPredictionChange: (String) -> Unit,
    conclusionText: String,
    onConclusionChange: (String) -> Unit,
    trials: List<LabTrialEntry>,
    onRecordTrial: () -> Unit,
    onClearTrials: () -> Unit,
    chartSeries: LabChartSeries,
    onAnswerFeedback: (Boolean) -> Unit,
    canRecordTrial: Boolean = true,
    safetyChecked: Boolean = true,
    onSafetyCheckedChange: ((Boolean) -> Unit)? = null,
    previousAttemptSummary: String? = null
) {
    val bundle = remember(experiment.id) { VirtualLabExtended8.inquiryBundleFor(experiment) }
    var selectedPredChip by remember(experiment.id) { mutableIntStateOf(-1) }
    var q1Selected by remember(experiment.id) { mutableIntStateOf(-1) }
    var q2Selected by remember(experiment.id) { mutableIntStateOf(-1) }
    var showHint by remember(experiment.id) { mutableStateOf(false) }
    val borderCol = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.40f else 0.50f)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Optional Safety Gate + Toggleable Hint for Stuck Students
        Card(
            modifier = Modifier.fillMaxWidth().border(1.dp, borderCol, MaterialTheme.shapes.medium),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (onSafetyCheckedChange != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (safetyChecked) ChemEmerald.copy(alpha = 0.12f) else ChemAmber.copy(alpha = 0.15f))
                            .clickable { onSafetyCheckedChange(!safetyChecked) }
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (safetyChecked) Icons.Default.CheckCircle else Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = if (safetyChecked) ChemEmerald else ChemAmber
                        )
                        Text(
                            text = if (safetyChecked) {
                                if (isArabic) "تم تأكيد قراءة احتياطات السلامة قبل التجربة ✓" else "Safety precautions confirmed before experiment ✓"
                            } else {
                                if (isArabic) "اضغط هنا لتأكيد قراءة قواعد السلامة قبل تشغيل المختبر" else "Tap here to confirm safety rules before recording data"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                if (!previousAttemptSummary.isNullOrBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = previousAttemptSummary,
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFamily,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isArabic) "تلميح علمي عند الحاجة" else "Need a Scientific Hint?",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    OutlinedButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier.testTag("lab28_hint_toggle_btn")
                    ) {
                        Text(if (showHint) (if (isArabic) "إخفاء التلميح" else "Hide Hint") else (if (isArabic) "عرض التلميح" else "Show Hint"))
                    }
                }
                if (showHint) {
                    Surface(
                        color = ChemAmber.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isArabic) experiment.inquiryHintAr else experiment.inquiryHintEn,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // 1. Hypothesis & Prediction Box
        Card(
            modifier = Modifier.fillMaxWidth().border(1.dp, borderCol, MaterialTheme.shapes.medium),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = ChemAmber)
                    Text(
                        text = if (isArabic) "1. الفرضية والتوقع قبل التجربة" else "1. Scientific Prediction & Hypothesis",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                val predOpts = if (isArabic) bundle.predictionOptionsAr else bundle.predictionOptionsEn
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    predOpts.forEachIndexed { idx, label ->
                        FilterChip(
                            selected = selectedPredChip == idx,
                            onClick = {
                                selectedPredChip = idx
                                if (predictionText.isBlank()) onPredictionChange(label)
                            },
                            label = { Text(label, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
                OutlinedTextField(
                    value = predictionText,
                    onValueChange = onPredictionChange,
                    label = { Text(if (isArabic) "توقعك العلمي وتفسيره" else "Your prediction & scientific reasoning") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth().testTag("lab28_prediction_input")
                )
            }
        }

        // 2. Trial Data Table + Synchronized Canvas Plot
        Card(
            modifier = Modifier.fillMaxWidth().border(1.dp, borderCol, MaterialTheme.shapes.medium),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.TableChart, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isArabic) "2. جدول المحاولات والقياسات (${trials.size})" else "2. Recorded Trial Data (${trials.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(
                            onClick = onRecordTrial,
                            enabled = canRecordTrial,
                            modifier = Modifier.testTag("lab28_record_trial_btn")
                        ) {
                            Text(if (isArabic) "+ تسجيل قراءة" else "+ Log Trial", style = MaterialTheme.typography.labelSmall)
                        }
                        if (trials.isNotEmpty()) {
                            IconButton(onClick = onClearTrials) {
                                Icon(Icons.Default.DeleteSweep, contentDescription = "Clear trials")
                            }
                        }
                    }
                }
                if (!canRecordTrial) {
                    Text(
                        text = if (!safetyChecked) {
                            if (isArabic) "أكّد قواعد السلامة أعلاه ثم شغّل التجربة قبل تسجيل القياس."
                            else "Confirm safety rules above and run the experiment before logging a trial."
                        } else {
                            if (isArabic) "شغّل المحاكاة أولاً (أو أضف قطرات NaOH) قبل تسجيل القياس."
                            else "Run the simulation first (or add NaOH drops) before logging a trial."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = ChemAmber
                    )
                }

                if (trials.isEmpty()) {
                    Text(
                        text = if (isArabic) "شغّل التجربة أولاً ثم اضغط (+ تسجيل قراءة) لحفظ المحاولات في الجدول ومقارنتها بيانياً."
                        else "Run the simulation first, then tap (+ Log Trial) to record data rows and plot them below.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth()) {
                                Text("#", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.5f))
                                Text(if (isArabic) "المتغير" else "Input", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.2f))
                                Text(if (isArabic) "القياس" else "Primary", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.3f))
                                Text("pH / T", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.2f))
                            }
                            HorizontalDivider()
                            trials.takeLast(6).forEach { row ->
                                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                                    Text("${row.trialNumber}", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, modifier = Modifier.weight(0.5f))
                                    Text(row.param1Text, style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1.2f))
                                    Text(row.primaryText, style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1.3f))
                                    Text("${row.phText} | ${row.tempText}", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1.2f))
                                }
                            }
                        }
                    }
                }

                // Synchronized Quantitative Plot
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Analytics, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text(
                        text = if (isArabic) chartSeries.titleAr else chartSeries.titleEn,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                QuantitativePlotCanvas(
                    series = chartSeries,
                    isDark = isDark,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isDark) Color(0xFF0A1426) else Color(0xFFF3FAFD))
                        .border(1.dp, borderCol, RoundedCornerShape(12.dp))
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = if (isArabic) "X: ${chartSeries.xLabelAr}" else "X: ${chartSeries.xLabelEn}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = if (isArabic) "Y: ${chartSeries.yLabelAr}" else "Y: ${chartSeries.yLabelEn}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 3. Student Conclusion + 2 Lab Evaluation Questions
        Card(
            modifier = Modifier.fillMaxWidth().border(1.dp, borderCol, MaterialTheme.shapes.medium),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Quiz, contentDescription = null, tint = ChemEmerald)
                    Text(
                        text = if (isArabic) "3. الاستنتاج العلمي وأسئلة التقييم" else "3. Conclusion & Lab Evaluation Questions",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                OutlinedTextField(
                    value = conclusionText,
                    onValueChange = onConclusionChange,
                    label = { Text(if (isArabic) "استنتاجك المبني على الأدلة الرقمية" else "Your scientific conclusion supported by data") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth().testTag("lab28_conclusion_input")
                )

                EvaluationQuestionCard(
                    number = 1,
                    question = bundle.question1,
                    selectedIndex = q1Selected,
                    isArabic = isArabic,
                    onSelect = { idx ->
                        q1Selected = idx
                        onAnswerFeedback(idx == bundle.question1.correctIndex)
                    }
                )
                EvaluationQuestionCard(
                    number = 2,
                    question = bundle.question2,
                    selectedIndex = q2Selected,
                    isArabic = isArabic,
                    onSelect = { idx ->
                        q2Selected = idx
                        onAnswerFeedback(idx == bundle.question2.correctIndex)
                    }
                )
            }
        }
    }
}

@Composable
private fun EvaluationQuestionCard(
    number: Int,
    question: LabEvaluationQuestion,
    selectedIndex: Int,
    isArabic: Boolean,
    onSelect: (Int) -> Unit
) {
    val options = if (isArabic) question.optionsAr else question.optionsEn
    val answered = selectedIndex >= 0
    val correct = selectedIndex == question.correctIndex
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "Q$number. ${if (isArabic) question.promptAr else question.promptEn}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
            options.forEachIndexed { idx, opt ->
                val isChosen = selectedIndex == idx
                val bg = when {
                    !answered -> MaterialTheme.colorScheme.surface
                    idx == question.correctIndex -> ChemEmerald.copy(alpha = 0.16f)
                    isChosen -> ChemAcidRed.copy(alpha = 0.16f)
                    else -> MaterialTheme.colorScheme.surface
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(bg)
                        .clickable { onSelect(idx) }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                    if (answered && idx == question.correctIndex) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ChemEmerald, modifier = Modifier.size(16.dp))
                    } else if (answered && isChosen) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = ChemAcidRed, modifier = Modifier.size(16.dp))
                    }
                }
            }
            if (answered) {
                Text(
                    text = if (isArabic) question.explanationAr else question.explanationEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (correct) ChemEmerald else MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun QuantitativePlotCanvas(
    series: LabChartSeries,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    val gridColor = if (isDark) Color(0xFF334155) else Color(0xFFCBD5E1)
    val lineColor = MaterialTheme.colorScheme.primary
    val accentDot = Color(0xFFEC4899)
    Canvas(modifier = modifier.padding(12.dp)) {
        val pts = series.points
        if (pts.isEmpty()) return@Canvas
        val minX = pts.minOf { it.first }
        val maxX = pts.maxOf { it.first }.let { if (it <= minX) minX + 1f else it }
        val allY = pts.map { it.second } + listOfNotNull(series.markerY, series.referenceLineY)
        val minY = allY.minOrNull()?.let { kotlin.math.min(it, 0f) } ?: 0f
        val maxY = (allY.maxOrNull() ?: 10f).let { if (it <= minY) minY + 10f else it * 1.05f }

        val w = size.width
        val h = size.height
        val padL = 10f
        val padR = 10f
        val padT = 8f
        val padB = 8f
        val plotW = (w - padL - padR).coerceAtLeast(10f)
        val plotH = (h - padT - padB).coerceAtLeast(10f)

        // Axes & Grid
        for (k in 0..3) {
            val gy = padT + (k / 3f) * plotH
            drawLine(gridColor.copy(alpha = 0.55f), Offset(padL, gy), Offset(padL + plotW, gy), strokeWidth = 1.5f)
        }
        drawRect(gridColor, Offset(padL, padT), Size(plotW, plotH), style = Stroke(2f))

        fun mapX(x: Float): Float = padL + ((x - minX) / (maxX - minX)) * plotW
        fun mapY(y: Float): Float = (padT + plotH) - ((y - minY) / (maxY - minY)) * plotH

        series.referenceLineY?.let { refY ->
            val ry = mapY(refY)
            drawLine(Color(0xFF10B981).copy(alpha = 0.7f), Offset(padL, ry), Offset(padL + plotW, ry), strokeWidth = 2.2f)
        }

        val sorted = pts.sortedBy { it.first }
        val path = Path()
        sorted.forEachIndexed { idx, (px, py) ->
            val sx = mapX(px)
            val sy = mapY(py)
            if (idx == 0) path.moveTo(sx, sy) else path.lineTo(sx, sy)
        }
        drawPath(path, lineColor, style = Stroke(4f))
        sorted.forEach { (px, py) ->
            drawCircle(lineColor.copy(alpha = 0.65f), radius = 3.5f, center = Offset(mapX(px), mapY(py)))
        }

        if (series.markerX != null && series.markerY != null) {
            val mx = mapX(series.markerX).coerceIn(padL, padL + plotW)
            val my = mapY(series.markerY).coerceIn(padT, padT + plotH)
            drawCircle(accentDot.copy(alpha = 0.25f), radius = 12f, center = Offset(mx, my))
            drawCircle(accentDot, radius = 6.5f, center = Offset(mx, my))
        }
    }
}
