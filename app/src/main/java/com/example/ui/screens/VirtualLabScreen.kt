package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.NoteAdd
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.LabSfxType
import com.example.data.local.LabReportEntity
import com.example.data.local.VirtualLabProgressEntity
import com.example.domain.model.InvestigationCatalog
import com.example.ui.ChemUiState
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.components.DragAndDropLabBench
import com.example.ui.components.InteractiveMoleculeCard
import com.example.ui.components.LabDraggableTool
import com.example.ui.components.LabEquipmentTrayCanvas
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.min
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VirtualLabScreen(
    state: ChemUiState,
    strings: AppStrings,
    initialExperimentId: String? = null,
    onUpdateLab: (String, (VirtualLabProgressEntity) -> VirtualLabProgressEntity) -> Unit,
    onCreateLabReport: (LabReportEntity) -> Unit,
    onSpeakText: (String) -> Unit,
    onPlayFeedback: (Boolean) -> Unit,
    onPlayLabSfx: (LabSfxType) -> Unit = {},
    onPlayArabicIntro: () -> Unit = {},
    onStopAudio: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
    }
    val isArabic = state.settings.language.isRtl
    val isDark = state.settings.isDarkMode
    var show20LabWorkbench by remember(initialExperimentId) {
        mutableStateOf(initialExperimentId != null && initialExperimentId !in listOf("vinegar_baking_soda", "indicators_dissolving"))
    }
    var selected20Experiment by remember(initialExperimentId) {
        mutableStateOf(
            com.example.domain.lab.VirtualLabCatalog20.byId[initialExperimentId]
                ?: com.example.domain.lab.VirtualLabCatalog20.experiments[2] // Default highlight: Titration Burette!
        )
    }
    var selectedSimIndex by remember { mutableIntStateOf(if (initialExperimentId == "indicators_dissolving") 1 else 0) }
    val activeLabId = if (selectedSimIndex == 0) "vinegar_baking_soda" else "indicators_dissolving"
    val lab = if (selectedSimIndex == 0) state.vinegarLab else state.indicatorLab
    val spec = remember(activeLabId) { InvestigationCatalog.specFor(activeLabId) }

    var activeStage by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }
    var showLabConfetti by remember { mutableStateOf(false) }
    // Always start each live run from 0 unless currently stepping; never invent simulated readings before running
    var simProgress by remember(activeLabId) { mutableFloatStateOf(0f) }

    val stageTitles = listOf(
        strings.tabPurpose,      // 0: Question & Objective
        strings.tabPrediction,   // 1: Student Prediction
        strings.tabMaterials,    // 2: Plan Investigation
        strings.tabSafety,       // 3: Safety Check
        strings.tabSteps,        // 4: Conduct Simulation
        strings.tabObservations, // 5: Record Evidence
        strings.tabResults,      // 6: Analyze Results
        strings.tabConclusion    // 7: Conclusion & Reflect
    )

    // Real scientific parameter calculations for active simulation display
    val molesVinegar = (lab.paramA / 1000.0) * 0.83
    val molesSoda = lab.paramB / 84.0
    val limitingMoles = min(molesVinegar, molesSoda)
    val maxCo2Ml = (limitingMoles * 24400.0).roundToInt().coerceAtLeast(180)
    val targetTempDrop = (limitingMoles * 32.0).coerceIn(1.2, 4.2)
    val targetFinalPh = (2.5 + (molesSoda / (molesVinegar + 0.01)) * 3.8).coerceIn(3.4, 7.2)
    val sim2Mode = lab.paramB.coerceIn(0, 3)

    val currentTemp = if (selectedSimIndex == 0) 22.0 - (targetTempDrop * simProgress) else 22.5
    val currentPh = if (selectedSimIndex == 0) {
        2.5 + ((targetFinalPh - 2.5) * simProgress)
    } else {
        when (sim2Mode) {
            0 -> 7.0 - (4.5 * simProgress)
            1 -> 7.0
            2 -> 7.0 + (2.3 * simProgress)
            else -> 7.0
        }
    }
    val currentCo2 = if (selectedSimIndex == 0) (maxCo2Ml * simProgress).roundToInt() else 0

    fun primaryMetricLabel(): String = if (selectedSimIndex == 0) {
        "$currentCo2 mL"
    } else {
        when (sim2Mode) {
            0 -> if (isArabic) "أحمر (حمضي)" else "Red (Acid)"
            1 -> if (isArabic) "بنفسجي (متعادل)" else "Violet (Neutral)"
            2 -> if (isArabic) "تركواز (قاعدي)" else "Teal (Base)"
            else -> if (isArabic) "ذوبان ${(simProgress * 100).roundToInt()}%" else "${(simProgress * 100).roundToInt()}% Dissolved"
        }
    }

    LaunchedEffect(isRunning, isPaused, activeLabId) {
        if (isRunning && !isPaused) {
            while (simProgress < 1f && isRunning && !isPaused) {
                delay(65)
                simProgress = (simProgress + 0.02f).coerceAtMost(1f)
            }
            if (simProgress >= 1f && isRunning) {
                isRunning = false
                if (state.settings.confettiEnabled) showLabConfetti = true
                val tempOut = "${"%.1f".format(currentTemp)}°C"
                val phOut = "%.2f".format(currentPh)
                val primOut = primaryMetricLabel()
                onUpdateLab(activeLabId) {
                    it.copy(
                        reactionRunCount = it.reactionRunCount + 1,
                        completedStepsMask = it.completedStepsMask or (1 shl 4),
                        lastMeasuredTemp = tempOut,
                        lastMeasuredPh = phOut,
                        lastMeasuredPrimary = primOut
                    )
                }
                onPlayLabSfx(if (selectedSimIndex == 0) LabSfxType.GAS_FIZZ else LabSfxType.DROP_PLOP)
                onPlayLabSfx(LabSfxType.SUCCESS_CHIME)
            }
        }
    }

    LaunchedEffect(showLabConfetti) {
        if (showLabConfetti) {
            delay(2200L)
            showLabConfetti = false
        }
    }

    val cardBorder = MaterialTheme.colorScheme.outline.copy(alpha = if (isDark) 0.4f else 0.55f)
    val bannerImg = when {
        show20LabWorkbench && selected20Experiment.id == "titration_burette" -> R.drawable.img_lab_titration_3d
        show20LabWorkbench -> R.drawable.img_hijab_student_3d
        selectedSimIndex == 0 -> R.drawable.img_lab_reaction_scene_1796293220984
        else -> R.drawable.img_lab_indicators_light_1796294247396
    }
    val bannerDesc = when {
        show20LabWorkbench && selected20Experiment.id == "titration_burette" ->
            if (isArabic) "معايرة بالسحاحة بمشاركة المعلم والطالب والطالبة المحجبة بنظارات السلامة" else "3D burette titration scene with teacher and students wearing safety goggles"
        show20LabWorkbench ->
            if (isArabic) "طالبة صف عاشر ترتدي المعطف المخبري ونظارات السلامة في المختبر" else "Grade 10 student wearing lab coat and safety goggles in the chemistry laboratory"
        selectedSimIndex == 0 ->
            if (isArabic) "تجربة الخل وبيكربونات الصوديوم مع دورق وبالون ومقياس حرارة" else "Vinegar and baking soda lab scene with flask, balloon, and thermometer"
        else ->
            if (isArabic) "تجربة كواشف الأحماض والقواعد وذوبان بلورات الملح في الكؤوس" else "Acid-base indicator test tubes, dropper, and dissolving NaCl crystals lab scene"
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Experiment-specific Banner + Honest Simulation Disclaimer
            Box(modifier = Modifier.fillMaxWidth().height(114.dp)) {
                Image(
                    painter = painterResource(id = bannerImg),
                    contentDescription = bannerDesc,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF0A243E).copy(alpha = 0.22f), Color(0xFF0A223D).copy(alpha = 0.88f))
                            )
                        )
                        .padding(14.dp),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.labTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                            Text(strings.simulationDisclaimer, style = MaterialTheme.typography.labelSmall, color = Color(0xFFFFD57A))
                        }
                        if (isArabic) {
                            Spacer(Modifier.size(8.dp))
                            OutlinedButton(
                                onClick = onPlayArabicIntro,
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.72f)),
                                modifier = Modifier.testTag("lab_intro_audio_btn")
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "استمع للمقدمة",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.size(6.dp))
                                Text("استمع للمقدمة", maxLines = 1)
                            }
                        }
                    }
                }
            }

            // Top Workbench Switcher: 28 Interactive Labs vs 8-Stage Full Inquiry Investigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = !show20LabWorkbench,
                    onClick = { show20LabWorkbench = false },
                    label = { Text(if (isArabic) "الاستقصاء الكامل (8 مراحل)" else "8-Stage Inquiry Lab", maxLines = 1) },
                    modifier = Modifier.weight(1f).testTag("lab_mode_inquiry_btn")
                )
                FilterChip(
                    selected = show20LabWorkbench,
                    onClick = { show20LabWorkbench = true },
                    label = { Text(if (isArabic) "28 تجربة + المعايرة بالسحاحة" else "28 Labs + Titration", maxLines = 1) },
                    modifier = Modifier.weight(1f).testTag("lab_mode_20_btn")
                )
            }

            if (show20LabWorkbench) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    VirtualLab20Workbench(
                        selectedExperiment = selected20Experiment,
                        savedProgress = state.virtualLabs.find { it.id == selected20Experiment.id },
                        isArabic = isArabic,
                        isDark = isDark,
                        studentName = state.activeStudent?.name ?: state.settings.studentName,
                        onSelectExperiment = { selected20Experiment = it },
                        onSpeakText = onSpeakText,
                        onUpdateLabProgress = onUpdateLab,
                        onCreateLabReport = onCreateLabReport,
                        onPlayFeedback = onPlayFeedback,
                        onPlayLabSfx = onPlayLabSfx
                    )
                }
            } else {
            // Investigation Selector (2 complete Grade 10 experiments)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedSimIndex == 0,
                    onClick = {
                        selectedSimIndex = 0
                        isRunning = false
                        isPaused = false
                    },
                    label = { Text(strings.labSim1Title, maxLines = 1) },
                    modifier = Modifier.weight(1f).testTag("sim_select_1")
                )
                FilterChip(
                    selected = selectedSimIndex == 1,
                    onClick = {
                        selectedSimIndex = 1
                        isRunning = false
                        isPaused = false
                    },
                    label = { Text(strings.labSim2Title, maxLines = 1) },
                    modifier = Modifier.weight(1f).testTag("sim_select_2")
                )
            }

            // 8-Stage Student-Planned Investigation Stepper
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                stageTitles.forEachIndexed { idx, label ->
                    val visited = (lab.completedStepsMask and (1 shl idx)) != 0
                    FilterChip(
                        selected = activeStage == idx,
                        onClick = {
                            activeStage = idx
                            onUpdateLab(activeLabId) { it.copy(completedStepsMask = it.completedStepsMask or (1 shl idx)) }
                        },
                        label = { Text("${idx + 1}. $label") },
                        leadingIcon = if (visited) {
                            { Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ChemEmerald, modifier = Modifier.size(16.dp)) }
                        } else null,
                        modifier = Modifier.testTag("lab_tab_$idx")
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (activeStage) {
                    // Stage 1: Question and Objective
                    0 -> {
                        val question = if (isArabic) spec.questionAr else spec.questionEn
                        var objText by remember(lab.studentObjective, activeLabId) { mutableStateOf(lab.studentObjective) }
                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text(if (isArabic) "سؤال الاستقصاء العلمي" else "Investigation Question", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    IconButton(onClick = { onSpeakText(question) }) {
                                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = strings.listenLesson)
                                    }
                                }
                                Text(question, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                                OutlinedTextField(
                                    value = objText,
                                    onValueChange = {
                                        objText = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(studentObjective = it, completedStepsMask = cur.completedStepsMask or (1 shl 0)) }
                                    },
                                    label = { Text(if (isArabic) "اكتب هدفك من التجربة بكلماتك الخاصة" else "State the investigation objective in your own words") },
                                    placeholder = { Text(if (isArabic) "مثال: أهدف إلى اختبار كيف يؤثر..." else "Example: To investigate how changing... affects...") },
                                    minLines = 3,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_objective_input")
                                )
                            }
                        }
                    }

                    // Stage 2: Student Prediction + Why
                    1 -> {
                        var predText by remember(lab.studentPrediction, activeLabId) { mutableStateOf(lab.studentPrediction) }
                        var reasonText by remember(lab.predictionReasoning, activeLabId) { mutableStateOf(lab.predictionReasoning) }
                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(strings.tabPrediction, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (isArabic) "توقّع ما سيحدث أثناء التجربة، ثم فسّر السبب العلمي لتوقعك." else "Write what you expect to happen during the experiment, then explain WHY scientifically.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                OutlinedTextField(
                                    value = predText,
                                    onValueChange = {
                                        predText = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(studentPrediction = it, completedStepsMask = cur.completedStepsMask or (1 shl 1)) }
                                    },
                                    label = { Text(if (isArabic) "توقعي للنتيجة" else "My Prediction") },
                                    minLines = 2,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_prediction_input")
                                )
                                OutlinedTextField(
                                    value = reasonText,
                                    onValueChange = {
                                        reasonText = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(predictionReasoning = it, completedStepsMask = cur.completedStepsMask or (1 shl 1)) }
                                    },
                                    label = { Text(if (isArabic) "لماذا أتوقع هذه النتيجة؟" else "Why do I expect this result?") },
                                    minLines = 2,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_reason_input")
                                )
                            }
                        }
                    }

                    // Stage 3: Plan the Investigation (Materials + Variables + Ordered Steps + Constructive Feedback)
                    2 -> {
                        val selectedMats = remember(lab.selectedMaterials) {
                            lab.selectedMaterials.split("|").filter { it.isNotBlank() }.toSet()
                        }
                        val chosenSteps = remember(lab.selectedStepsOrder) {
                            lab.selectedStepsOrder.split("|").filter { it.isNotBlank() }
                        }
                        val planFeedback = remember(lab, activeLabId, isArabic) {
                            InvestigationCatalog.evaluatePlanQuality(activeLabId, lab, isArabic)
                        }

                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(if (isArabic) "1) اختر الأدوات والمواد المناسبة" else "1) Choose Materials & Equipment", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                LabEquipmentTrayCanvas(
                                    bakingSodaGrams = lab.paramB,
                                    tempCelsius = currentTemp,
                                    isDarkMode = isDark,
                                    modifier = Modifier.fillMaxWidth().height(90.dp).clip(RoundedCornerShape(12.dp)).background(if (isDark) Color(0xFF070E1F) else Color(0xFFE7F6F9))
                                )
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    spec.materials.forEach { mat ->
                                        val picked = mat.id in selectedMats
                                        FilterChip(
                                            selected = picked,
                                            onClick = {
                                                val next = if (picked) selectedMats - mat.id else selectedMats + mat.id
                                                onUpdateLab(activeLabId) { cur ->
                                                    cur.copy(selectedMaterials = next.joinToString("|"), completedStepsMask = cur.completedStepsMask or (1 shl 2))
                                                }
                                            },
                                            label = { Text(if (isArabic) mat.nameAr else mat.nameEn) },
                                            modifier = Modifier.testTag("mat_${mat.id}")
                                        )
                                    }
                                }

                                Text(if (isArabic) "2) حدد متغيرات التجربة" else "2) Identify Your Variables", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                VariableSelectorGroup(
                                    heading = if (isArabic) "المتغير المستقل (ما أغيّره):" else "Independent Variable (What I change):",
                                    options = if (isArabic) spec.independentOptionsAr else spec.independentOptionsEn,
                                    selected = lab.independentVar,
                                    onSelect = { chosen ->
                                        onUpdateLab(activeLabId) { cur -> cur.copy(independentVar = chosen, completedStepsMask = cur.completedStepsMask or (1 shl 2)) }
                                    }
                                )
                                VariableSelectorGroup(
                                    heading = if (isArabic) "المتغير التابع (ما أقيسه):" else "Dependent Variable (What I measure):",
                                    options = if (isArabic) spec.dependentOptionsAr else spec.dependentOptionsEn,
                                    selected = lab.dependentVar,
                                    onSelect = { chosen ->
                                        onUpdateLab(activeLabId) { cur -> cur.copy(dependentVar = chosen, completedStepsMask = cur.completedStepsMask or (1 shl 2)) }
                                    }
                                )
                                VariableSelectorGroup(
                                    heading = if (isArabic) "المتغيرات الثابتة (ما أُبقيه ثابتاً):" else "Controlled Variables (What I keep constant):",
                                    options = if (isArabic) spec.controlledOptionsAr else spec.controlledOptionsEn,
                                    selected = lab.controlledVar,
                                    onSelect = { chosen ->
                                        onUpdateLab(activeLabId) { cur -> cur.copy(controlledVar = chosen, completedStepsMask = cur.completedStepsMask or (1 shl 2)) }
                                    }
                                )

                                Text(if (isArabic) "3) اختر ورتّب خطوات خطتك" else "3) Select & Order Your Procedure Steps", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    spec.stepOptions.forEach { st ->
                                        val isIn = st.id in chosenSteps
                                        FilterChip(
                                            selected = isIn,
                                            onClick = {
                                                val next = if (isIn) chosenSteps - st.id else chosenSteps + st.id
                                                onUpdateLab(activeLabId) { cur ->
                                                    cur.copy(selectedStepsOrder = next.joinToString("|"), completedStepsMask = cur.completedStepsMask or (1 shl 2))
                                                }
                                            },
                                            label = { Text(if (isArabic) st.labelAr else st.labelEn) }
                                        )
                                    }
                                }
                                if (chosenSteps.isNotEmpty()) {
                                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        chosenSteps.forEachIndexed { idx, stepId ->
                                            val obj = spec.stepOptions.find { it.id == stepId } ?: return@forEachIndexed
                                            Surface(
                                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                                shape = RoundedCornerShape(10.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text("${idx + 1}. ${if (isArabic) obj.labelAr else obj.labelEn}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                                    Row {
                                                        IconButton(
                                                            enabled = idx > 0,
                                                            onClick = {
                                                                val mutable = chosenSteps.toMutableList()
                                                                mutable[idx] = mutable[idx - 1].also { mutable[idx - 1] = mutable[idx] }
                                                                onUpdateLab(activeLabId) { cur -> cur.copy(selectedStepsOrder = mutable.joinToString("|")) }
                                                            }
                                                        ) { Icon(Icons.Default.ArrowUpward, contentDescription = "Up", modifier = Modifier.size(16.dp)) }
                                                        IconButton(
                                                            enabled = idx < chosenSteps.lastIndex,
                                                            onClick = {
                                                                val mutable = chosenSteps.toMutableList()
                                                                mutable[idx] = mutable[idx + 1].also { mutable[idx + 1] = mutable[idx] }
                                                                onUpdateLab(activeLabId) { cur -> cur.copy(selectedStepsOrder = mutable.joinToString("|")) }
                                                            }
                                                        ) { Icon(Icons.Default.ArrowDownward, contentDescription = "Down", modifier = Modifier.size(16.dp)) }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        ConstructiveFeedbackCard(
                            title = if (isArabic) "تقييم بنّاء لخطة الاستقصاء" else "Constructive Plan Feedback",
                            feedback = planFeedback
                        )
                    }

                    // Stage 4: Safety Check
                    3 -> Card(
                        modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Default.HealthAndSafety, contentDescription = null, tint = ChemEmerald)
                                Text(strings.tabSafety, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            val safetyBody = if (isArabic) {
                                "1. ارتدِ نظارات السلامة والمعطف المخبري دائماً في المختبر الحقيقي.\n2. لا تغلق فوهة الدورق بسدادة صلبة عند تصاعد غاز CO₂.\n3. لا تلمس أو تتذوق أي محلول أو مادة كيميائية.\n4. تنبيه مهم: هذه المحاكاة الرقمية للتعلّم والتخطيط فقط ولا تُعد بديلاً عن العمل المخبري الحقيقي تحت إشراف المعلم."
                            } else {
                                "1. Always wear safety goggles and a lab coat in a real laboratory.\n2. Never seal a gas-producing flask with a rigid stopper.\n3. Never taste or touch reagents.\n4. Important Notice: This virtual lab is a learning simulation only and is never a substitute for supervised real laboratory work."
                            }
                            Text(safetyBody, style = MaterialTheme.typography.bodyLarge)
                            Button(
                                onClick = {
                                    onUpdateLab(activeLabId) {
                                        it.copy(safetyAcknowledged = true, completedStepsMask = it.completedStepsMask or (1 shl 3))
                                    }
                                    onPlayFeedback(true)
                                },
                                modifier = Modifier.fillMaxWidth().testTag("lab_ack_safety_btn")
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null)
                                Spacer(Modifier.size(8.dp))
                                Text(if (lab.safetyAcknowledged) (if (isArabic) "تم تأكيد الجاهزية والسلامة ✓" else "Safety & Readiness Confirmed ✓") else strings.safetyAcknowledgeBtn)
                            }
                        }
                    }

                    // Stage 5: Conduct the Simulation
                    4 -> {
                        if (!lab.safetyAcknowledged) {
                            Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = ChemAmber.copy(alpha = 0.16f))) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text(strings.safetyRequiredBanner, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Button(
                                        onClick = {
                                            onUpdateLab(activeLabId) {
                                                it.copy(safetyAcknowledged = true, completedStepsMask = it.completedStepsMask or (1 shl 3))
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth().testTag("lab_gate_ack_btn")
                                    ) {
                                        Text(strings.safetyAcknowledgeBtn)
                                    }
                                }
                            }
                        } else {
                            // Student's own planned steps execution strip
                            val plannedList = remember(lab.selectedStepsOrder) {
                                lab.selectedStepsOrder.split("|").filter { it.isNotBlank() }
                            }
                            if (plannedList.isNotEmpty()) {
                                Card(
                                    modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                                    shape = MaterialTheme.shapes.medium,
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f))
                                ) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(if (isArabic) "تنفيذ خطواتك المخططة" else "Your Planned Investigation Steps", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                        plannedList.forEachIndexed { idx, sId ->
                                            val stepDef = spec.stepOptions.find { it.id == sId }
                                            if (stepDef != null) {
                                                val done = idx < lab.plannedStepProgress
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .clickable {
                                                            onUpdateLab(activeLabId) { cur ->
                                                                cur.copy(plannedStepProgress = idx + 1)
                                                            }
                                                        }
                                                        .padding(vertical = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.CheckCircle,
                                                        contentDescription = null,
                                                        tint = if (done) ChemEmerald else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                    Text("${idx + 1}. ${if (isArabic) stepDef.labelAr else stepDef.labelEn}", style = MaterialTheme.typography.bodySmall)
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Card(
                                modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.large),
                                shape = MaterialTheme.shapes.large,
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Text(if (selectedSimIndex == 0) strings.labSim1Title else strings.labSim2Title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                        IconButton(onClick = {
                                            onSpeakText(if (isArabic) "اضبط المتغيرات ثم شغّل المحاكاة خطوة بخطوة وسجل القياسات الفعلية." else "Select your experimental quantities, run the simulation step by step, and record your live measurements.")
                                        }) { Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = strings.listenLesson) }
                                    }

                                    var stageDropMsg by remember(activeLabId) { mutableStateOf<String?>(null) }
                                    val inquiryTools = remember(selectedSimIndex, isArabic) {
                                        if (selectedSimIndex == 0) {
                                            listOf(
                                                LabDraggableTool("add_vinegar", "+50 mL Vinegar", "+50 مل خل", "CH₃COOH", Icons.Default.WaterDrop, ChemAcidRed),
                                                LabDraggableTool("add_soda", "+5 g NaHCO₃", "+5 جم بيكربونات", "Scoop", Icons.Default.Science, Color(0xFF0284C7)),
                                                LabDraggableTool("seal_run", "Attach Balloon & Mix", "ثبّت البالون واخلط", "Start ▶", Icons.Default.PlayArrow, ChemEmerald)
                                            )
                                        } else {
                                            listOf(
                                                LabDraggableTool("drop_acid", "Acid Dropper", "قطارة الخل", "pH 2.5", Icons.Default.WaterDrop, ChemAcidRed),
                                                LabDraggableTool("drop_water", "Pure Water", "ماء نقي", "pH 7.0", Icons.Default.WaterDrop, Color(0xFF8B5CF6)),
                                                LabDraggableTool("drop_base", "Base Dropper", "قطارة القاعدة", "pH 9.3", Icons.Default.Science, ChemEmerald),
                                                LabDraggableTool("drop_nacl", "Add NaCl Crystal", "بلورة ملح NaCl", "Dissolve", Icons.Default.Science, Color(0xFF0284C7))
                                            )
                                        }
                                    }

                                    val simStageBg = if (isDark) Color(0xFF070E1F) else Color(0xFFE7F6F9)
                                    DragAndDropLabBench(
                                        tools = inquiryTools,
                                        isArabic = isArabic,
                                        lastDropFeedback = stageDropMsg,
                                        onToolDropped = { tool ->
                                            onPlayFeedback(true)
                                            when (tool.id) {
                                                "add_vinegar" -> {
                                                    val nextMl = if (lab.paramA >= 150) 50 else (lab.paramA + 50).coerceAtMost(150)
                                                    onUpdateLab(activeLabId) { it.copy(paramA = nextMl) }
                                                    stageDropMsg = if (isArabic) "تم ضبط حجم الخل: $nextMl مل" else "Vinegar poured: $nextMl mL"
                                                }
                                                "add_soda" -> {
                                                    val nextG = if (lab.paramB >= 15) 5 else (lab.paramB + 5).coerceAtMost(15)
                                                    onUpdateLab(activeLabId) { it.copy(paramB = nextG) }
                                                    stageDropMsg = if (isArabic) "أُضيفت كربونات الصوديوم: $nextG جم" else "Added $nextG g NaHCO₃"
                                                }
                                                "seal_run" -> {
                                                    if (simProgress >= 1f) simProgress = 0f
                                                    isRunning = true
                                                    isPaused = false
                                                    stageDropMsg = if (isArabic) "بدأ التفاعل وتصاعد غاز CO₂!" else "Balloon sealed — reaction started!"
                                                }
                                                "drop_acid", "drop_water", "drop_base", "drop_nacl" -> {
                                                    val mode = when (tool.id) {
                                                        "drop_acid" -> 0
                                                        "drop_water" -> 1
                                                        "drop_base" -> 2
                                                        else -> 3
                                                    }
                                                    simProgress = 0f
                                                    onUpdateLab(activeLabId) { it.copy(paramB = mode) }
                                                    isRunning = true
                                                    isPaused = false
                                                    stageDropMsg = if (isArabic) "تمت إضافة ${tool.labelAr}" else "Applied ${tool.labelEn}"
                                                }
                                            }
                                        }
                                    ) {
                                        if (selectedSimIndex == 0) {
                                            FlaskSimulationCanvas(
                                                reactionProgress = simProgress,
                                                isReacting = isRunning && !isPaused,
                                                vinegarMl = lab.paramA,
                                                bakingSodaGrams = lab.paramB,
                                                tempCelsius = currentTemp,
                                                isDarkMode = isDark,
                                                modifier = Modifier.fillMaxWidth().height(230.dp).background(simStageBg)
                                            )
                                        } else {
                                            IndicatorDissolvingCanvas(
                                                mode = sim2Mode,
                                                progress = simProgress,
                                                isRunning = isRunning && !isPaused,
                                                isDarkMode = isDark,
                                                modifier = Modifier.fillMaxWidth().height(230.dp).background(simStageBg)
                                            )
                                        }
                                    }

                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        TelemetryChip(Modifier.weight(1f), "Temp", "${"%.1f".format(currentTemp)}°C", MaterialTheme.colorScheme.tertiary)
                                        TelemetryChip(Modifier.weight(1f), "pH", "%.2f".format(currentPh), if (currentPh < 5.5) ChemAcidRed else ChemEmerald)
                                        TelemetryChip(
                                            Modifier.weight(1f),
                                            if (selectedSimIndex == 0) "CO₂" else "Observation",
                                            primaryMetricLabel(),
                                            MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    LinearProgressIndicator(progress = { simProgress }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50.dp)))

                                    if (selectedSimIndex == 0) {
                                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            listOf(50, 100, 150).forEach { ml ->
                                                FilterChip(selected = lab.paramA == ml, onClick = { if (!isRunning) onUpdateLab(activeLabId) { it.copy(paramA = ml) } }, label = { Text("$ml mL Vinegar") })
                                            }
                                        }
                                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            listOf(5, 10, 15).forEach { g ->
                                                FilterChip(selected = lab.paramB == g, onClick = { if (!isRunning) onUpdateLab(activeLabId) { it.copy(paramB = g) } }, label = { Text("$g g NaHCO₃") })
                                            }
                                        }
                                    } else {
                                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            listOf(
                                                0 to (if (isArabic) "قطارة خل (حمض)" else "Dropper: Vinegar"),
                                                1 to (if (isArabic) "ماء نقي" else "Pure Water"),
                                                2 to (if (isArabic) "قطارة بيكربونات (قاعدة)" else "Dropper: Baking Soda"),
                                                3 to (if (isArabic) "إذابة ملح NaCl" else "Dissolve NaCl Salt")
                                            ).forEach { (m, lbl) ->
                                                FilterChip(selected = sim2Mode == m, onClick = {
                                                    isRunning = false
                                                    isPaused = false
                                                    simProgress = 0f
                                                    onUpdateLab(activeLabId) { it.copy(paramB = m) }
                                                }, label = { Text(lbl) })
                                            }
                                        }
                                    }

                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Button(
                                            onClick = {
                                                if (!isRunning) {
                                                    if (simProgress >= 1f) simProgress = 0f
                                                    isRunning = true
                                                    isPaused = false
                                                } else {
                                                    isPaused = !isPaused
                                                }
                                            },
                                            modifier = Modifier.weight(1f).testTag("lab_play_pause_btn")
                                        ) {
                                            Icon(if (isRunning && !isPaused) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.size(4.dp))
                                            Text(if (isRunning && !isPaused) strings.pauseSim else if (isPaused) strings.resumeSim else (if (isArabic) "تشغيل" else "Start"), maxLines = 1)
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                isRunning = false
                                                isPaused = false
                                                simProgress = (simProgress + 0.25f).coerceAtMost(1f)
                                                val tempOut = "${"%.1f".format(currentTemp)}°C"
                                                val phOut = "%.2f".format(currentPh)
                                                val primOut = primaryMetricLabel()
                                                onUpdateLab(activeLabId) {
                                                    val done = simProgress >= 1f
                                                    it.copy(
                                                        plannedStepProgress = (it.plannedStepProgress + 1).coerceAtMost(5),
                                                        lastMeasuredTemp = tempOut,
                                                        lastMeasuredPh = phOut,
                                                        lastMeasuredPrimary = primOut,
                                                        reactionRunCount = if (done) it.reactionRunCount + 1 else it.reactionRunCount,
                                                        completedStepsMask = it.completedStepsMask or (1 shl 4)
                                                    )
                                                }
                                            },
                                            modifier = Modifier.testTag("lab_next_step_btn")
                                        ) {
                                            Icon(Icons.Default.SkipNext, contentDescription = strings.nextStepSim, modifier = Modifier.size(18.dp))
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                isRunning = false
                                                isPaused = false
                                                simProgress = 0f
                                            },
                                            modifier = Modifier.testTag("lab_restart_btn")
                                        ) {
                                            Icon(Icons.Default.Refresh, contentDescription = strings.restartSim, modifier = Modifier.size(18.dp))
                                        }
                                    }

                                    val canRecordStage5 = lab.safetyAcknowledged && simProgress >= 0.25f
                                    if (!canRecordStage5) {
                                        Text(
                                            text = if (isArabic) "شغّل المحاكاة أولاً (25% على الأقل) لتسجيل قراءات حقيقية." else "Run the simulation first (at least 25%) before recording measurements.",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = ChemAmber
                                        )
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            val stamp = SimpleDateFormat("HH:mm:ss", Locale.US).format(Date())
                                            val tempOut = "${"%.1f".format(currentTemp)}°C"
                                            val phOut = "%.2f".format(currentPh)
                                            val primOut = primaryMetricLabel()
                                            val snap = "[$stamp] Progress=${(simProgress * 100).roundToInt()}% | Temp=$tempOut | pH=$phOut | $primOut"
                                            onUpdateLab(activeLabId) { cur ->
                                                val updatedRec = if (cur.recordedMeasurements.isBlank()) snap else "${cur.recordedMeasurements}\n$snap"
                                                cur.copy(
                                                    recordedMeasurements = updatedRec,
                                                    lastMeasuredTemp = tempOut,
                                                    lastMeasuredPh = phOut,
                                                    lastMeasuredPrimary = primOut,
                                                    completedStepsMask = cur.completedStepsMask or (1 shl 5)
                                                )
                                            }
                                        },
                                        enabled = canRecordStage5,
                                        modifier = Modifier.fillMaxWidth().testTag("lab_record_obs_btn")
                                    ) {
                                        Icon(Icons.Default.NoteAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.size(6.dp))
                                        Text(strings.recordObservationBtn)
                                    }
                                }
                            }

                            InteractiveMoleculeCard(strings = strings, isArabic = isArabic, isDarkMode = isDark)
                        }
                    }

                    // Stage 6: Record Evidence (Student observations & real captured measurements)
                    5 -> {
                        var notes by remember(lab.observationNotes, activeLabId) { mutableStateOf(lab.observationNotes) }
                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(strings.tabObservations, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f), shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(if (isArabic) "القياسات المسجلة من المحاكاة:" else "Measurements Captured from Simulation:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                        Text(
                                            text = lab.recordedMeasurements.ifBlank {
                                                if (isArabic) "لم تسجل أي قياسات بعد — شغّل المحاكاة في المرحلة 5 واضغط تسجيل قياس."
                                                else "No measurements captured yet — run the simulation in Stage 5 and tap Record Observation."
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            fontFamily = JetBrainsMonoFamily
                                        )
                                    }
                                }
                                OutlinedTextField(
                                    value = notes,
                                    onValueChange = {
                                        notes = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(observationNotes = it, completedStepsMask = cur.completedStepsMask or (1 shl 5)) }
                                    },
                                    label = { Text(if (isArabic) "ملاحظاتك النوعية (الفقاعات، اللون، الذوبان، الحرارة)" else "Your Qualitative Observations (bubbles, color, dissolving, temp)") },
                                    minLines = 4,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_observations_input")
                                )
                            }
                        }
                    }

                    // Stage 7: Analyze Results (Compare vs. Prediction + Evidence Support + Constructive Feedback)
                    6 -> {
                        var explanationInput by remember(lab.evidenceExplanation, activeLabId) { mutableStateOf(lab.evidenceExplanation) }
                        val evFeedback = remember(lab, isArabic) {
                            InvestigationCatalog.evaluateEvidenceQuality(lab, isArabic)
                        }
                        val compChoices = if (isArabic) {
                            listOf("تتطابق النتائج مع توقعي", "تتطابق جزئياً مع توقعي", "تختلف النتائج عن توقعي")
                        } else {
                            listOf("Results match my prediction", "Results partially match", "Results differ from prediction")
                        }

                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(strings.tabResults, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f), shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = if (isArabic) "توقعك السابق: ${lab.studentPrediction.ifBlank { "لم يُكتب بعد" }}" else "Your Initial Prediction: ${lab.studentPrediction.ifBlank { "Not entered yet" }}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        Text(
                                            text = if (lab.lastMeasuredPh.isNotBlank()) {
                                                if (isArabic) "آخر قياس معروض في المحاكاة: الحرارة ${lab.lastMeasuredTemp} • pH ${lab.lastMeasuredPh} • ${lab.lastMeasuredPrimary}"
                                                else "Last Displayed Simulation Run: Temp ${lab.lastMeasuredTemp} • pH ${lab.lastMeasuredPh} • ${lab.lastMeasuredPrimary}"
                                            } else {
                                                if (isArabic) "لم يتم تشغيل المحاكاة بالكامل بعد لعرض قياسات فعلية." else "Simulation has not been run yet — no measured outcomes displayed."
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }

                                compChoices.forEach { ch ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(8.dp))
                                            .clickable {
                                                onUpdateLab(activeLabId) { cur -> cur.copy(predictionComparison = ch, completedStepsMask = cur.completedStepsMask or (1 shl 6)) }
                                            }
                                            .padding(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(selected = lab.predictionComparison == ch, onClick = {
                                            onUpdateLab(activeLabId) { cur -> cur.copy(predictionComparison = ch, completedStepsMask = cur.completedStepsMask or (1 shl 6)) }
                                        })
                                        Text(ch, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }

                                OutlinedTextField(
                                    value = explanationInput,
                                    onValueChange = {
                                        explanationInput = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(evidenceExplanation = it, completedStepsMask = cur.completedStepsMask or (1 shl 6)) }
                                    },
                                    label = { Text(if (isArabic) "فسّر نتائجك مدعومة بالأدلة من ملاحظاتك" else "Explain your results supported by evidence from your observations") },
                                    minLines = 3,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_analysis_input")
                                )
                            }
                        }

                        val conceptNote = if (selectedSimIndex == 0) {
                            if (isArabic) "المفهوم العلمي: CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑ (تفاعل ماص للحرارة يخفض درجة الحرارة)."
                            else "Scientific Reference: CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑ (endothermic reaction absorbs thermal energy)."
                        } else {
                            if (isArabic) "المفهوم العلمي: تتغير أصباغ الكاشف عكسياً حسب H⁺/OH⁻، وتذيب جزيئات الماء القطبية أيونات Na⁺ و Cl⁻."
                            else "Scientific Reference: Indicator pigments respond reversibly to H⁺/OH⁻, and polar water dissolves Na⁺/Cl⁻ crystal ions."
                        }
                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Science, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.size(8.dp))
                                Text(conceptNote, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                IconButton(onClick = { onSpeakText(conceptNote) }) {
                                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = strings.listenLesson)
                                }
                            }
                        }

                        ConstructiveFeedbackCard(
                            title = if (isArabic) "تقييم جودة الأدلة والتحليل" else "Evidence & Analysis Feedback",
                            feedback = evFeedback
                        )
                    }

                    // Stage 8: Conclusion, Reflection & Honest Student-Work Report Export
                    7 -> {
                        var conclusionInput by remember(lab.studentConclusion, activeLabId) { mutableStateOf(lab.studentConclusion) }
                        var errorInput by remember(lab.errorOrImprovement, activeLabId) { mutableStateOf(lab.errorOrImprovement) }
                        Card(
                            modifier = Modifier.border(1.dp, cardBorder, MaterialTheme.shapes.medium),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(strings.tabConclusion, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                OutlinedTextField(
                                    value = conclusionInput,
                                    onValueChange = {
                                        conclusionInput = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(studentConclusion = it, completedStepsMask = cur.completedStepsMask or (1 shl 7)) }
                                    },
                                    label = { Text(if (isArabic) "اكتب استنتاجك النهائي من التجربة" else "Write your final scientific conclusion") },
                                    minLines = 3,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_conclusion_input")
                                )
                                OutlinedTextField(
                                    value = errorInput,
                                    onValueChange = {
                                        errorInput = it
                                        onUpdateLab(activeLabId) { cur -> cur.copy(errorOrImprovement = it, completedStepsMask = cur.completedStepsMask or (1 shl 7)) }
                                    },
                                    label = { Text(if (isArabic) "اذكر مصدر خطأ محتمل أو تحسيناً للتجربة" else "Identify one possible source of error or improvement") },
                                    minLines = 2,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_reflection_input")
                                )

                                val canGenerateInquiryReport = lab.recordedMeasurements.isNotBlank() && lab.studentConclusion.isNotBlank()
                                if (!canGenerateInquiryReport) {
                                    Text(
                                        text = if (isArabic) {
                                            "لتصدير التقرير: سجّل قياساً فعلياً في المرحلة 5 واكتب استنتاجك في الأعلى."
                                        } else {
                                            "To export your lab report: record a real simulation trial in Stage 5 and write your conclusion above."
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ChemAmber
                                    )
                                }

                                Button(
                                    onClick = {
                                        val selectedMatNames = lab.selectedMaterials.split("|")
                                            .filter { it.isNotBlank() }
                                            .mapNotNull { id -> spec.materials.find { it.id == id } }
                                            .joinToString("\n") { "• ${if (isArabic) it.nameAr else it.nameEn}" }
                                        val plannedStepNames = lab.selectedStepsOrder.split("|")
                                            .filter { it.isNotBlank() }
                                            .mapNotNull { id -> spec.stepOptions.find { it.id == id } }
                                            .mapIndexed { i, st -> "${i + 1}. ${if (isArabic) st.labelAr else st.labelEn}" }
                                            .joinToString("\n")

                                        val actualResultsText = buildString {
                                            if (lab.recordedMeasurements.isNotBlank()) {
                                                append(lab.recordedMeasurements)
                                            } else if (lab.lastMeasuredPh.isNotBlank()) {
                                                append("Temp: ${lab.lastMeasuredTemp}, pH: ${lab.lastMeasuredPh}, ${lab.lastMeasuredPrimary}")
                                            }
                                            if (lab.predictionComparison.isNotBlank()) {
                                                if (isNotEmpty()) append("\n")
                                                append("Prediction Comparison: ${lab.predictionComparison}")
                                            }
                                            if (lab.evidenceExplanation.isNotBlank()) {
                                                if (isNotEmpty()) append("\n")
                                                append("Analysis: ${lab.evidenceExplanation}")
                                            }
                                        }

                                        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                                        onUpdateLab(activeLabId) {
                                            it.copy(
                                                completedStepsMask = it.completedStepsMask or (1 shl 7),
                                                isCompleted = true
                                            )
                                        }
                                        onCreateLabReport(
                                            LabReportEntity(
                                                title = if (isArabic) spec.titleAr else spec.titleEn,
                                                studentName = state.settings.studentName,
                                                gradeSection = "Grade 10",
                                                dateText = today,
                                                unitName = "Unit 4: Acids, Bases & Salts",
                                                experimentName = if (isArabic) spec.titleAr else spec.titleEn,
                                                purpose = lab.studentObjective.ifBlank { if (isArabic) spec.questionAr else spec.questionEn },
                                                materials = selectedMatNames.ifBlank { if (isArabic) "لم يحدد الطالب المواد بعد" else "No materials selected by student yet." },
                                                safety = if (lab.safetyAcknowledged) {
                                                    if (isArabic) "أكد الطالب مراجعة قواعد السلامة. محاكاة تعليمية فقط."
                                                    else "Student confirmed safety review. Virtual simulation only — not a substitute for supervised real lab work."
                                                } else {
                                                    if (isArabic) "لم يؤكد الطالب السلامة بعد." else "Safety check not yet confirmed by student."
                                                },
                                                procedure = buildString {
                                                    if (plannedStepNames.isNotBlank()) append(plannedStepNames)
                                                    if (lab.independentVar.isNotBlank() || lab.dependentVar.isNotBlank() || lab.controlledVar.isNotBlank()) {
                                                        if (isNotEmpty()) append("\n\n")
                                                        append("Independent: ${lab.independentVar.ifBlank { "-" }}\n")
                                                        append("Dependent: ${lab.dependentVar.ifBlank { "-" }}\n")
                                                        append("Controlled: ${lab.controlledVar.ifBlank { "-" }}")
                                                    }
                                                }.ifBlank { if (isArabic) "لم تُحدد خطوات الخطة بعد." else "Student plan steps not yet selected." },
                                                hypothesis = buildString {
                                                    if (lab.studentPrediction.isNotBlank()) append(lab.studentPrediction)
                                                    if (lab.predictionReasoning.isNotBlank()) {
                                                        if (isNotEmpty()) append("\nReasoning: ")
                                                        append(lab.predictionReasoning)
                                                    }
                                                }.ifBlank { if (isArabic) "لم يُكتب توقع الطالب بعد." else "No student prediction entered yet." },
                                                observations = lab.observationNotes.ifBlank { if (isArabic) "لم يسجل الطالب ملاحظات بعد." else "No observations recorded by student yet." },
                                                results = actualResultsText.ifBlank { if (isArabic) "لم تُسجل قياسات محاكاة بعد." else "No simulation measurements recorded yet." },
                                                conclusion = lab.studentConclusion,
                                                analysisQuestions = lab.errorOrImprovement.ifBlank { if (isArabic) "لم تُذكر مصادر الخطأ أو التحسينات بعد." else "No source of error or improvement entered yet." }
                                            )
                                        )
                                    },
                                    enabled = canGenerateInquiryReport,
                                    modifier = Modifier.fillMaxWidth().testTag("lab_generate_report_btn")
                                ) {
                                    Icon(Icons.Default.Description, contentDescription = null)
                                    Spacer(Modifier.size(8.dp))
                                    Text(strings.generateReportFromLab)
                                }
                            }
                        }
                    }
                }
            }
            }
        }

        CelebrationConfettiOverlay(
            visible = showLabConfetti && state.settings.confettiEnabled && state.settings.animationsEnabled
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VariableSelectorGroup(
    heading: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(heading, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            options.forEach { opt ->
                FilterChip(
                    selected = selected == opt,
                    onClick = { onSelect(opt) },
                    label = { Text(opt, style = MaterialTheme.typography.labelSmall) }
                )
            }
        }
    }
}
