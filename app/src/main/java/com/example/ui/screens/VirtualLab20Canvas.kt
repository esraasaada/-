package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.NoteAdd
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.LabReportEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.domain.lab.LabCategory
import com.example.domain.lab.LabPlayMode
import com.example.domain.lab.LabTrialEntry
import com.example.domain.lab.VirtualExperimentSpec
import com.example.domain.lab.VirtualLabCatalog20
import com.example.domain.lab.VirtualLabExtended8
import com.example.ui.components.DragAndDropLabBench
import com.example.ui.components.ExperimentVisualHeader
import com.example.ui.components.LabDraggableTool
import com.example.ui.components.VirtualLabInquiryPanel
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VirtualLab20Workbench(
    selectedExperiment: VirtualExperimentSpec,
    isArabic: Boolean,
    isDark: Boolean,
    studentName: String,
    onSelectExperiment: (VirtualExperimentSpec) -> Unit,
    onSpeakText: (String) -> Unit,
    onUpdateLabProgress: (String, (VirtualLabProgressEntity) -> VirtualLabProgressEntity) -> Unit,
    onCreateLabReport: (LabReportEntity) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    var selectedCategory by remember { mutableStateOf<LabCategory?>(null) }
    var playMode by remember { mutableStateOf(LabPlayMode.GUIDED) }
    val selectedTools = remember(selectedExperiment.id) { mutableStateListOf<String>() }
    var param1 by remember(selectedExperiment.id) { mutableFloatStateOf(selectedExperiment.param1Default) }
    var param2Index by remember(selectedExperiment.id) { mutableIntStateOf(0) }
    var acidMolarity by remember(selectedExperiment.id) { mutableStateOf(0.50) }
    var dropStepMl by remember(selectedExperiment.id) { mutableFloatStateOf(0.5f) }
    var predictionText by remember(selectedExperiment.id) { mutableStateOf("") }
    var conclusionText by remember(selectedExperiment.id) { mutableStateOf("") }
    val trials = remember(selectedExperiment.id) { mutableStateListOf<LabTrialEntry>() }
    var isRunning by remember(selectedExperiment.id) { mutableStateOf(false) }
    var simProgress by remember(selectedExperiment.id) { mutableFloatStateOf(0f) }

    fun recordCurrentTrial(volOrParam: Float = param1, prog: Float = simProgress) {
        val currentReadout = VirtualLabCatalog20.evaluateReadout(selectedExperiment, volOrParam, param2Index, prog, acidMolarity)
        val p2Label = (if (isArabic) selectedExperiment.param2OptionsAr else selectedExperiment.param2OptionsEn)
            .getOrElse(param2Index) { "-" }
        trials.add(
            LabTrialEntry(
                trialNumber = trials.size + 1,
                param1Text = "${String.format(Locale.US, "%.1f", volOrParam)} ${selectedExperiment.param1Unit}",
                param2Text = p2Label,
                primaryText = currentReadout.primaryMetricValue,
                secondaryText = currentReadout.secondaryMetricValue,
                phText = String.format(Locale.US, "%.2f", currentReadout.phValue),
                tempText = "${String.format(Locale.US, "%.1f", currentReadout.tempCelsius)}°C",
                numericX = volOrParam,
                numericY = if (selectedExperiment.id == "titration_burette") currentReadout.phValue.toFloat() else currentReadout.tempCelsius.toFloat()
            )
        )
    }

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (simProgress < 1f) {
                delay(65)
                simProgress = (simProgress + 0.04f).coerceAtMost(1f)
            }
            isRunning = false
            val readout = VirtualLabCatalog20.evaluateReadout(selectedExperiment, param1, param2Index, simProgress, acidMolarity)
            recordCurrentTrial(param1, simProgress)
            onUpdateLabProgress(selectedExperiment.id) { cur ->
                cur.copy(
                    reactionRunCount = cur.reactionRunCount + 1,
                    isCompleted = true,
                    safetyAcknowledged = true,
                    lastMeasuredPh = String.format(Locale.US, "%.2f", readout.phValue),
                    lastMeasuredTemp = "${String.format(Locale.US, "%.1f", readout.tempCelsius)} °C"
                )
            }
            if (playMode == LabPlayMode.CHALLENGE && readout.challengePassed) {
                onPlayFeedback(true)
            }
        }
    }

    val filteredList = remember(selectedCategory) {
        if (selectedCategory == null) VirtualLabCatalog20.experiments
        else VirtualLabCatalog20.experiments.filter { it.category == selectedCategory }
    }
    val readout = VirtualLabCatalog20.evaluateReadout(selectedExperiment, param1, param2Index, simProgress, acidMolarity)
    val toolsList = if (isArabic) selectedExperiment.toolsRequiredAr else selectedExperiment.toolsRequiredEn

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Category Filter Row
        Text(
            text = if (isArabic) "مكتبة التجارب الافتراضية (${VirtualLabCatalog20.experiments.size} تجربة تفاعلية)" else "${VirtualLabCatalog20.experiments.size} Interactive Virtual Chemistry Experiments",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedCategory == null,
                onClick = { selectedCategory = null },
                label = { Text(if (isArabic) "الكل (${VirtualLabCatalog20.experiments.size})" else "All (${VirtualLabCatalog20.experiments.size})", maxLines = 1) }
            )
            LabCategory.entries.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isArabic) cat.titleAr else cat.titleEn, maxLines = 1) }
                )
            }
        }

        // Experiment Quick Selector Strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filteredList.forEach { exp ->
                val isSelected = exp.id == selectedExperiment.id
                Surface(
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                            shape = MaterialTheme.shapes.small
                        )
                        .clickable { onSelectExperiment(exp) }
                        .testTag("exp_pick_${exp.id}"),
                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${exp.number}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Text(
                            text = if (isArabic) exp.titleAr else exp.titleEn,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Experiment Header + Guided / Inquiry / Challenge Mode Picker
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ExperimentVisualHeader(
                    experiment = selectedExperiment,
                    isArabic = isArabic,
                    isDarkMode = isDark
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "#${selectedExperiment.number} • ${if (isArabic) selectedExperiment.titleAr else selectedExperiment.titleEn}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = selectedExperiment.equation,
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = JetBrainsMonoFamily,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = {
                            val title = if (isArabic) selectedExperiment.titleAr else selectedExperiment.titleEn
                            val obs = if (isArabic) readout.observationAr else readout.observationEn
                            onSpeakText("$title. $obs")
                        }
                    ) {
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Speak experiment", tint = MaterialTheme.colorScheme.primary)
                    }
                }

                // 3 Pedagogical Modes
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LabPlayMode.entries.forEach { mode ->
                        FilterChip(
                            selected = playMode == mode,
                            onClick = { playMode = mode },
                            label = { Text(if (isArabic) mode.labelAr else mode.labelEn) }
                        )
                    }
                }

                // Mode-specific banner
                when (playMode) {
                    LabPlayMode.GUIDED -> Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.HealthAndSafety, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (isArabic) selectedExperiment.safetyAr else selectedExperiment.safetyEn,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    LabPlayMode.INQUIRY -> Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = if (isArabic) selectedExperiment.inquiryHintAr else selectedExperiment.inquiryHintEn,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    LabPlayMode.CHALLENGE -> Surface(
                        color = if (readout.challengePassed) ChemEmerald.copy(alpha = 0.14f) else ChemAmber.copy(alpha = 0.14f),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(
                                if (readout.challengePassed) Icons.Default.EmojiEvents else Icons.Default.Science,
                                contentDescription = null,
                                tint = if (readout.challengePassed) ChemEmerald else ChemAmber
                            )
                            Column {
                                Text(
                                    text = if (isArabic) selectedExperiment.challengeGoalAr else selectedExperiment.challengeGoalEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (readout.challengePassed) {
                                    Text(
                                        text = if (isArabic) "تم اجتياز التحدي العلمي بنجاح! ✓" else "Challenge Goal Achieved! ✓",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = ChemEmerald,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // Selectable Equipment & PPE Shelf
                Text(
                    text = if (isArabic) "اختر الأدوات وأدوات السلامة (${selectedTools.size}/${toolsList.size}):" else "Select Required Equipment & PPE (${selectedTools.size}/${toolsList.size}):",
                    style = MaterialTheme.typography.labelLarge
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    toolsList.forEach { tool ->
                        val picked = tool in selectedTools
                        FilterChip(
                            selected = picked,
                            onClick = {
                                if (picked) selectedTools.remove(tool) else selectedTools.add(tool)
                            },
                            label = { Text(tool, style = MaterialTheme.typography.labelSmall) },
                            leadingIcon = if (picked) {
                                { Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(15.dp)) }
                            } else null
                        )
                    }
                }
            }
        }

        // Interactive Bench Visualization with Real Drag-and-Drop Tool Dock
        var lastDropMsg by remember(selectedExperiment.id) { mutableStateOf<String?>(null) }
        val stepSize = ((selectedExperiment.param1Range.endInclusive - selectedExperiment.param1Range.start) / 6f).coerceAtLeast(0.5f)
        val draggableTools = remember(selectedExperiment.id, isArabic) {
            if (selectedExperiment.id == "titration_burette") {
                listOf(
                    LabDraggableTool("safety", "Safety Goggles", "نظارات السلامة", "PPE", Icons.Default.HealthAndSafety, ChemEmerald),
                    LabDraggableTool("drop", "+0.5 mL Drop", "قطرة +0.5 مل", "NaOH", Icons.Default.WaterDrop, Color(0xFF0284C7)),
                    LabDraggableTool("stream", "+2.5 mL Stream", "دفعة +2.5 مل", "NaOH", Icons.Default.Bolt, Color(0xFF7C3AED)),
                    LabDraggableTool("switch_mode", "Switch Indicator", "تبديل الكاشف", "pH Dye", Icons.Default.SwapHoriz, ChemAmber)
                )
            } else {
                listOf(
                    LabDraggableTool("safety", "Safety Goggles", "نظارات السلامة", "PPE", Icons.Default.HealthAndSafety, ChemEmerald),
                    LabDraggableTool("dose", "Add Reagent/Heat", "إضافة جرعة/حرارة", "+Step", Icons.Default.WaterDrop, Color(0xFF0284C7)),
                    LabDraggableTool("switch_sample", "Switch Sample", "تغيير العينة/المسار", "Mode", Icons.Default.SwapHoriz, ChemAmber),
                    LabDraggableTool("run_sim", "Start Reaction", "تشغيل التفاعل", "Run ▶", Icons.Default.PlayArrow, Color(0xFF7C3AED))
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                DragAndDropLabBench(
                    tools = draggableTools,
                    isArabic = isArabic,
                    lastDropFeedback = lastDropMsg,
                    onToolDropped = { tool ->
                        onPlayFeedback(true)
                        when (tool.id) {
                            "safety" -> {
                                val goggleLabel = toolsList.firstOrNull() ?: if (isArabic) "نظارات السلامة" else "Safety Goggles"
                                if (goggleLabel !in selectedTools) selectedTools.add(goggleLabel)
                                onUpdateLabProgress(selectedExperiment.id) { it.copy(safetyAcknowledged = true) }
                                lastDropMsg = if (isArabic) "تم ارتداء $goggleLabel ✓" else "Equipped $goggleLabel ✓"
                            }
                            "drop" -> {
                                param1 = (param1 + dropStepMl).coerceAtMost(40f)
                                simProgress = 1f
                                recordCurrentTrial(param1, 1f)
                                val rNow = VirtualLabCatalog20.evaluateReadout(selectedExperiment, param1, param2Index, 1f, acidMolarity)
                                onUpdateLabProgress(selectedExperiment.id) { cur ->
                                    cur.copy(
                                        reactionRunCount = cur.reactionRunCount + 1,
                                        isCompleted = cur.isCompleted || rNow.challengePassed,
                                        safetyAcknowledged = true,
                                        lastMeasuredPh = String.format(Locale.US, "%.2f", rNow.phValue),
                                        lastMeasuredTemp = "${String.format(Locale.US, "%.1f", rNow.tempCelsius)} °C"
                                    )
                                }
                                lastDropMsg = if (isArabic) "أضيفت قطرة NaOH (+${dropStepMl} مل)" else "Dropped +${dropStepMl} mL NaOH into flask"
                            }
                            "stream" -> {
                                param1 = (param1 + 2.5f).coerceAtMost(40f)
                                simProgress = 1f
                                recordCurrentTrial(param1, 1f)
                                val rNow = VirtualLabCatalog20.evaluateReadout(selectedExperiment, param1, param2Index, 1f, acidMolarity)
                                onUpdateLabProgress(selectedExperiment.id) { cur ->
                                    cur.copy(
                                        reactionRunCount = cur.reactionRunCount + 1,
                                        isCompleted = cur.isCompleted || rNow.challengePassed,
                                        safetyAcknowledged = true,
                                        lastMeasuredPh = String.format(Locale.US, "%.2f", rNow.phValue),
                                        lastMeasuredTemp = "${String.format(Locale.US, "%.1f", rNow.tempCelsius)} °C"
                                    )
                                }
                                lastDropMsg = if (isArabic) "أضيف +2.5 مل NaOH للسحاحة" else "Added +2.5 mL NaOH stream"
                            }
                            "dose" -> {
                                val nextVal = param1 + stepSize
                                param1 = if (nextVal > selectedExperiment.param1Range.endInclusive) selectedExperiment.param1Range.start else nextVal
                                lastDropMsg = "${if (isArabic) "تم ضبط المتغير:" else "Applied"} ${String.format(Locale.US, "%.1f", param1)} ${selectedExperiment.param1Unit}"
                            }
                            "switch_mode", "switch_sample" -> {
                                val count = selectedExperiment.param2OptionsEn.size.coerceAtLeast(1)
                                param2Index = (param2Index + 1) % count
                                val chosen = if (isArabic) selectedExperiment.param2OptionsAr[param2Index] else selectedExperiment.param2OptionsEn[param2Index]
                                lastDropMsg = if (isArabic) "تم التبديل إلى: $chosen" else "Switched to: $chosen"
                            }
                            "run_sim" -> {
                                if (simProgress >= 1f) simProgress = 0f
                                isRunning = true
                                lastDropMsg = if (isArabic) "بدأت المحاكاة الحية..." else "Running live reaction..."
                            }
                        }
                    }
                ) { isHovering ->
                    val stageBg = if (isHovering) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.24f)
                    } else if (isDark) Color(0xFF0A162D) else Color(0xFFF0FAFC)

                    Box(modifier = Modifier.fillMaxWidth().background(stageBg).padding(6.dp)) {
                        if (selectedExperiment.id == "titration_burette") {
                            TitrationBuretteCanvas(
                                addedNaohMl = param1,
                                ph = readout.phValue,
                                liquidColor = Color(readout.liquidColorHex),
                                isDark = isDark,
                                acidMolarity = acidMolarity,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(250.dp)
                            )
                        } else {
                            GenericExperimentCanvas(
                                experimentId = selectedExperiment.id,
                                liquidColor = Color(readout.liquidColorHex),
                                bubbleIntensity = readout.bubbleIntensity,
                                progress = simProgress,
                                param1Norm = ((param1 - selectedExperiment.param1Range.start) /
                                    (selectedExperiment.param1Range.endInclusive - selectedExperiment.param1Range.start).coerceAtLeast(1f)).coerceIn(0f, 1f),
                                isDark = isDark,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(215.dp)
                            )
                        }
                    }
                }

                if (selectedExperiment.id == "titration_burette") {
                    val eqVol = (25.0 * acidMolarity) / 0.50
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (isArabic) {
                                    "نقطة التكافؤ (pH = 7.00 عند ${String.format(Locale.US, "%.1f", eqVol)} مل)  ≠  نقطة النهاية (تغير لون الكاشف)"
                                } else {
                                    "Equivalence Point (pH = 7.00 at ${String.format(Locale.US, "%.1f", eqVol)} mL)  vs  Endpoint (Indicator Color Shift)"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isArabic) "تركيز حمض HCl في الدورق (25.0 مل):" else "Analyte HCl Concentration (25.0 mL in Flask):",
                                style = MaterialTheme.typography.labelSmall
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(0.25, 0.50, 0.75).forEach { m ->
                                    FilterChip(
                                        selected = abs(acidMolarity - m) < 0.01,
                                        onClick = {
                                            acidMolarity = m
                                            param1 = 0f
                                            simProgress = 0f
                                        },
                                        label = { Text("${String.format(Locale.US, "%.2f", m)} M HCl", style = MaterialTheme.typography.labelSmall) }
                                    )
                                }
                            }
                            Text(
                                text = if (isArabic) "حجم القطرة الواحدة من السحاحة:" else "Burette Drop Precision:",
                                style = MaterialTheme.typography.labelSmall
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(0.1f, 0.5f, 1.0f, 2.5f).forEach { step ->
                                    FilterChip(
                                        selected = abs(dropStepMl - step) < 0.05f,
                                        onClick = { dropStepMl = step },
                                        label = { Text("+${step} mL", style = MaterialTheme.typography.labelSmall) }
                                    )
                                }
                            }
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                param1 = (param1 + dropStepMl).coerceAtMost(40f)
                                simProgress = 1f
                                recordCurrentTrial(param1, 1f)
                                val rNow = VirtualLabCatalog20.evaluateReadout(selectedExperiment, param1, param2Index, 1f, acidMolarity)
                                onUpdateLabProgress(selectedExperiment.id) { cur ->
                                    cur.copy(
                                        reactionRunCount = cur.reactionRunCount + 1,
                                        isCompleted = cur.isCompleted || rNow.challengePassed,
                                        safetyAcknowledged = true,
                                        lastMeasuredPh = String.format(Locale.US, "%.2f", rNow.phValue),
                                        lastMeasuredTemp = "${String.format(Locale.US, "%.1f", rNow.tempCelsius)} °C"
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("titration_drop_btn")
                        ) {
                            Icon(Icons.Default.WaterDrop, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "+${dropStepMl} مل" else "+${dropStepMl} mL Drop", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = {
                                param1 = (param1 + 2.5f).coerceAtMost(40f)
                                simProgress = 1f
                                recordCurrentTrial(param1, 1f)
                                val rNow = VirtualLabCatalog20.evaluateReadout(selectedExperiment, param1, param2Index, 1f, acidMolarity)
                                onUpdateLabProgress(selectedExperiment.id) { cur ->
                                    cur.copy(
                                        reactionRunCount = cur.reactionRunCount + 1,
                                        isCompleted = cur.isCompleted || rNow.challengePassed,
                                        safetyAcknowledged = true,
                                        lastMeasuredPh = String.format(Locale.US, "%.2f", rNow.phValue),
                                        lastMeasuredTemp = "${String.format(Locale.US, "%.1f", rNow.tempCelsius)} °C"
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("titration_stream_btn")
                        ) {
                            Text(if (isArabic) "+2.5 مل تدفق" else "+2.5 mL Stream", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = {
                                param1 = 0f
                                simProgress = 0f
                            },
                            modifier = Modifier.testTag("titration_reset_btn")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset titration")
                        }
                    }
                }

                // Telemetry Readout Row
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TelemetryChip(
                        modifier = Modifier.weight(1f),
                        label = if (isArabic) readout.primaryMetricLabelAr else readout.primaryMetricLabelEn,
                        value = readout.primaryMetricValue,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    TelemetryChip(
                        modifier = Modifier.weight(1f),
                        label = if (isArabic) readout.secondaryMetricLabelAr else readout.secondaryMetricLabelEn,
                        value = readout.secondaryMetricValue,
                        accent = MaterialTheme.colorScheme.secondary
                    )
                    TelemetryChip(
                        modifier = Modifier.weight(1f),
                        label = "Temp",
                        value = "${String.format(Locale.US, "%.1f", readout.tempCelsius)}°C",
                        accent = ChemAmber
                    )
                }

                // Controls
                val p1Label = if (isArabic) selectedExperiment.param1LabelAr else selectedExperiment.param1LabelEn
                Text(
                    "$p1Label: ${String.format(Locale.US, "%.1f", param1)} ${selectedExperiment.param1Unit}",
                    style = MaterialTheme.typography.labelLarge
                )
                Slider(
                    value = param1,
                    onValueChange = {
                        param1 = it
                        if (selectedExperiment.id == "titration_burette") simProgress = 1f
                    },
                    valueRange = selectedExperiment.param1Range
                )

                val p2Opts = if (isArabic) selectedExperiment.param2OptionsAr else selectedExperiment.param2OptionsEn
                Text(
                    if (isArabic) selectedExperiment.param2LabelAr else selectedExperiment.param2LabelEn,
                    style = MaterialTheme.typography.labelLarge
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    p2Opts.forEachIndexed { idx, label ->
                        FilterChip(
                            selected = param2Index == idx,
                            onClick = { param2Index = idx },
                            label = { Text(label) }
                        )
                    }
                }

                if (selectedExperiment.id != "titration_burette") {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                if (simProgress >= 1f) simProgress = 0f
                                isRunning = true
                            },
                            modifier = Modifier.weight(1f).testTag("run_exp_20_btn")
                        ) {
                            Text(if (isArabic) "تشغيل التجربة" else "Run Simulation")
                        }
                        OutlinedButton(
                            onClick = {
                                isRunning = false
                                simProgress = 0f
                            }
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset")
                        }
                    }
                }

                // Live Scientific Observation + Export to PDF Lab Report
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = if (isArabic) readout.observationAr else readout.observationEn,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Button(
                    onClick = {
                        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                        val trialLog = if (trials.isEmpty()) {
                            "${readout.primaryMetricLabelEn}: ${readout.primaryMetricValue} | ${readout.secondaryMetricLabelEn}: ${readout.secondaryMetricValue}"
                        } else {
                            trials.joinToString("\n") { t ->
                                "#${t.trialNumber} (${t.param1Text}, ${t.param2Text}) -> ${t.primaryText} | pH ${t.phText} | ${t.tempText}"
                            }
                        }
                        val draft = LabReportEntity(
                            title = if (isArabic) selectedExperiment.titleAr else selectedExperiment.titleEn,
                            studentName = studentName,
                            gradeSection = "Grade 10 Chemistry",
                            dateText = today,
                            unitName = if (isArabic) selectedExperiment.category.titleAr else selectedExperiment.category.titleEn,
                            experimentName = selectedExperiment.equation,
                            purpose = "Investigate ${selectedExperiment.titleEn} under controlled variables.",
                            materials = selectedExperiment.toolsRequiredEn.joinToString(", "),
                            safety = selectedExperiment.safetyEn,
                            procedure = "${selectedExperiment.param1LabelEn}: ${String.format(Locale.US, "%.1f", param1)} ${selectedExperiment.param1Unit}",
                            hypothesis = predictionText.ifBlank { selectedExperiment.inquiryHintEn },
                            observations = if (isArabic) readout.observationAr else readout.observationEn,
                            results = trialLog,
                            conclusion = conclusionText.ifBlank { "Experimental findings support stoichiometric and kinetic principles of ${selectedExperiment.equation}." },
                            analysisQuestions = selectedExperiment.challengeGoalEn
                        )
                        onCreateLabReport(draft)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ChemEmerald),
                    modifier = Modifier.fillMaxWidth().testTag("lab20_to_report_btn")
                ) {
                    Icon(Icons.Default.NoteAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(8.dp))
                    Text(if (isArabic) "تحويل القراءات إلى تقرير مخبري (PDF)" else "Create Lab Report & PDF from Results")
                }
            }
        }

        VirtualLabInquiryPanel(
            experiment = selectedExperiment,
            isArabic = isArabic,
            isDark = isDark,
            predictionText = predictionText,
            onPredictionChange = { predictionText = it },
            conclusionText = conclusionText,
            onConclusionChange = { conclusionText = it },
            trials = trials,
            onRecordTrial = { recordCurrentTrial(param1, simProgress.coerceAtLeast(1f)) },
            onClearTrials = { trials.clear() },
            chartSeries = VirtualLabExtended8.computeChartSeries(
                spec = selectedExperiment,
                param1 = param1,
                param2Index = param2Index,
                acidMolarity = acidMolarity,
                trials = trials
            ),
            onAnswerFeedback = onPlayFeedback
        )
    }
}

@Composable
fun TitrationBuretteCanvas(
    addedNaohMl: Float,
    ph: Double,
    liquidColor: Color,
    isDark: Boolean,
    acidMolarity: Double = 0.50,
    modifier: Modifier = Modifier
) {
    val stroke = if (isDark) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val buretteX = w * 0.28f

        // Burette Clamp Stand
        drawLine(stroke.copy(alpha = 0.65f), Offset(buretteX - 48f, h * 0.08f), Offset(buretteX - 48f, h * 0.92f), strokeWidth = 6f)
        drawLine(stroke.copy(alpha = 0.65f), Offset(buretteX - 75f, h * 0.92f), Offset(buretteX + 75f, h * 0.92f), strokeWidth = 6f)
        drawLine(stroke.copy(alpha = 0.65f), Offset(buretteX - 48f, h * 0.24f), Offset(buretteX - 14f, h * 0.24f), strokeWidth = 4f)

        // Burette Tube (0..40 mL scale)
        val burTop = h * 0.06f
        val burBot = h * 0.48f
        val fillFrac = ((40f - addedNaohMl) / 40f).coerceIn(0.05f, 1f)
        val liqTop = burBot - (burBot - burTop) * fillFrac
        drawRect(Color(0xFFBAE6FD).copy(alpha = 0.85f), Offset(buretteX - 10f, liqTop), Size(20f, burBot - liqTop))
        drawRect(stroke, Offset(buretteX - 10f, burTop), Size(20f, burBot - burTop), style = Stroke(3f))
        // Stopcock valve
        drawCircle(if (abs(addedNaohMl - 25f) <= 0.6f) Color(0xFF10B981) else Color(0xFF0284C7), radius = 8f, center = Offset(buretteX, burBot + 8f))
        // Drip tip
        drawLine(stroke, Offset(buretteX, burBot + 16f), Offset(buretteX, burBot + 28f), strokeWidth = 3f)

        // Erlenmeyer Flask below burette
        val flaskTop = h * 0.60f
        val flaskBot = h * 0.90f
        val liqPath = Path().apply {
            moveTo(buretteX - 24f, flaskTop + 26f)
            lineTo(buretteX + 24f, flaskTop + 26f)
            lineTo(buretteX + 46f, flaskBot - 3f)
            lineTo(buretteX - 46f, flaskBot - 3f)
            close()
        }
        drawPath(liqPath, liquidColor.copy(alpha = 0.88f))
        val outline = Path().apply {
            moveTo(buretteX - 14f, flaskTop - 8f)
            lineTo(buretteX - 14f, flaskTop + 6f)
            lineTo(buretteX - 48f, flaskBot)
            lineTo(buretteX + 48f, flaskBot)
            lineTo(buretteX + 14f, flaskTop + 6f)
            lineTo(buretteX + 14f, flaskTop - 8f)
        }
        drawPath(outline, stroke, style = Stroke(3.5f))

        // Right-side Live Titration pH Curve Chart (0..40 mL, pH 0..14)
        val gLeft = w * 0.50f
        val gRight = w * 0.94f
        val gTop = h * 0.14f
        val gBot = h * 0.84f
        drawRect(stroke.copy(alpha = 0.25f), Offset(gLeft, gTop), Size(gRight - gLeft, gBot - gTop), style = Stroke(2f))
        // pH 7 dashed guide line
        val y7 = gBot - (7f / 14f) * (gBot - gTop)
        drawLine(Color(0xFF10B981).copy(alpha = 0.45f), Offset(gLeft, y7), Offset(gRight, y7), strokeWidth = 2f)

        // Sigmoid path up to addedNaohMl
        val eqVol = ((25.0 * acidMolarity) / 0.50).toFloat()
        val eqX = gLeft + (eqVol / 40f).coerceIn(0f, 1f) * (gRight - gLeft)
        drawLine(Color(0xFF0284C7).copy(alpha = 0.4f), Offset(eqX, gTop), Offset(eqX, gBot), strokeWidth = 2f)

        val curvePath = Path()
        val steps = (addedNaohMl * 2f).toInt().coerceAtLeast(1)
        for (i in 0..steps) {
            val ml = (i / 2f).coerceAtMost(addedNaohMl)
            val p = VirtualLabCatalog20.titrationPhForNaohAdded(ml, acidMolarity).toFloat()
            val px = gLeft + (ml / 40f) * (gRight - gLeft)
            val py = gBot - (p / 14f) * (gBot - gTop)
            if (i == 0) curvePath.moveTo(px, py) else curvePath.lineTo(px, py)
        }
        drawPath(curvePath, Color(0xFF6366F1), style = Stroke(4f))

        // Equivalence Point marker at (eqVol, pH 7.0)
        drawCircle(Color(0xFF10B981), radius = 5.5f, center = Offset(eqX, y7))

        // Current Point Dot
        val curX = gLeft + (addedNaohMl / 40f) * (gRight - gLeft)
        val curY = gBot - (ph.toFloat() / 14f) * (gBot - gTop)
        drawCircle(Color(0xFFEC4899), radius = 7f, center = Offset(curX, curY))
    }
}

