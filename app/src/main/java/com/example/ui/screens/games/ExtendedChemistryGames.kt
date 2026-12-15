package com.example.ui.screens.games

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.game.GameDifficulty
import com.example.domain.lab.VirtualLabCatalog20
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import java.util.Locale
import kotlin.math.abs

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PeriodicSortingGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class SortChallenge(
        val promptEn: String,
        val promptAr: String,
        val shuffled: List<String>,
        val correctOrder: List<String>,
        val hintEn: String,
        val hintAr: String
    )
    val bank = remember(difficulty) {
        val all = listOf(
            SortChallenge(
                "Order these Period 2 elements from SMALLEST to LARGEST Atomic Number (Z):",
                "رتّب عناصر الدورة الثانية التالية من الأصغر إلى الأكبر في العدد الذري (Z):",
                listOf("O (8)", "Li (3)", "F (9)", "C (6)"),
                listOf("Li (3)", "C (6)", "O (8)", "F (9)"),
                "Period 2 starts with Alkali Metal Li (Z=3) and moves right through C, O, F.",
                "تبدأ الدورة الثانية بالليثيوم Z=3 ثم الكربون 6 فالأكسجين 8 فالفلور 9."
            ),
            SortChallenge(
                "Order by INCREASING Electronegativity (Lowest → Highest):",
                "رتّب تصاعدياً حسب السالبية الكهربائية (من الأقل إلى الأعلى):",
                listOf("F (3.98)", "Na (0.93)", "Cl (3.16)", "C (2.55)"),
                listOf("Na (0.93)", "C (2.55)", "Cl (3.16)", "F (3.98)"),
                "Alkali metals have the lowest electronegativity; Fluorine is the highest element (3.98).",
                "الفلزات القلوية أقل سالبية والفلور هو الأعلى سالبية في الجدول الدوري (3.98)."
            ),
            SortChallenge(
                "Order these Group 17 Halogens from SMALLEST to LARGEST Atomic Radius:",
                "رتّب الهالوجينات التالية من الأصغر إلى الأكبر في نصف القطر الذري:",
                listOf("Br", "F", "I", "Cl"),
                listOf("F", "Cl", "Br", "I"),
                "Moving DOWN a group adds new electron shells, expanding radius: F < Cl < Br < I.",
                "كلما نزلنا لأسفل المجموعة يزداد عدد المدارات فيكبر نصف القطر: F ثم Cl ثم Br ثم I."
            ),
            SortChallenge(
                "Order by INCREASING Valence Electrons (Fewest → Most):",
                "رتّب تصاعدياً حسب عدد إلكترونات التكافؤ (الأقل إلى الأكثر):",
                listOf("Ne (Group 18)", "Mg (Group 2)", "N (Group 15)", "K (Group 1)"),
                listOf("K (Group 1)", "Mg (Group 2)", "N (Group 15)", "Ne (Group 18)"),
                "Valence counts: Group 1 = 1, Group 2 = 2, Group 15 = 5, Group 18 = 8.",
                "إلكترونات التكافؤ: المجموعة الأولى 1، الثانية 2، الخامسة عشرة 5، الثامنة عشرة 8."
            ),
            SortChallenge(
                "Order Period 3 elements from SMALLEST to LARGEST Atomic Radius:",
                "رتّب عناصر الدورة الثالثة من الأصغر إلى الأكبر في نصف القطر الذري:",
                listOf("Na", "Cl", "Mg", "Si"),
                listOf("Cl", "Si", "Mg", "Na"),
                "Across a period left-to-right, Zeff pulls shells inward, so Cl is smallest and Na is largest!",
                "عبر الدورة تزداد قوة جذب النواة فتصغر الذرة يميناً؛ لذا الكلور أصغر والصوديوم أكبر!"
            )
        )
        all.take(when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 5 })
    }

    var idx by remember(difficulty) { mutableIntStateOf(0) }
    val picked = remember(idx, difficulty) { mutableStateListOf<String>() }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    var feedbackMsg by remember(idx, difficulty) { mutableStateOf<String?>(null) }
    val cur = bank[idx]
    val maxScore = bank.size * 30 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "الجولة ${idx + 1}/${bank.size}: ${cur.promptAr}" else "Round ${idx + 1}/${bank.size}: ${cur.promptEn}",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )

        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    if (isArabic) "الترتيب المختار (${picked.size}/${cur.correctOrder.size}):" else "Selected Order (${picked.size}/${cur.correctOrder.size}):",
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = if (picked.isEmpty()) "—" else picked.joinToString("  →  "),
                    style = MaterialTheme.typography.titleSmall,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            cur.shuffled.forEach { item ->
                val alreadyPicked = item in picked
                OutlinedButton(
                    enabled = !alreadyPicked,
                    onClick = { picked.add(item) }
                ) {
                    Text(item, fontFamily = JetBrainsMonoFamily)
                }
            }
        }

        feedbackMsg?.let {
            Surface(color = ChemAmber.copy(alpha = 0.16f), shape = MaterialTheme.shapes.small) {
                Text(it, style = MaterialTheme.typography.bodySmall, color = ChemAmber, modifier = Modifier.padding(10.dp))
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { picked.clear(); feedbackMsg = null }) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(4.dp))
                Text(if (isArabic) "إعادة" else "Clear")
            }
            Button(
                enabled = picked.size == cur.correctOrder.size,
                onClick = {
                    if (picked.toList() == cur.correctOrder) {
                        score += 30 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, maxScore)
                        if (idx < bank.lastIndex) idx++ else onFinishGame(score, maxScore)
                    } else {
                        onPlayFeedback(false)
                        feedbackMsg = if (isArabic) cur.hintAr else cur.hintEn
                        picked.clear()
                    }
                },
                modifier = Modifier.weight(1f)
            ) { Text(if (isArabic) "تحقق من الترتيب" else "Check Order") }
        }
    }
}

