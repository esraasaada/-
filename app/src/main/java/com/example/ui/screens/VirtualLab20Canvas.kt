package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.NoteAdd
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.audio.LabSfxType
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
import com.example.ui.theme.ChemAcidRed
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

private fun serializeLabTrials(trials: List<LabTrialEntry>): String {
    return trials.joinToString("\n") { t ->
        listOf(
            t.trialNumber.toString(),
            t.param1Text.replace("|", "/"),
            t.param2Text.replace("|", "/"),
            t.primaryText.replace("|", "/"),
            t.secondaryText.replace("|", "/"),
            t.phText,
            t.tempText,
            String.format(Locale.US, "%.3f", t.numericX),
            String.format(Locale.US, "%.3f", t.numericY)
        ).joinToString("|")
    }
}

private fun deserializeLabTrials(raw: String?): List<LabTrialEntry> {
    if (raw.isNullOrBlank()) return emptyList()
    return raw.lines().mapNotNull { line ->
        val parts = line.split("|")
        if (parts.size < 9) return@mapNotNull null
        val num = parts[0].toIntOrNull() ?: return@mapNotNull null
        val nx = parts[7].toFloatOrNull() ?: 0f
        val ny = parts[8].toFloatOrNull() ?: 0f
        LabTrialEntry(
            trialNumber = num,
            param1Text = parts[1],
            param2Text = parts[2],
            primaryText = parts[3],
            secondaryText = parts[4],
            phText = parts[5],
            tempText = parts[6],
            numericX = nx,
            numericY = ny
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VirtualLab20Workbench(
    selectedExperiment: VirtualExperimentSpec,
    savedProgress: VirtualLabProgressEntity? = null,
    isArabic: Boolean,
    isDark: Boolean,
    studentName: String,
    onSelectExperiment: (VirtualExperimentSpec) -> Unit,
    onSpeakText: (String) -> Unit,
    onUpdateLabProgress: (String, (VirtualLabProgressEntity) -> VirtualLabProgressEntity) -> Unit,
    onCreateLabReport: (LabReportEntity) -> Unit,
    onPlayFeedback: (Boolean) -> Unit,
    onPlayLabSfx: (LabSfxType) -> Unit = {}
) {
    val gasExperiments = remember {
        setOf(
            "vinegar_baking_soda",
            "catalase_h2o2_foam",
            "single_replacement_series",
            "acid_metal_rate",
            "limiting_reactant_balloon",
            "conservation_balance_lab",
            "electrolysis_water"
        )
    }
    var selectedCategory by remember { mutableStateOf<LabCategory?>(null) }
    var playMode by remember { mutableStateOf(LabPlayMode.GUIDED) }
    val selectedTools = remember(selectedExperiment.id) { mutableStateListOf<String>() }
    var param1 by remember(selectedExperiment.id) { mutableFloatStateOf(selectedExperiment.param1Default) }
    var param2Index by remember(selectedExperiment.id) { mutableIntStateOf(0) }
    var acidMolarity by remember(selectedExperiment.id) { mutableDoubleStateOf(0.50) }
    var analyteVolumeMl by remember(selectedExperiment.id) { mutableDoubleStateOf(25.0) }
    var isUnknownChallenge by remember(selectedExperiment.id) { mutableStateOf(false) }
    var unknownChallengeSeed by remember(selectedExperiment.id) { mutableIntStateOf(0) }
    var unknownGuessInput by remember(selectedExperiment.id) { mutableStateOf("") }
    var unknownCheckFeedback by remember(selectedExperiment.id) { mutableStateOf<Pair<Boolean, String>?>(null) }
    var dropStepMl by remember(selectedExperiment.id) { mutableFloatStateOf(0.5f) }
    var predictionText by remember(selectedExperiment.id) {
        mutableStateOf(savedProgress?.studentPrediction.orEmpty())
    }
    var conclusionText by remember(selectedExperiment.id) {
        mutableStateOf(savedProgress?.studentConclusion.orEmpty())
    }
    var safetyChecked by remember(selectedExperiment.id) {
        mutableStateOf(savedProgress?.safetyAcknowledged ?: false)
    }
    var previousAttemptSummary by remember(selectedExperiment.id) { mutableStateOf<String?>(null) }
    val trials = remember(selectedExperiment.id) {
        mutableStateListOf<LabTrialEntry>().apply {
            addAll(deserializeLabTrials(savedProgress?.recordedMeasurements))
        }
    }
    var isRunning by remember(selectedExperiment.id) { mutableStateOf(false) }
    var simProgress by remember(selectedExperiment.id) { mutableFloatStateOf(0f) }
    var dropletPulse by remember(selectedExperiment.id) { mutableIntStateOf(0) }

    val isTitration = selectedExperiment.id == "titration_burette"
    val unknownOptions = remember { listOf(0.20, 0.30, 0.40, 0.60, 0.70) }
    val effectiveAcidMolarity = if (isTitration && isUnknownChallenge) {
        unknownOptions[unknownChallengeSeed % unknownOptions.size]
    } else {
        acidMolarity
    }
    val eqVol = ((analyteVolumeMl * effectiveAcidMolarity) / 0.50).toFloat()
    val isOvershot = isTitration && param1 > eqVol + 0.65f
    val canRecordTrial = safetyChecked && (if (isTitration) param1 > 0.05f else simProgress >= 0.25f)

    fun persistInquiryState(
        pred: String = predictionText,
        conc: String = conclusionText,
        safe: Boolean = safetyChecked,
        trialList: List<LabTrialEntry> = trials,
        latestReadout: com.example.domain.lab.LabSimulationReadout? = null,
        incrementRun: Boolean = false
    ) {
        val serialized = serializeLabTrials(trialList)
        val completedNow = safe && trialList.isNotEmpty() && conc.isNotBlank() && (!isTitration || !isOvershot)
        onUpdateLabProgress(selectedExperiment.id) { cur ->
            cur.copy(
                studentPrediction = pred,
                studentConclusion = conc,
                safetyAcknowledged = safe,
                recordedMeasurements = serialized,
                reactionRunCount = if (incrementRun) cur.reactionRunCount + 1 else cur.reactionRunCount,
                lastMeasuredPh = latestReadout?.let { String.format(Locale.US, "%.2f", it.phValue) } ?: cur.lastMeasuredPh,
                lastMeasuredTemp = latestReadout?.let { "${String.format(Locale.US, "%.1f", it.tempCelsius)} °C" } ?: cur.lastMeasuredTemp,
                lastMeasuredPrimary = latestReadout?.primaryMetricValue ?: cur.lastMeasuredPrimary,
                isCompleted = cur.isCompleted || completedNow
            )
        }
    }

    fun recordCurrentTrial(volOrParam: Float = param1, prog: Float = simProgress) {
        if (!safetyChecked) return
        if (!isTitration && prog < 0.25f) return
        if (isTitration && volOrParam <= 0.05f) return
        val currentReadout = VirtualLabCatalog20.evaluateReadout(
            selectedExperiment, volOrParam, param2Index, prog, effectiveAcidMolarity, analyteVolumeMl
        )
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
                numericY = VirtualLabExtended8.extractNumericY(selectedExperiment, currentReadout)
            )
        )
        persistInquiryState(latestReadout = currentReadout)
    }

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (simProgress < 1f) {
                delay(65)
                simProgress = (simProgress + 0.04f).coerceAtMost(1f)
            }
            isRunning = false
            val readout = VirtualLabCatalog20.evaluateReadout(
                selectedExperiment, param1, param2Index, simProgress, effectiveAcidMolarity, analyteVolumeMl
            )
            if (safetyChecked) {
                recordCurrentTrial(param1, simProgress)
            } else {
                persistInquiryState(latestReadout = readout, incrementRun = true)
            }
            onUpdateLabProgress(selectedExperiment.id) { cur ->
                cur.copy(
                    reactionRunCount = cur.reactionRunCount + 1,
                    lastMeasuredPh = String.format(Locale.US, "%.2f", readout.phValue),
                    lastMeasuredTemp = "${String.format(Locale.US, "%.1f", readout.tempCelsius)} °C",
                    lastMeasuredPrimary = readout.primaryMetricValue
                )
            }
            if (selectedExperiment.id in gasExperiments || readout.bubbleIntensity > 0.25f) {
                onPlayLabSfx(LabSfxType.GAS_FIZZ)
            }
            if (playMode == LabPlayMode.CHALLENGE && readout.challengePassed && !isOvershot) {
                onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
            }
        }
    }

    val filteredList = remember(selectedCategory) {
        if (selectedCategory == null) VirtualLabCatalog20.experiments
        else VirtualLabCatalog20.experiments.filter { it.category == selectedCategory }
    }
    val readout = VirtualLabCatalog20.evaluateReadout(
        selectedExperiment, param1, param2Index, simProgress, effectiveAcidMolarity, analyteVolumeMl
    )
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
                        when (tool.id) {
                            "safety" -> {
                                onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
                                val goggleLabel = toolsList.firstOrNull() ?: if (isArabic) "نظارات السلامة" else "Safety Goggles"
                                if (goggleLabel !in selectedTools) selectedTools.add(goggleLabel)
                                safetyChecked = true
                                persistInquiryState(safe = true)
                                lastDropMsg = if (isArabic) "تم ارتداء $goggleLabel وتأكيد السلامة ✓" else "Equipped $goggleLabel & confirmed safety ✓"
                            }
                            "drop" -> {
                                safetyChecked = true
                                param1 = (param1 + dropStepMl).coerceAtMost(40f)
                                simProgress = 1f
                                dropletPulse++
                                val rNow = VirtualLabCatalog20.evaluateReadout(
                                    selectedExperiment, param1, param2Index, 1f, effectiveAcidMolarity, analyteVolumeMl
                                )
                                val overNow = isTitration && param1 > eqVol + 1.0f
                                onPlayLabSfx(if (overNow) LabSfxType.WARNING_BEEP else LabSfxType.DROP_PLOP)
                                if (!overNow && rNow.challengePassed) onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
                                recordCurrentTrial(param1, 1f)
                                persistInquiryState(safe = true, latestReadout = rNow, incrementRun = true)
                                lastDropMsg = if (isArabic) "أضيفت قطرة NaOH (+${dropStepMl} مل)" else "Dropped +${dropStepMl} mL NaOH into flask"
                            }
                            "stream" -> {
                                safetyChecked = true
                                param1 = (param1 + 2.5f).coerceAtMost(40f)
                                simProgress = 1f
                                dropletPulse++
                                val rNow = VirtualLabCatalog20.evaluateReadout(
                                    selectedExperiment, param1, param2Index, 1f, effectiveAcidMolarity, analyteVolumeMl
                                )
                                val overNow = isTitration && param1 > eqVol + 1.0f
                                onPlayLabSfx(if (overNow) LabSfxType.WARNING_BEEP else LabSfxType.DROP_PLOP)
                                if (!overNow && rNow.challengePassed) onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
                                recordCurrentTrial(param1, 1f)
                                persistInquiryState(safe = true, latestReadout = rNow, incrementRun = true)
                                lastDropMsg = if (isArabic) "أضيف +2.5 مل NaOH للسحاحة" else "Added +2.5 mL NaOH stream"
                            }
                            "dose" -> {
                                onPlayLabSfx(LabSfxType.DROP_PLOP)
                                val nextVal = param1 + stepSize
                                param1 = if (nextVal > selectedExperiment.param1Range.endInclusive) selectedExperiment.param1Range.start else nextVal
                                lastDropMsg = "${if (isArabic) "تم ضبط المتغير:" else "Applied"} ${String.format(Locale.US, "%.1f", param1)} ${selectedExperiment.param1Unit}"
                            }
                            "switch_mode", "switch_sample" -> {
                                onPlayFeedback(true)
                                val count = selectedExperiment.param2OptionsEn.size.coerceAtLeast(1)
                                param2Index = (param2Index + 1) % count
                                val chosen = if (isArabic) selectedExperiment.param2OptionsAr[param2Index] else selectedExperiment.param2OptionsEn[param2Index]
                                lastDropMsg = if (isArabic) "تم التبديل إلى: $chosen" else "Switched to: $chosen"
                            }
                            "run_sim" -> {
                                if (!safetyChecked) {
                                    onPlayLabSfx(LabSfxType.WARNING_BEEP)
                                    lastDropMsg = if (isArabic) "أكد السلامة أو اسحب نظارات السلامة أولاً!" else "Equip Safety Goggles or confirm safety first!"
                                } else {
                                    onPlayLabSfx(if (selectedExperiment.id in gasExperiments) LabSfxType.GAS_FIZZ else LabSfxType.DROP_PLOP)
                                    if (simProgress >= 1f) simProgress = 0f
                                    isRunning = true
                                    lastDropMsg = if (isArabic) "بدأت المحاكاة الحية..." else "Running live reaction..."
                                }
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
                                acidMolarity = effectiveAcidMolarity,
                                analyteVolumeMl = analyteVolumeMl,
                                hideEquivalenceLine = isUnknownChallenge,
                                dropletPulse = dropletPulse,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(255.dp)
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
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = if (isUnknownChallenge) {
                                    if (isArabic) "وضع التحدي: تركيز HCl مجهول! أضف NaOH (0.50 M) لتحديد نقطة التكافؤ ثم احسب Mₐ."
                                    else "Unknown Concentration Mode: Find equivalence volume with 0.50 M NaOH and compute unknown Mₐ!"
                                } else if (isArabic) {
                                    "نقطة التكافؤ (pH = 7.00 عند ${String.format(Locale.US, "%.1f", eqVol)} مل)  ≠  نقطة النهاية (تغير لون الكاشف)"
                                } else {
                                    "Equivalence Point (pH = 7.00 at ${String.format(Locale.US, "%.1f", eqVol)} mL)  vs  Endpoint (Indicator Color Shift)"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )

                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                FilterChip(
                                    selected = !isUnknownChallenge,
                                    onClick = {
                                        isUnknownChallenge = false
                                        unknownCheckFeedback = null
                                        param1 = 0f
                                        simProgress = 0f
                                    },
                                    label = { Text(if (isArabic) "معايرة قياسية" else "Standard HCl", style = MaterialTheme.typography.labelSmall) }
                                )
                                FilterChip(
                                    selected = isUnknownChallenge,
                                    onClick = {
                                        isUnknownChallenge = true
                                        unknownChallengeSeed = (unknownChallengeSeed + 1) % unknownOptions.size
                                        unknownCheckFeedback = null
                                        unknownGuessInput = ""
                                        param1 = 0f
                                        simProgress = 0f
                                    },
                                    label = { Text(if (isArabic) "تركيز مجهول (تحدي)" else "Unknown HCl Mode", style = MaterialTheme.typography.labelSmall) }
                                )
                            }

                            Text(
                                text = if (isArabic) "حجم الحمض Vₐ في الدورق (مل):" else "Analyte Volume Vₐ in Flask (mL):",
                                style = MaterialTheme.typography.labelSmall
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(10.0, 20.0, 25.0, 30.0).forEach { vaOpt ->
                                    FilterChip(
                                        selected = abs(analyteVolumeMl - vaOpt) < 0.1,
                                        onClick = {
                                            analyteVolumeMl = vaOpt
                                            param1 = 0f
                                            simProgress = 0f
                                        },
                                        label = { Text("${vaOpt.toInt()} mL", style = MaterialTheme.typography.labelSmall) }
                                    )
                                }
                            }

                            if (!isUnknownChallenge) {
                                Text(
                                    text = if (isArabic) "تركيز حمض HCl في الدورق:" else "Analyte HCl Concentration in Flask:",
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
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedTextField(
                                        value = unknownGuessInput,
                                        onValueChange = { unknownGuessInput = it },
                                        label = { Text(if (isArabic) "احسب Mₐ (مولارية HCl)" else "Your Mₐ (mol/L)") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f).testTag("titration_unknown_input")
                                    )
                                    Button(
                                        onClick = {
                                            val parsed = unknownGuessInput.trim().toDoubleOrNull()
                                            if (parsed == null) {
                                                onPlayLabSfx(LabSfxType.WARNING_BEEP)
                                                unknownCheckFeedback = false to (if (isArabic) "أدخل رقماً مثل 0.40" else "Enter a valid number e.g. 0.40")
                                            } else if (abs(parsed - effectiveAcidMolarity) <= 0.03) {
                                                onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
                                                unknownCheckFeedback = true to (if (isArabic) "ممتاز! التركيز الدقيق = ${String.format(Locale.US, "%.2f", effectiveAcidMolarity)} M ✓" else "Correct! Exact HCl = ${String.format(Locale.US, "%.2f", effectiveAcidMolarity)} M ✓")
                                            } else {
                                                onPlayLabSfx(LabSfxType.WARNING_BEEP)
                                                unknownCheckFeedback = false to (if (isArabic) "استخدم القانون: Mₐ = (0.50 × V_eq) ÷ ${analyteVolumeMl.toInt()}" else "Try again using Mₐ = (0.50 × V_eq) ÷ ${analyteVolumeMl.toInt()}")
                                            }
                                        },
                                        modifier = Modifier.testTag("titration_check_unknown_btn")
                                    ) {
                                        Text(if (isArabic) "تحقق" else "Check")
                                    }
                                }
                                unknownCheckFeedback?.let { (ok, msg) ->
                                    Text(
                                        text = msg,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (ok) ChemEmerald else ChemAcidRed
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

                    if (isOvershot) {
                        Surface(
                            color = ChemAcidRed.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().border(1.dp, ChemAcidRed.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Default.Warning, contentDescription = null, tint = ChemAcidRed)
                                Text(
                                    text = if (isArabic) "تجاوزت نقطة التكافؤ! يجب تصفير السحاحة والمحاولة بقطرات أبطأ لاجتياز المعايرة."
                                    else "Overshoot detected! Reset the burette and drip +0.1 mL near equivalence to complete accurately.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ChemAcidRed,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                safetyChecked = true
                                param1 = (param1 + dropStepMl).coerceAtMost(40f)
                                simProgress = 1f
                                dropletPulse++
                                val rNow = VirtualLabCatalog20.evaluateReadout(
                                    selectedExperiment, param1, param2Index, 1f, effectiveAcidMolarity, analyteVolumeMl
                                )
                                val overNow = param1 > eqVol + 1.0f
                                onPlayLabSfx(if (overNow) LabSfxType.WARNING_BEEP else LabSfxType.DROP_PLOP)
                                recordCurrentTrial(param1, 1f)
                                persistInquiryState(safe = true, latestReadout = rNow, incrementRun = true)
                                if (!overNow && rNow.challengePassed) onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
                            },
                            modifier = Modifier.weight(1f).testTag("titration_drop_btn")
                        ) {
                            Icon(Icons.Default.WaterDrop, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text(if (isArabic) "+${dropStepMl} مل" else "+${dropStepMl} mL Drop", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = {
                                safetyChecked = true
                                param1 = (param1 + 2.5f).coerceAtMost(40f)
                                simProgress = 1f
                                dropletPulse++
                                val rNow = VirtualLabCatalog20.evaluateReadout(
                                    selectedExperiment, param1, param2Index, 1f, effectiveAcidMolarity, analyteVolumeMl
                                )
                                val overNow = param1 > eqVol + 1.0f
                                onPlayLabSfx(if (overNow) LabSfxType.WARNING_BEEP else LabSfxType.DROP_PLOP)
                                recordCurrentTrial(param1, 1f)
                                persistInquiryState(safe = true, latestReadout = rNow, incrementRun = true)
                                if (!overNow && rNow.challengePassed) onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
                            },
                            modifier = Modifier.weight(1f).testTag("titration_stream_btn")
                        ) {
                            Text(if (isArabic) "+2.5 مل تدفق" else "+2.5 mL Stream", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = {
                                previousAttemptSummary = if (isArabic) {
                                    "المحاولة السابقة: ${trials.size} قياسات • NaOH=${String.format(Locale.US, "%.1f", param1)} مل • pH=${String.format(Locale.US, "%.2f", readout.phValue)}"
                                } else {
                                    "Previous Run Saved: ${trials.size} trials • NaOH=${String.format(Locale.US, "%.1f", param1)} mL • pH=${String.format(Locale.US, "%.2f", readout.phValue)}"
                                }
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
                        if (selectedExperiment.id == "titration_burette") {
                            simProgress = 1f
                            dropletPulse++
                        }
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
                    if (!safetyChecked) {
                        Surface(
                            color = ChemAmber.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (isArabic) "أكّد قواعد السلامة أولاً لتشغيل التجربة:" else "Confirm safety rules to run simulation:",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedButton(onClick = {
                                    safetyChecked = true
                                    persistInquiryState(safe = true)
                                }) {
                                    Text(if (isArabic) "تأكيد السلامة" else "Confirm Safety")
                                }
                            }
                        }
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                onPlayLabSfx(if (selectedExperiment.id in gasExperiments) LabSfxType.GAS_FIZZ else LabSfxType.DROP_PLOP)
                                if (simProgress >= 1f) simProgress = 0f
                                isRunning = true
                            },
                            enabled = safetyChecked,
                            modifier = Modifier.weight(1f).testTag("run_exp_20_btn")
                        ) {
                            Text(if (isArabic) "تشغيل التجربة" else "Run Simulation")
                        }
                        OutlinedButton(
                            onClick = {
                                isRunning = false
                                previousAttemptSummary = if (isArabic) {
                                    "المحاولة السابقة: ${trials.size} قياسات • ${readout.primaryMetricValue} • pH=${String.format(Locale.US, "%.2f", readout.phValue)}"
                                } else {
                                    "Previous Run Saved: ${trials.size} trials • ${readout.primaryMetricValue} • pH=${String.format(Locale.US, "%.2f", readout.phValue)}"
                                }
                                simProgress = 0f
                            },
                            modifier = Modifier.testTag("reset_exp_20_btn")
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

                val canExportReport = trials.isNotEmpty() && conclusionText.isNotBlank() && (!isTitration || !isOvershot)
                if (!canExportReport) {
                    Text(
                        text = if (isArabic) {
                            "لإنشاء التقرير: أكّد السلامة، سجّل قراءة واحدة على الأقل بعد التشغيل، واكتب استنتاجك العلمي."
                        } else {
                            "To unlock report export: confirm safety, log at least 1 trial after running, and write your conclusion."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = ChemAmber
                    )
                }

                Button(
                    onClick = {
                        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                        val trialLog = trials.joinToString("\n") { t ->
                            "#${t.trialNumber} (${t.param1Text}, ${t.param2Text}) -> ${t.primaryText} | pH ${t.phText} | ${t.tempText}"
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
                            hypothesis = predictionText.ifBlank { if (isArabic) "لم يكتب الطالب فرضية بعد." else "No student hypothesis entered yet." },
                            observations = if (isArabic) readout.observationAr else readout.observationEn,
                            results = trialLog,
                            conclusion = conclusionText,
                            analysisQuestions = selectedExperiment.challengeGoalEn
                        )
                        persistInquiryState(latestReadout = readout)
                        onCreateLabReport(draft)
                    },
                    enabled = canExportReport,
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
            onPredictionChange = {
                predictionText = it
                persistInquiryState(pred = it)
            },
            conclusionText = conclusionText,
            onConclusionChange = {
                conclusionText = it
                persistInquiryState(conc = it)
            },
            trials = trials,
            onRecordTrial = { recordCurrentTrial(param1, simProgress) },
            onClearTrials = {
                trials.clear()
                persistInquiryState(trialList = emptyList())
            },
            chartSeries = VirtualLabExtended8.computeChartSeries(
                spec = selectedExperiment,
                param1 = param1,
                param2Index = param2Index,
                acidMolarity = effectiveAcidMolarity,
                trials = trials,
                analyteVolumeMl = analyteVolumeMl
            ),
            onAnswerFeedback = onPlayFeedback,
            canRecordTrial = canRecordTrial,
            safetyChecked = safetyChecked,
            onSafetyCheckedChange = { checked ->
                safetyChecked = checked
                persistInquiryState(safe = checked)
            },
            previousAttemptSummary = previousAttemptSummary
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
    analyteVolumeMl: Double = 25.0,
    hideEquivalenceLine: Boolean = false,
    dropletPulse: Int = 0,
    modifier: Modifier = Modifier
) {
    val stroke = if (isDark) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
    val inf = rememberInfiniteTransition(label = "titration_swirl")
    val swirlPhase by inf.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2200, easing = LinearEasing), RepeatMode.Restart),
        label = "swirl"
    )
    var dropAnimStart by remember { mutableStateOf(false) }
    LaunchedEffect(dropletPulse) {
        if (dropletPulse > 0) {
            dropAnimStart = true
            delay(420L)
            dropAnimStart = false
        }
    }
    val dropYFraction by animateFloatAsState(
        targetValue = if (dropAnimStart) 1f else 0f,
        animationSpec = tween(380),
        label = "drop_fall"
    )
    val stopcockAngle by animateFloatAsState(
        targetValue = if (dropAnimStart) 0f else 90f,
        animationSpec = tween(260),
        label = "stopcock"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val buretteX = w * 0.28f

        // 3D Lab Table Surface
        drawRect(
            brush = Brush.verticalGradient(
                listOf(
                    if (isDark) Color(0xFF132238) else Color(0xFFD5EBF3),
                    if (isDark) Color(0xFF0A1424) else Color(0xFFBBDCE9)
                )
            ),
            topLeft = Offset(0f, h * 0.88f),
            size = Size(w, h * 0.12f)
        )

        // Burette Clamp Stand
        drawLine(stroke.copy(alpha = 0.72f), Offset(buretteX - 50f, h * 0.08f), Offset(buretteX - 50f, h * 0.91f), strokeWidth = 7f)
        drawLine(stroke.copy(alpha = 0.72f), Offset(buretteX - 78f, h * 0.91f), Offset(buretteX + 78f, h * 0.91f), strokeWidth = 7f)
        drawLine(stroke.copy(alpha = 0.72f), Offset(buretteX - 50f, h * 0.24f), Offset(buretteX - 13f, h * 0.24f), strokeWidth = 5f)

        // Burette Tube (0..40 mL scale with 3D cylindrical glass shading & ticks)
        val burTop = h * 0.06f
        val burBot = h * 0.48f
        val burH = burBot - burTop
        val fillFrac = ((40f - addedNaohMl) / 40f).coerceIn(0.05f, 1f)
        val liqTop = burBot - burH * fillFrac
        drawRect(
            brush = Brush.horizontalGradient(
                listOf(Color(0xFF7DD3FC).copy(alpha = 0.90f), Color(0xFFE0F2FE).copy(alpha = 0.95f), Color(0xFF38BDF8).copy(alpha = 0.85f)),
                startX = buretteX - 11f,
                endX = buretteX + 11f
            ),
            topLeft = Offset(buretteX - 11f, liqTop),
            size = Size(22f, burBot - liqTop)
        )
        // Curved glass meniscus highlight at top of NaOH column
        drawOval(
            color = Color.White.copy(alpha = 0.7f),
            topLeft = Offset(buretteX - 10f, liqTop - 2.5f),
            size = Size(20f, 5f)
        )
        // Burette Graduation Tick Marks
        for (t in 0..8) {
            val ty = burTop + (t / 8f) * burH
            val tickLen = if (t % 2 == 0) 9f else 5f
            drawLine(stroke.copy(alpha = 0.75f), Offset(buretteX - 11f, ty), Offset(buretteX - 11f + tickLen, ty), strokeWidth = 1.6f)
        }
        drawRect(stroke, Offset(buretteX - 11f, burTop), Size(22f, burH), style = Stroke(3f))
        // Vertical 3D specular highlight strip
        drawLine(Color.White.copy(alpha = 0.45f), Offset(buretteX - 6f, burTop + 3f), Offset(buretteX - 6f, burBot - 3f), strokeWidth = 2.2f)

        // Rotatable Stopcock Valve
        val eqVol = ((analyteVolumeMl * acidMolarity) / 0.50).toFloat()
        val valveColor = if (abs(addedNaohMl - eqVol) <= 0.65f) Color(0xFF10B981) else Color(0xFF0284C7)
        val valveCenter = Offset(buretteX, burBot + 9f)
        drawCircle(valveColor, radius = 8.5f, center = valveCenter)
        rotate(degrees = stopcockAngle, pivot = valveCenter) {
            drawLine(Color.White, Offset(buretteX - 11f, valveCenter.y), Offset(buretteX + 11f, valveCenter.y), strokeWidth = 3.5f)
        }
        // Drip tip
        drawLine(stroke, Offset(buretteX, burBot + 17f), Offset(buretteX, burBot + 29f), strokeWidth = 3.2f)

        // Animated Falling Droplet
        if (dropAnimStart || addedNaohMl > 0f) {
            val dropStart = burBot + 31f
            val dropEnd = h * 0.69f
            val curDropY = dropStart + (dropEnd - dropStart) * (if (dropAnimStart) dropYFraction else 0.35f)
            if (dropAnimStart) {
                drawCircle(Color(0xFF38BDF8), radius = 4.2f, center = Offset(buretteX, curDropY))
            }
        }

        // Erlenmeyer Flask below burette with 3D liquid shading & meniscus swirl
        val flaskTop = h * 0.60f
        val flaskBot = h * 0.89f
        val wave = sin(swirlPhase) * 2.5f
        val liqPath = Path().apply {
            moveTo(buretteX - 24f, flaskTop + 26f + wave)
            quadraticTo(buretteX, flaskTop + 22f - wave, buretteX + 24f, flaskTop + 26f - wave)
            lineTo(buretteX + 47f, flaskBot - 3f)
            lineTo(buretteX - 47f, flaskBot - 3f)
            close()
        }
        drawPath(
            liqPath,
            Brush.horizontalGradient(
                listOf(liquidColor.copy(alpha = 0.82f), liquidColor.copy(alpha = 0.96f), liquidColor.copy(alpha = 0.72f)),
                startX = buretteX - 47f,
                endX = buretteX + 47f
            )
        )
        val outline = Path().apply {
            moveTo(buretteX - 14f, flaskTop - 8f)
            lineTo(buretteX - 14f, flaskTop + 6f)
            lineTo(buretteX - 49f, flaskBot)
            lineTo(buretteX + 49f, flaskBot)
            lineTo(buretteX + 14f, flaskTop + 6f)
            lineTo(buretteX + 14f, flaskTop - 8f)
        }
        drawPath(outline, stroke, style = Stroke(3.5f))
        // Flask specular glass sheen
        drawLine(Color.White.copy(alpha = 0.45f), Offset(buretteX - 22f, flaskTop + 34f), Offset(buretteX - 36f, flaskBot - 12f), strokeWidth = 2.5f)

        // Right-side Live Titration pH Curve Chart (0..40 mL, pH 0..14)
        val gLeft = w * 0.50f
        val gRight = w * 0.94f
        val gTop = h * 0.14f
        val gBot = h * 0.83f
        drawRect(stroke.copy(alpha = 0.25f), Offset(gLeft, gTop), Size(gRight - gLeft, gBot - gTop), style = Stroke(2f))
        val y7 = gBot - (7f / 14f) * (gBot - gTop)
        drawLine(Color(0xFF10B981).copy(alpha = 0.45f), Offset(gLeft, y7), Offset(gRight, y7), strokeWidth = 2f)

        val eqX = gLeft + (eqVol / 40f).coerceIn(0f, 1f) * (gRight - gLeft)
        if (!hideEquivalenceLine) {
            drawLine(Color(0xFF0284C7).copy(alpha = 0.4f), Offset(eqX, gTop), Offset(eqX, gBot), strokeWidth = 2f)
        }

        val curvePath = Path()
        val steps = (addedNaohMl * 2f).toInt().coerceAtLeast(1)
        for (i in 0..steps) {
            val ml = (i / 2f).coerceAtMost(addedNaohMl)
            val p = VirtualLabCatalog20.titrationPhForNaohAdded(ml, acidMolarity, analyteVolumeMl).toFloat()
            val px = gLeft + (ml / 40f) * (gRight - gLeft)
            val py = gBot - (p / 14f) * (gBot - gTop)
            if (i == 0) curvePath.moveTo(px, py) else curvePath.lineTo(px, py)
        }
        drawPath(curvePath, Color(0xFF6366F1), style = Stroke(4f))

        if (!hideEquivalenceLine) {
            drawCircle(Color(0xFF10B981), radius = 5.5f, center = Offset(eqX, y7))
        }

        val curX = gLeft + (addedNaohMl / 40f).coerceIn(0f, 1f) * (gRight - gLeft)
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

        // 3D-shaded laboratory bench surface
        drawRect(
            brush = Brush.verticalGradient(
                listOf(
                    if (isDark) Color(0xFF132238) else Color(0xFFD5EBF3),
                    if (isDark) Color(0xFF0A1424) else Color(0xFFBBDCE9)
                )
            ),
            topLeft = Offset(0f, h * 0.87f),
            size = Size(w, h * 0.13f)
        )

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