@Composable
fun GenericExperimentCanvas(
    experimentId: String,
    liquidColor: Color,
    bubbleIntensity: Float,
    progress: Float,
    param1Norm: Float,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    val stroke = if (isDark) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f

        when {
            experimentId == "flame_test_spectra" -> {
                // Bunsen burner + colored flame cone
                drawRect(Color(0xFF64748B), Offset(cx - 18f, h * 0.65f), Size(36f, h * 0.25f))
                drawRect(Color(0xFF475569), Offset(cx - 48f, h * 0.88f), Size(96f, 12f))
                val flameH = h * (0.36f + param1Norm * 0.22f)
                val flamePath = Path().apply {
                    moveTo(cx - 26f, h * 0.65f)
                    quadraticTo(cx - 34f, h * 0.65f - flameH * 0.55f, cx, h * 0.65f - flameH)
                    quadraticTo(cx + 34f, h * 0.65f - flameH * 0.55f, cx + 26f, h * 0.65f)
                    close()
                }
                drawPath(flamePath, Brush.verticalGradient(listOf(liquidColor, liquidColor.copy(alpha = 0.65f), Color(0xFF38BDF8))))
            }
            experimentId == "boyles_law_piston" || experimentId == "charles_law_balloon" || experimentId == "kmt_phase_chamber" -> {
                // Gas Chamber / Piston + moving molecules
                val boxTop = h * 0.14f
                val boxBot = h * 0.86f
                val boxW = w * 0.62f
                val pistonOffset = if (experimentId == "boyles_law_piston") (1f - param1Norm) * boxW * 0.45f else 0f
                drawRoundRect(
                    color = liquidColor.copy(alpha = 0.14f),
                    topLeft = Offset(cx - boxW / 2f + pistonOffset, boxTop),
                    size = Size(boxW - pistonOffset, boxBot - boxTop),
                    cornerRadius = CornerRadius(14f, 14f)
                )
                drawRoundRect(
                    color = stroke,
                    topLeft = Offset(cx - boxW / 2f + pistonOffset, boxTop),
                    size = Size(boxW - pistonOffset, boxBot - boxTop),
                    cornerRadius = CornerRadius(14f, 14f),
                    style = Stroke(4f)
                )
                val count = 14
                for (i in 0 until count) {
                    val x = (cx - boxW / 2f + pistonOffset + 18f) + ((i * 37f + param1Norm * 85f) % (boxW - pistonOffset - 36f).coerceAtLeast(20f))
                    val y = boxTop + 20f + ((i * 29f + progress * 120f) % (boxBot - boxTop - 40f))
                    drawCircle(liquidColor, radius = 7f, center = Offset(x, y))
                }
            }
            experimentId == "electrolyte_conductivity" -> {
                // Light bulb + two graphite electrodes dipped inside electrolyte beaker
                val bulbGlow = ((liquidColor == Color(0xFFFDE047))).let { if (it) 0.95f else 0.18f }
                drawCircle(Color(0xFFFACC15).copy(alpha = bulbGlow * 0.35f), radius = 38f, center = Offset(cx, h * 0.18f))
                drawCircle(liquidColor, radius = 20f, center = Offset(cx, h * 0.18f))
                drawCircle(stroke, radius = 20f, center = Offset(cx, h * 0.18f), style = Stroke(3f))
                // Wires to electrodes
                drawLine(stroke, Offset(cx - 10f, h * 0.27f), Offset(cx - 42f, h * 0.78f), strokeWidth = 4.5f)
                drawLine(stroke, Offset(cx + 10f, h * 0.27f), Offset(cx + 42f, h * 0.78f), strokeWidth = 4.5f)
                // Beaker
                drawRoundRect(Color(0xFF38BDF8).copy(alpha = 0.22f), Offset(cx - w * 0.22f, h * 0.48f), Size(w * 0.44f, h * 0.38f), CornerRadius(10f, 10f))
                drawRoundRect(stroke, Offset(cx - w * 0.22f, h * 0.42f), Size(w * 0.44f, h * 0.44f), CornerRadius(10f, 10f), style = Stroke(3.5f))
            }
            experimentId == "density_column_mix" -> {
                // Tall graduated cylinder showing 3 density layers (Honey -> Blue Saltwater -> Yellow Oil)
                val cw = w * 0.24f
                val topY = h * 0.14f
                val botY = h * 0.88f
                val layerH = (botY - topY) / 3f
                drawRect(Color(0xFFFACC15).copy(alpha = 0.75f), Offset(cx - cw / 2f, topY + 12f), Size(cw, layerH))
                drawRect(liquidColor.copy(alpha = 0.80f), Offset(cx - cw / 2f, topY + 12f + layerH), Size(cw, layerH))
                drawRect(Color(0xFFD97706).copy(alpha = 0.88f), Offset(cx - cw / 2f, topY + 12f + layerH * 2f), Size(cw, layerH - 12f))
                drawRoundRect(stroke, Offset(cx - cw / 2f, topY), Size(cw, botY - topY), CornerRadius(12f, 12f), style = Stroke(4f))
            }
            experimentId == "catalyst_energy_hill" -> {
                // Interactive Activation Energy curve + colliding particle height marker
                val sx = w * 0.12f
                val ex = w * 0.88f
                val uncat = Path().apply {
                    moveTo(sx, h * 0.56f)
                    cubicTo(w * 0.38f, h * 0.12f, w * 0.58f, h * 0.12f, ex, h * 0.78f)
                }
                val cat = Path().apply {
                    moveTo(sx, h * 0.56f)
                    cubicTo(w * 0.38f, h * 0.34f, w * 0.58f, h * 0.34f, ex, h * 0.78f)
                }
                drawPath(uncat, Color(0xFFF59E0B), style = Stroke(4f))
                drawPath(cat, Color(0xFF10B981), style = Stroke(4.5f))
                val ballY = h * (0.76f - param1Norm * 0.58f)
                drawCircle(liquidColor, radius = 11f, center = Offset(cx, ballY))
            }
            experimentId == "reversible_equilibrium" -> {
                // Twin sealed ampoules showing N2O4 <-> 2NO2 color shift
                val gap = w * 0.24f
                listOf(cx - gap, cx + gap).forEach { ax ->
                    drawRoundRect(liquidColor.copy(alpha = 0.82f), Offset(ax - 34f, h * 0.18f), Size(68f, h * 0.68f), CornerRadius(34f, 34f))
                    drawRoundRect(stroke, Offset(ax - 34f, h * 0.18f), Size(68f, h * 0.68f), CornerRadius(34f, 34f), style = Stroke(3.5f))
                }
            }
            experimentId == "atom_isotopes_lab" || experimentId == "electron_config_lab" || experimentId == "periodic_trends_lab" -> {
                // Concentric Bohr shells with animated electrons scaled to param1Norm
                val cy = h / 2f
                val maxR = minOf(w, h) * 0.40f
                val shells = 3
                for (s in 1..shells) {
                    val r = maxR * (s / shells.toFloat())
                    drawCircle(stroke.copy(alpha = 0.45f), radius = r, center = Offset(cx, cy), style = Stroke(2.5f))
                }
                drawCircle(liquidColor, radius = 14f + param1Norm * 8f, center = Offset(cx, cy))
                val eCount = (4 + (param1Norm * 14).toInt()).coerceIn(2, 18)
                for (e in 0 until eCount) {
                    val r = maxR * (if (e < 2) 0.33f else if (e < 10) 0.66f else 1f)
                    val angle = (e * 0.8f) + progress * 2f * PI.toFloat()
                    drawCircle(Color(0xFF00C4B8), radius = 5.5f, center = Offset(cx + cos(angle) * r, cy + sin(angle) * r))
                }
            }
            experimentId == "vsepr_shapes_lab" || experimentId == "ionic_covalent_lab" -> {
                // 2.5D Central Atom + Bonded Ligand Lobes
                val cy = h * 0.52f
                val bonds = (2 + (param1Norm * 2.5f).toInt()).coerceIn(2, 4)
                val spread = 78f
                for (b in 0 until bonds) {
                    val ang = (-PI / 2.0 + b * (2.0 * PI / bonds) + progress * 0.6).toFloat()
                    val tx = cx + cos(ang) * spread
                    val ty = cy + sin(ang) * spread * 0.72f
                    drawLine(stroke, Offset(cx, cy), Offset(tx, ty), strokeWidth = 6f)
                    drawCircle(Color(0xFF06B6D4), radius = 16f, center = Offset(tx, ty))
                }
                drawCircle(liquidColor, radius = 24f, center = Offset(cx, cy))
                drawCircle(Color.White.copy(alpha = 0.35f), radius = 7f, center = Offset(cx - 7f, cy - 7f))
            }
            experimentId == "conservation_balance_lab" -> {
                // Digital Scale Pan + Sealed Flask + Balloon Trap
                val cy = h * 0.56f
                drawRoundRect(Color(0xFF334155), Offset(cx - 74f, h * 0.76f), Size(148f, 26f), CornerRadius(8f, 8f))
                drawLine(stroke, Offset(cx - 50f, h * 0.76f), Offset(cx + 50f, h * 0.76f), strokeWidth = 4f)
                drawRoundRect(liquidColor.copy(alpha = 0.75f), Offset(cx - 32f, cy - 26f), Size(64f, 64f), CornerRadius(14f, 14f))
                drawRoundRect(stroke, Offset(cx - 32f, cy - 26f), Size(64f, 64f), CornerRadius(14f, 14f), style = Stroke(3.5f))
                drawOval(Color(0xFF10B981).copy(alpha = 0.7f), Offset(cx - 20f, h * 0.14f), Size(40f + progress * 16f, 34f))
            }
            else -> {
                // Glass Beaker / Calorimeter with liquid + bubbles/precipitate
                val bkW = w * 0.46f
                val bkTop = h * 0.22f
                val bkBot = h * 0.88f
                val liqTop = bkTop + 34f
                drawRoundRect(
                    color = liquidColor.copy(alpha = 0.78f),
                    topLeft = Offset(cx - bkW / 2f + 4f, liqTop),
                    size = Size(bkW - 8f, bkBot - liqTop - 4f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                if (experimentId == "double_replacement_precip") {
                    drawRoundRect(liquidColor, Offset(cx - bkW / 2f + 6f, bkBot - 28f), Size(bkW - 12f, 22f), CornerRadius(8f, 8f))
                }
                if (bubbleIntensity > 0.05f) {
                    val bubbles = (bubbleIntensity * 16).toInt().coerceAtLeast(3)
                    for (i in 0 until bubbles) {
                        val bx = cx + sin(i * 1.4).toFloat() * (bkW * 0.34f)
                        val by = bkBot - 16f - ((i * 19f + progress * 90f) % (bkBot - liqTop - 16f))
                        drawCircle(Color.White.copy(alpha = 0.85f), radius = 4f + (i % 3) * 1.8f, center = Offset(bx, by))
                    }
                }
                val path = Path().apply {
                    moveTo(cx - bkW / 2f, bkTop)
                    lineTo(cx - bkW / 2f, bkBot)
                    lineTo(cx + bkW / 2f, bkBot)
                    lineTo(cx + bkW / 2f, bkTop)
                }
                drawPath(path, stroke, style = Stroke(4.5f))
            }
        }
    }
}
