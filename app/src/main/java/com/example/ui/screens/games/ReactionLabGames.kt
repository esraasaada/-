package com.example.ui.screens.games

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.game.GameCityCatalog
import com.example.domain.game.GameDifficulty
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.JetBrainsMonoFamily

@Composable
fun EquationRaceGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    val puzzles = remember(difficulty) {
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        GameCityCatalog.balancingPuzzles.take(count)
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    val puzzle = puzzles[idx]
    val rCoeffs = remember(idx, difficulty) { mutableStateListOf(*Array(puzzle.reactants.size) { 1 }) }
    val pCoeffs = remember(idx, difficulty) { mutableStateListOf(*Array(puzzle.products.size) { 1 }) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    var showHint by remember(idx, difficulty) { mutableStateOf(false) }
    val maxScore = puzzles.size * 25 * difficulty.multiplier

    val equationString = buildString {
        puzzle.reactants.forEachIndexed { i, f ->
            if (i > 0) append(" + ")
            append("${rCoeffs[i]} $f")
        }
        append("  →  ")
        puzzle.products.forEachIndexed { i, f ->
            if (i > 0) append(" + ")
            append("${pCoeffs[i]} $f")
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            if (isArabic) "المعادلة ${idx + 1}/${puzzles.size}: اضبط المعاملات للوزن"
            else "Equation ${idx + 1}/${puzzles.size}: Balance Coefficients",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = equationString,
                style = MaterialTheme.typography.titleLarge,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(16.dp)
            )
        }

        Text(if (isArabic) "المتفاعلات:" else "Reactants:", style = MaterialTheme.typography.labelLarge)
        puzzle.reactants.forEachIndexed { i, formula ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(formula, style = MaterialTheme.typography.titleMedium, fontFamily = JetBrainsMonoFamily)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedButton(onClick = { if (rCoeffs[i] > 1) rCoeffs[i]-- }) { Text("-") }
                    Text("${rCoeffs[i]}", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                    Button(onClick = { if (rCoeffs[i] < 6) rCoeffs[i]++ }) { Text("+") }
                }
            }
        }

        Text(if (isArabic) "النواتج:" else "Products:", style = MaterialTheme.typography.labelLarge)
        puzzle.products.forEachIndexed { i, formula ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(formula, style = MaterialTheme.typography.titleMedium, fontFamily = JetBrainsMonoFamily)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedButton(onClick = { if (pCoeffs[i] > 1) pCoeffs[i]-- }) { Text("-") }
                    Text("${pCoeffs[i]}", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                    Button(onClick = { if (pCoeffs[i] < 6) pCoeffs[i]++ }) { Text("+") }
                }
            }
        }

        if (showHint) {
            Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                Text(if (isArabic) puzzle.hintAr else puzzle.hintEn, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { showHint = true }) { Text(if (isArabic) "تلميح" else "Hint") }
            Button(
                onClick = {
                    val exact = rCoeffs.toList() == puzzle.answerReactants && pCoeffs.toList() == puzzle.answerProducts
                    if (exact) {
                        score += 25 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, maxScore)
                        if (idx < puzzles.lastIndex) idx++ else onFinishGame(score, maxScore)
                    } else onPlayFeedback(false)
                },
                modifier = Modifier.weight(1f)
            ) { Text(if (isArabic) "تحقق من الوزن" else "Verify Balance") }
        }
    }
}