@Composable
fun ReactionClassifierGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class ClassItem(val eq: String, val ans: Int, val hintEn: String, val hintAr: String)
    val categoriesEn = listOf("Synthesis (A+B→AB)", "Decomposition (AB→A+B)", "Single Replacement", "Double Replacement", "Combustion (+O₂)")
    val categoriesAr = listOf("اتحاد مباشر", "تفكك حراري/تحلل", "إحلال بسيط", "إحلال مزدوج", "احتراق")
    val bank = remember(difficulty) {
        listOf(
            ClassItem("4Fe + 3O₂ → 2Fe₂O₃", 0, "Two simple reactants combine into a single compound.", "تتحد مادتان لتكوين مركب واحد."),
            ClassItem("2KClO₃ —(Δ)→ 2KCl + 3O₂↑", 1, "A single compound breaks down into simpler products.", "يتفكك مركب واحد إلى ناتجين أبسط."),
            ClassItem("Mg(s) + 2HCl(aq) → MgCl₂ + H₂↑", 2, "Active metal Mg displaces Hydrogen from acid.", "يحل المغنيسيوم النشيط محل الهيدروجين."),
            ClassItem("AgNO₃ + NaCl → AgCl(s)↓ + NaNO₃", 3, "Two ionic solutions swap partners to form a precipitate.", "يتبادل مركبان أيونيان الأيونات ليتكون راسب."),
            ClassItem("C₃H₈ + 5O₂ → 3CO₂ + 4H₂O + Heat", 4, "Hydrocarbon reacts rapidly with O₂ releasing CO₂ + H₂O.", "يتفاعل هيدروكربون مع الأكسجين منتجاً CO₂ وماء وحرارة."),
            ClassItem("CaCO₃(s) —(Δ)→ CaO(s) + CO₂(g)", 1, "Heating splits limestone into CaO and CO₂ gas.", "ينفصل مركب واحد بالحرارة إلى أكسيد الكالسيوم وغاز CO₂.")
        ).take(when (difficulty) { GameDifficulty.EASY -> 4; GameDifficulty.MEDIUM -> 5; GameDifficulty.HARD -> 6 })
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    var wrongHint by remember(idx, difficulty) { mutableStateOf<String?>(null) }
    val cur = bank[idx]
    val maxScore = bank.size * 25 * difficulty.multiplier
    val opts = if (isArabic) categoriesAr else categoriesEn

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "المعادلة ${idx + 1}/${bank.size}: صنّف نوع التفاعل" else "Equation ${idx + 1}/${bank.size}: Classify This Reaction",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = cur.eq,
                style = MaterialTheme.typography.titleLarge,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(16.dp)
            )
        }
        wrongHint?.let {
            Surface(color = ChemAmber.copy(alpha = 0.16f), shape = MaterialTheme.shapes.small) {
                Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = ChemAmber, modifier = Modifier.size(16.dp))
                    Text(it, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        opts.forEachIndexed { oIdx, label ->
            OutlinedButton(
                onClick = {
                    if (oIdx == cur.ans) {
                        score += 25 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, maxScore)
                        if (idx < bank.lastIndex) idx++ else onFinishGame(score, maxScore)
                    } else {
                        onPlayFeedback(false)
                        wrongHint = if (isArabic) cur.hintAr else cur.hintEn
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(label) }
        }
    }
}

@Composable
fun TitrationEndpointGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    val molarities = remember(difficulty) {
        when (difficulty) {
            GameDifficulty.EASY -> listOf(0.50, 0.25)
            GameDifficulty.MEDIUM -> listOf(0.50, 0.25, 0.75)
            GameDifficulty.HARD -> listOf(0.30, 0.50, 0.75)
        }
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    var addedMl by remember(idx, difficulty) { mutableFloatStateOf(0f) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    var msg by remember(idx, difficulty) { mutableStateOf<String?>(null) }

    val ma = molarities[idx]
    val eqVol = ((25.0 * ma) / 0.50).toFloat()
    val ph = VirtualLabCatalog20.titrationPhForNaohAdded(addedMl, ma)
    val liqColor = when {
        ph < 8.0 -> Color(0xFFE0F2FE)
        abs(addedMl - eqVol) <= 0.6f || ph in 8.0..10.2 -> Color(0xFFF9A8D4) // Pale Pink target!
        else -> Color(0xFFDB2777) // Magenta overshoot
    }
    val maxScore = molarities.size * 40 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "التحدي ${idx + 1}/${molarities.size}: 25.0 مل من HCl بتركيز ${String.format(Locale.US, "%.2f", ma)} M"
            else "Flask ${idx + 1}/${molarities.size}: 25.0 mL of ${String.format(Locale.US, "%.2f", ma)} M HCl",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        Text(
            if (isArabic) "احسب حجم التكافؤ (0.50 M NaOH) وتوقف عند اللون الوردي الفاتح (±0.6 مل)!"
            else "Calculate equivalence mL of 0.50 M NaOH and hit Pale Pink (±0.6 mL) without overshooting!",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Canvas(modifier = Modifier.size(92.dp)) {
                    drawRoundRect(liqColor, Offset(16f, 28f), Size(size.width - 32f, size.height - 36f), CornerRadius(14f, 14f))
                    drawRoundRect(Color(0xFF334155), Offset(16f, 16f), Size(size.width - 32f, size.height - 24f), CornerRadius(14f, 14f), style = Stroke(3.5f))
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${if (isArabic) "الحجم المضاف" else "NaOH Added"}: ${String.format(Locale.US, "%.1f", addedMl)} mL", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                    Text("Flask pH: ${String.format(Locale.US, "%.2f", ph)}", fontFamily = JetBrainsMonoFamily, color = MaterialTheme.colorScheme.primary)
                    Text(
                        if (ph < 8.0) (if (isArabic) "شفاف (حمضي)" else "Colorless (Acidic)")
                        else if (abs(addedMl - eqVol) <= 0.6f) (if (isArabic) "وردي فاتح مثالي!" else "Pale Pink Endpoint!")
                        else (if (isArabic) "فوشيا غامق (تجاوز!)" else "Deep Magenta (Overshoot!)"),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (abs(addedMl - eqVol) <= 0.6f) ChemEmerald else MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(2.5f, 0.5f, 0.1f).forEach { step ->
                OutlinedButton(
                    onClick = { addedMl = (addedMl + step).coerceAtMost(40f) },
                    modifier = Modifier.weight(1f)
                ) { Text("+$step") }
            }
            OutlinedButton(onClick = { addedMl = 0f; msg = null }) {
                Icon(Icons.Default.Refresh, contentDescription = "Reset")
            }
        }

        msg?.let {
            Surface(color = ChemAmber.copy(alpha = 0.16f), shape = MaterialTheme.shapes.small) {
                Text(it, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
            }
        }

        Button(
            onClick = {
                val err = abs(addedMl - eqVol)
                if (err <= 0.6f) {
                    val pts = (if (err <= 0.25f) 40 else 30) * difficulty.multiplier
                    score += pts
                    onPlayFeedback(true)
                    onScoreProgress(score, maxScore)
                    if (idx < molarities.lastIndex) idx++ else onFinishGame(score, maxScore)
                } else {
                    onPlayFeedback(false)
                    msg = if (isArabic) {
                        "تحتاج V_eq = (25 × $ma) / 0.50 = ${String.format(Locale.US, "%.1f", eqVol)} مل. صفّر السحاحة واقترب ببطء!"
                    } else {
                        "Target V_eq = (25 × $ma) / 0.50 = ${String.format(Locale.US, "%.1f", eqVol)} mL. Reset and sneak up with +0.1 mL!"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.WaterDrop, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.size(6.dp))
            Text(if (isArabic) "تثبيت نقطة التكافؤ" else "Lock Titration Endpoint")
        }
    }
}

@Composable
fun LimitingReactantFactoryGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class FactoryChallenge(
        val eq: String,
        val feedEn: String,
        val feedAr: String,
        val optionsEn: List<String>,
        val optionsAr: List<String>,
        val ansIdx: Int,
        val hintEn: String,
        val hintAr: String
    )
    val bank = remember(difficulty) {
        listOf(
            FactoryChallenge(
                "2H₂ + O₂ → 2H₂O",
                "Feed: 4.0 mol H₂  +  1.5 mol O₂",
                "المتفاعلات: 4.0 مول H₂  +  1.5 مول O₂",
                listOf("O₂ is limiting → 3.0 mol H₂O", "H₂ is limiting → 4.0 mol H₂O", "Equal → 5.5 mol H₂O"),
                listOf("O₂ هو المحدد ← 3.0 مول H₂O", "H₂ هو المحدد ← 4.0 مول H₂O", "متكافئ ← 5.5 مول H₂O"),
                0,
                "4.0 mol H₂ needs 2.0 mol O₂, but only 1.5 mol O₂ is present → O₂ limits yield to 3.0 mol H₂O.",
                "4.0 مول H₂ تحتاج 2.0 مول O₂ لكن الموجود 1.5 فقط، لذا O₂ هو المحدد والناتج 3.0 مول ماء."
            ),
            FactoryChallenge(
                "N₂ + 3H₂ → 2NH₃",
                "Feed: 2.0 mol N₂  +  3.0 mol H₂",
                "المتفاعلات: 2.0 مول N₂  +  3.0 مول H₂",
                listOf("H₂ is limiting → 2.0 mol NH₃", "N₂ is limiting → 4.0 mol NH₃", "H₂ is limiting → 6.0 mol NH₃"),
                listOf("H₂ هو المحدد ← 2.0 مول NH₃", "N₂ هو المحدد ← 4.0 مول NH₃", "H₂ هو المحدد ← 6.0 مول NH₃"),
                0,
                "Each 1 mol N₂ needs 3 mol H₂. With 3.0 mol H₂, only 1.0 mol N₂ reacts → 2.0 mol NH₃!",
                "كل 1 مول N₂ يحتاج 3 مول H₂، إذن 3.0 مول H₂ يستهلك أولاً ويعطي 2.0 مول NH₃."
            ),
            FactoryChallenge(
                "Mg + 2HCl → MgCl₂ + H₂",
                "Feed: 1.0 mol Mg  +  1.0 mol HCl",
                "المتفاعلات: 1.0 مول Mg  +  1.0 مول HCl",
                listOf("HCl is limiting → 0.5 mol H₂", "Mg is limiting → 1.0 mol H₂", "Mg is limiting → 2.0 mol H₂"),
                listOf("HCl هو المحدد ← 0.5 مول H₂", "Mg هو المحدد ← 1.0 مول H₂", "Mg هو المحدد ← 2.0 مول H₂"),
                0,
                "1 mol Mg needs 2 mol HCl; with only 1.0 mol HCl, HCl runs out first making 0.5 mol H₂.",
                "1 مول Mg يتطلب 2 مول HCl، لذا ينفد HCl أولاً وينتج 0.5 مول H₂."
            ),
            FactoryChallenge(
                "CH₄ + 2O₂ → CO₂ + 2H₂O",
                "Feed: 1.5 mol CH₄  +  4.0 mol O₂",
                "المتفاعلات: 1.5 مول CH₄  +  4.0 مول O₂",
                listOf("CH₄ is limiting → 1.5 mol CO₂", "O₂ is limiting → 2.0 mol CO₂", "O₂ is limiting → 4.0 mol CO₂"),
                listOf("CH₄ هو المحدد ← 1.5 مول CO₂", "O₂ هو المحدد ← 2.0 مول CO₂", "O₂ هو المحدد ← 4.0 مول CO₂"),
                0,
                "1.5 mol CH₄ only needs 3.0 mol O₂ (4.0 mol O₂ is excess!), yielding 1.5 mol CO₂.",
                "1.5 مول CH₄ تحتاج 3.0 مول O₂ فقط (يتبقى 1.0 مول فائض O₂)، لذا CH₄ محدد."
            )
        ).take(when (difficulty) { GameDifficulty.EASY -> 2; GameDifficulty.MEDIUM -> 3; GameDifficulty.HARD -> 4 })
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    var hint by remember(idx, difficulty) { mutableStateOf<String?>(null) }
    val cur = bank[idx]
    val maxScore = bank.size * 35 * difficulty.multiplier
    val opts = if (isArabic) cur.optionsAr else cur.optionsEn

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "مصنع ${idx + 1}/${bank.size}: حدد المتفاعل المحدد والناتج" else "Reactor ${idx + 1}/${bank.size}: Limiting Reactant & Yield",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(cur.eq, style = MaterialTheme.typography.titleMedium, fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(if (isArabic) cur.feedAr else cur.feedEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            }
        }
        hint?.let {
            Surface(color = ChemAmber.copy(alpha = 0.16f), shape = MaterialTheme.shapes.small) {
                Text(it, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
            }
        }
        opts.forEachIndexed { oIdx, label ->
            Button(
                onClick = {
                    if (oIdx == cur.ansIdx) {
                        score += 35 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, maxScore)
                        if (idx < bank.lastIndex) idx++ else onFinishGame(score, maxScore)
                    } else {
                        onPlayFeedback(false)
                        hint = if (isArabic) cur.hintAr else cur.hintEn
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(6.dp))
                Text(label)
            }
        }
    }
}