@Composable
fun ReactionScenarioGameView(
    gameId: String,
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class ScenarioQ(val qEn: String, val qAr: String, val optsEn: List<String>, val optsAr: List<String>, val ans: Int)
    val bank = remember(gameId, difficulty) {
        val full = when (gameId) {
            "reaction_detective" -> listOf(
                ScenarioQ("2Mg + O₂ → 2MgO forms one white oxide from two reactants. Type?", "2Mg + O₂ → 2MgO تكوّن ناتجاً واحداً من مادتين. النوع؟", listOf("Synthesis", "Decomposition", "Double Replacement", "Combustion only"), listOf("اتحاد", "تفكك", "إحلال مزدوج", "تبخر"), 0),
                ScenarioQ("2H₂O₂ → 2H₂O + O₂ splits one compound using MnO₂ catalyst. Type?", "تفكك فوق أكسيد الهيدروجين إلى ماء وأكسجين هو:", listOf("Synthesis", "Decomposition", "Single Replacement", "Neutralization"), listOf("اتحاد", "تفكك", "إحلال بسيط", "تعادل"), 1),
                ScenarioQ("Zn(s) + CuSO₄(aq) → ZnSO₄(aq) + Cu(s) is:", "Zn + CuSO₄ → ZnSO₄ + Cu يمثل:", listOf("Single Replacement", "Decomposition", "Combustion", "Physical melting"), listOf("إحلال بسيط", "تفكك", "احتراق", "انصهار فيزيائي"), 0),
                ScenarioQ("Pb(NO₃)₂ + 2KI → PbI₂(s)↓ + 2KNO₃ swaps two ions forming yellow solid:", "تكوّن راسب أصفر عند تبادل الأيونات:", listOf("Synthesis", "Double Replacement", "Nuclear decay", "Evaporation"), listOf("اتحاد", "إحلال مزدوج", "انحلال إشعاعي", "تبخر"), 1),
                ScenarioQ("CH₄ + 2O₂ → CO₂ + 2H₂O releasing heat & light is:", "تفاعل الميثان مع الأكسجين مطلقاً CO₂ وماء وحرارة:", listOf("Combustion", "Decomposition", "Dissolving", "Sublimation"), listOf("احتراق", "تفكك", "ذوبان", "تسامٍ"), 0),
                ScenarioQ("Color change + gas bubbles + ΔT drop in Vinegar + NaHCO₃ prove:", "تغيّر اللون والفقاعات وانخفاض الحرارة يثبت حدوث:", listOf("Chemical reaction", "Simple filtering", "Magnetism", "Melting only"), listOf("تفاعل كيميائي", "ترشيح", "مغناطيسية", "انصهار فقط"), 0)
            )
            "acid_base_challenge" -> listOf(
                ScenarioQ("Vinegar (acetic acid, pH ~2.5) turns Red Cabbage Indicator:", "يحوّل الخل الحمضي كاشف الملفوف الأحمر إلى:", listOf("Red / Pink", "Emerald Green", "Pale Yellow", "Black"), listOf("أحمر / وردي", "أخضر زمردي", "أصفر باهت", "أسود"), 0),
                ScenarioQ("Baking soda solution (pH ~8.5) is classified as:", "محلول بيكربونات الصوديوم (pH ~8.5) يصنف كـ:", listOf("Strong Acid", "Weak Base", "Neutral Salt", "Nonmetal gas"), listOf("حمض قوي", "قاعدة ضعيفة", "متعادل", "غاز خامل"), 1),
                ScenarioQ("Which ion do Arrhenius ACIDS release in water?", "أي أيون تطلقه الأحماض في الماء؟", listOf("H⁺ / H₃O⁺", "OH⁻", "Na⁺", "Cl₂"), listOf("H⁺ / H₃O⁺", "OH⁻", "Na⁺", "Cl₂"), 0),
                ScenarioQ("Phenolphthalein at titration equivalence endpoint turns:", "يتحول الفينولفثالين عند نقطة التكافؤ في المعايرة إلى:", listOf("Persistent Pale Pink", "Charcoal", "Brick Orange", "Ice Blue"), listOf("وردي فاتح ثابت", "فحمي", "برتقالي طوبي", "أزرق ثلجي"), 0),
                ScenarioQ("pH = 3 vs pH = 5: how many times more acidic is pH = 3?", "كم مرة تزيد حموضة pH=3 عن pH=5؟", listOf("2×", "10×", "100×", "1000×"), listOf("2×", "10×", "100×", "1000×"), 2),
                ScenarioQ("Neutralization product of HCl + NaOH is:", "ناتج تعادل HCl + NaOH هو:", listOf("NaCl + H₂O", "Na₂O + H₂", "Cl₂ + H₂O", "CH₄ + Na"), listOf("NaCl + H₂O", "Na₂O + H₂", "Cl₂ + H₂O", "CH₄ + Na"), 0)
            )
            "lab_safety_game" -> listOf(
                ScenarioQ("Before pouring dilute HCl acid into a flask, your #1 PPE rule is:", "قبل سكب حمض مخفف في الدورق، القاعدة الذهبية للسلامة هي:", listOf("Wear Safety Goggles & Lab Coat", "Taste a drop", "Cap flask with cork", "Run across lab"), listOf("ارتداء نظارات السلامة والمعطف", "تذوق قطرة", "إغلاق الدورق بقوة", "الركض بالمختبر"), 0),
                ScenarioQ("When diluting concentrated acid with water, ALWAYS:", "عند تخفيف حمض مركز بالماء يجب دائماً:", listOf("Pour Acid slowly into Water", "Pour Water into concentrated Acid", "Heat over open flame", "Shake violently sealed"), listOf("صب الحمض ببطء في الماء", "صب الماء فوق الحمض المركز", "التسخين على اللهب", "الرج بإحكام"), 0),
                ScenarioQ("If a beaker accidentally breaks on the lab bench:", "إذا انكسر كأس زجاجي بالخطأ على الطاولة:", listOf("Alert teacher & sweep with brush/pan", "Pick shards bare-handed", "Hide under notebook", "Pour vinegar on floor"), listOf("أبلغ المعلم واجمعه بالفرشاة والجاروف", "التقطه بيديك", "أخفه", "اسكب خلّاً فوقه"), 0),
                ScenarioQ("During an endothermic reaction producing CO₂ gas, the flask should be:", "أثناء تفاعل ينتج غاز CO₂ داخل الدورق يجب:", listOf("Covered only with an elastic balloon/vented", "Tightly welded shut", "Held near face", "Frozen in liquid nitrogen"), listOf("استخدام بالون مرن أو فتحة تهوية", "إغلاقه بغطاء صلب", "تقريبه للوجه", "تجميده"), 0),
                ScenarioQ("To detect an odor safely in the chemistry lab:", "لشم رائحة مادة كيميائية بأمان في المختبر:", listOf("Waft gently with your hand", "Inhale deeply over flask", "Heat it first", "Pour into sink"), listOf("التهوية بلطف باليد نحو الأنف", "الاستنشاق المباشر", "تسخينها أولاً", "سكبها بالمغسلة"), 0),
                ScenarioQ("Where should heavy metal PbI₂ waste be placed?", "أين نتخلص من رواسب أملاح الرصاص PbI₂؟", listOf("Labeled chemical waste container", "Drinking sink", "Classroom trash", "Pocket"), listOf("حاوية النفايات الكيميائية المخصصة", "مغسلة الشرب", "سلة الصف", "الجيب"), 0)
            )
            else -> listOf(
                ScenarioQ("Calculate Molar Mass of Water H₂O (H=1, O=16):", "احسب الكتلة المولية للماء H₂O (H=1, O=16):", listOf("17 g/mol", "18 g/mol", "20 g/mol", "34 g/mol"), listOf("17 جم/مول", "18 جم/مول", "20 جم/مول", "34 جم/مول"), 1),
                ScenarioQ("How many moles are in 44.0 g of CO₂ (M = 44.0 g/mol)?", "كم مولاً في 44.0 جم من CO₂ (M = 44 جم/مول)؟", listOf("0.5 mol", "1.0 mol", "2.0 mol", "44 mol"), listOf("0.5 مول", "1.0 مول", "2.0 مول", "44 مول"), 1),
                ScenarioQ("Molar Mass of CaCO₃ (Ca=40, C=12, O=16):", "الكتلة المولية لكربونات الكالسيوم CaCO₃:", listOf("68 g/mol", "84 g/mol", "100 g/mol", "112 g/mol"), listOf("68 جم/مول", "84 جم/مول", "100 جم/مول", "112 جم/مول"), 2),
                ScenarioQ("In 2H₂ + O₂ → 2H₂O, mixing 4 mol H₂ with 1 mol O₂ yields:", "في 2H₂ + O₂ → 2H₂O، خلط 4 مول H₂ مع 1 مول O₂ ينتج:", listOf("4 mol H₂O", "2 mol H₂O (O₂ is limiting)", "6 mol H₂O", "0 mol H₂O"), listOf("4 مول ماء", "2 مول ماء (الأكسجين محدد)", "6 مول ماء", "صفر"), 1),
                ScenarioQ("Volume of 2.0 moles of ideal gas at STP (22.4 L/mol):", "حجم 2.0 مول من غاز مثالي عند STP:", listOf("11.2 L", "22.4 L", "44.8 L", "67.2 L"), listOf("11.2 L", "22.4 L", "44.8 L", "67.2 L"), 2),
                ScenarioQ("Dilute 50 mL of 4.0 M HCl to 200 mL. Find M₂:", "خفف 50 مل من 4.0 M إلى 200 مل. احسب التركيز النهائي:", listOf("0.5 M", "1.0 M", "2.0 M", "8.0 M"), listOf("0.5 M", "1.0 M", "2.0 M", "8.0 M"), 1)
            )
        }
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        full.take(count)
    }
    var idx by remember(gameId, difficulty) { mutableIntStateOf(0) }
    var score by remember(gameId, difficulty) { mutableIntStateOf(0) }
    val cur = bank[idx]
    val opts = if (isArabic) cur.optsAr else cur.optsEn
    val maxScore = bank.size * 25 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "التحدي ${idx + 1}/${bank.size}: ${cur.qAr}" else "Challenge ${idx + 1}/${bank.size}: ${cur.qEn}",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        opts.forEachIndexed { oIdx, label ->
            OutlinedButton(
                onClick = {
                    val ok = oIdx == cur.ans
                    if (ok) score += 25 * difficulty.multiplier
                    onPlayFeedback(ok)
                    onScoreProgress(score, maxScore)
                    if (idx < bank.lastIndex) idx++ else onFinishGame(score, maxScore)
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(label) }
        }
    }
}
