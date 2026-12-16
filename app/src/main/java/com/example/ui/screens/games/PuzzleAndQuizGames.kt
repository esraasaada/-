package com.example.ui.screens.games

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.domain.game.GameDifficulty
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlinx.coroutines.delay

@Composable
fun MemoryCardsGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class MemTile(val id: Int, val pairId: Int, val text: String)
    val pairs = remember(isArabic, difficulty) {
        val raw = if (isArabic) listOf(
            "Na" to "صوديوم", "H₂O" to "ماء", "CO₂" to "ثاني أكسيد الكربون",
            "pH 7" to "متعادل", "Z" to "البروتونات", "H₂SO₄" to "حمض الكبريتيك"
        ) else listOf(
            "Na" to "Sodium", "H₂O" to "Water", "CO₂" to "Carbon Dioxide",
            "pH 7" to "Neutral", "Z" to "Protons", "H₂SO₄" to "Sulfuric Acid"
        )
        val count = when (difficulty) { GameDifficulty.EASY -> 4; GameDifficulty.MEDIUM -> 5; GameDifficulty.HARD -> 6 }
        raw.take(count).flatMapIndexed { idx, (a, b) ->
            listOf(MemTile(idx * 2, idx, a), MemTile(idx * 2 + 1, idx, b))
        }.shuffled()
    }
    var flippedA by remember(pairs) { mutableStateOf<Int?>(null) }
    var flippedB by remember(pairs) { mutableStateOf<Int?>(null) }
    val matchedIds = remember(pairs) { mutableStateListOf<Int>() }
    var moves by remember(pairs) { mutableIntStateOf(0) }
    val maxScore = (pairs.size / 2) * 20 * difficulty.multiplier

    LaunchedEffect(flippedA, flippedB) {
        if (flippedA != null && flippedB != null) {
            delay(650L)
            val tA = pairs.firstOrNull { it.id == flippedA }
            val tB = pairs.firstOrNull { it.id == flippedB }
            if (tA != null && tB != null && tA.pairId == tB.pairId) {
                matchedIds.add(tA.id)
                matchedIds.add(tB.id)
                onPlayFeedback(true)
                val earned = (matchedIds.size / 2) * 20 * difficulty.multiplier
                onScoreProgress(earned, maxScore)
                if (matchedIds.size == pairs.size) {
                    onFinishGame(earned, maxScore)
                }
            } else {
                onPlayFeedback(false)
            }
            flippedA = null
            flippedB = null
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "الحركات: $moves  |  الأزواج المكتشفة: ${matchedIds.size / 2}/${pairs.size / 2}"
            else "Moves: $moves  |  Pairs Found: ${matchedIds.size / 2}/${pairs.size / 2}",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        pairs.chunked(2).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { tile ->
                    val revealed = tile.id in matchedIds || tile.id == flippedA || tile.id == flippedB
                    val isMatched = tile.id in matchedIds
                    Button(
                        onClick = {
                            if (!revealed && flippedB == null) {
                                moves++
                                if (flippedA == null) flippedA = tile.id else flippedB = tile.id
                            }
                        },
                        modifier = Modifier.weight(1f).height(64.dp),
                        enabled = !isMatched
                    ) {
                        Text(
                            text = if (revealed) tile.text else "⚛ ?",
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EscapeRoomGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class VaultLock(
        val roomTagEn: String,
        val roomTagAr: String,
        val titleEn: String,
        val titleAr: String,
        val clueEn: String,
        val clueAr: String,
        val labNoteEn: String,
        val labNoteAr: String,
        val accepted: List<String>,
        val quickChoices: List<String>,
        val hintEn: String,
        val hintAr: String,
        val explainEn: String,
        val explainAr: String
    )
    val locks = remember(difficulty) {
        val core4 = listOf(
            VaultLock(
                "Room 1 • Periodic Table", "الغرفة 1 • الجدول الدوري",
                "Lock 1: Periodic Vault", "القفل 1: خزنة الجدول الدوري",
                "Enter the atomic number Z of Carbon (key to all organic chemistry).",
                "أدخل العدد الذري Z للكربون (أساس الكيمياء العضوية).",
                "Lab Note: Period 2, Group 14 nonmetal.",
                "ملاحظة مخبرية: لافلز في الدورة 2 والمجموعة 14.",
                listOf("6"), listOf("4", "6", "12", "14"),
                "Carbon sits in Group 14, Period 2.", "يقع الكربون في الدورة 2 المجموعة 14.",
                "Carbon has Z = 6 protons and 4 valence electrons.", "يحتوي الكربون على 6 بروتونات و4 إلكترونات تكافؤ."
            ),
            VaultLock(
                "Room 2 • Valence & Bonding", "الغرفة 2 • التكافؤ والروابط",
                "Lock 2: Valence Code", "القفل 2: رمز التكافؤ",
                "How many electrons occupy a neutral Oxygen atom's outer valence shell (2s² 2p⁴)?",
                "كم عدد إلكترونات التكافؤ في الغلاف الخارجي للأكسجين (2s² 2p⁴)؟",
                "Lab Note: Count outer shell n = 2 electrons (2 + 4).",
                "ملاحظة مخبرية: اجمع إلكترونات المدار الثاني (2 + 4).",
                listOf("6"), listOf("2", "4", "6", "8"),
                "Count s + p electrons in shell n = 2.", "اجمع إلكترونات 2s و 2p.",
                "Oxygen has 6 valence electrons, so it needs 2 more for an octet!", "يمتلك الأكسجين 6 إلكترونات تكافؤ ويحتاج إلكترونين للاستقرار."
            ),
            VaultLock(
                "Room 3 • Mole Lab", "الغرفة 3 • مختبر المول",
                "Lock 3: Stoichiometry Gate", "القفل 3: بوابة الكتلة المولية",
                "Enter the Molar Mass (g/mol) of CO₂ (C = 12, O = 16).",
                "أدخل الكتلة المولية الصحيحة لثاني أكسيد الكربون CO₂ (C=12, O=16).",
                "Lab Note: 1 mol C + 2 mol O atoms.",
                "ملاحظة مخبرية: كتلة ذرة كربون + ذرتي أكسجين.",
                listOf("44", "44.0"), listOf("28", "32", "44", "48"),
                "12 + 2 × 16 = ?", "12 + 2 × 16 = ؟",
                "M(CO₂) = 12 + 32 = 44 g/mol.", "الكتلة المولية لثاني أكسيد الكربون تساوي 44 جم/مول."
            ),
            VaultLock(
                "Room 4 • Acid-Base Vault", "الغرفة 4 • خزنة الأحماض والقواعد",
                "Lock 4: Neutralization Seal", "القفل 4: ختم التعادل النهائي",
                "Enter the exact pH of pure neutral water at 25 °C to open the final vault door!",
                "أدخل قيمة الرقم الهيدروجيني pH للماء النقي المتعادل لفتح الباب النهائي!",
                "Lab Note: [H⁺] = [OH⁻] = 10⁻⁷ M.",
                "ملاحظة مخبرية: يتساوى تركيز أيونات الهيدروجين والهيدروكسيد.",
                listOf("7", "7.0"), listOf("1", "5", "7", "14"),
                "Midpoint of the 0–14 pH scale.", "المنتصف تماماً على مقياس 0–14.",
                "Pure neutral water sits at pH = 7.0!", "الماء النقي المتعادل قيمته pH = 7.0 دائماً."
            )
        )
        val bonusHard = listOf(
            VaultLock(
                "Room 5 • Gas Piston", "الغرفة 5 • مكبس الغاز",
                "Lock 5: Gas Piston Lock", "القفل 5: قفل الغاز",
                "Compress 4.0 L gas at 1.0 atm to 2.0 L at constant T. Enter P₂ (atm):",
                "اضغط 4.0 لتر عند 1.0 atm إلى 2.0 لتر. أدخل الضغط النهائي P₂:",
                "Lab Note: Boyle's Law P₁V₁ = P₂V₂.",
                "ملاحظة مخبرية: العلاقة عكسية بين الضغط والحجم.",
                listOf("2", "2.0"), listOf("0.5", "1", "2", "4"),
                "1 × 4 = P₂ × 2.", "1 × 4 = P₂ × 2.",
                "Halving volume doubles pressure to 2.0 atm.", "تقليص الحجم للنصف يضاعف الضغط إلى 2.0 atm."
            ),
            VaultLock(
                "Room 6 • Thermodynamics", "الغرفة 6 • الديناميكا الحرارية",
                "Lock 6: Kelvin Exit", "القفل 6: مخرج كلفن",
                "Convert 27 °C to Kelvin temperature (integer only):",
                "حوّل 27 درجة مئوية إلى كلفن (الرقم فقط):",
                "Lab Note: T(K) = T(°C) + 273.",
                "ملاحظة مخبرية: أضف 273 إلى الدرجة المئوية.",
                listOf("300", "300k"), listOf("246", "273", "300", "327"),
                "27 + 273 = ?", "27 + 273 = ؟",
                "27 °C equals 300 K.", "27 درجة مئوية تعادل 300 كلفن."
            )
        )
        if (difficulty == GameDifficulty.HARD) core4 + bonusHard else core4
    }
    var lockIdx by remember(difficulty) { mutableIntStateOf(0) }
    var answerInput by remember(lockIdx, difficulty) { mutableStateOf("") }
    var showHint by remember(lockIdx, difficulty) { mutableStateOf(false) }
    var showClueNote by remember(lockIdx, difficulty) { mutableStateOf(false) }
    var unlockFeedback by remember(lockIdx, difficulty) { mutableStateOf<String?>(null) }
    var wrongError by remember(lockIdx, difficulty) { mutableStateOf(false) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    val cur = locks[lockIdx]
    val maxScore = locks.size * 25 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            locks.indices.forEach { i ->
                Icon(
                    imageVector = if (i < lockIdx) Icons.Default.LockOpen else Icons.Default.Lock,
                    contentDescription = null,
                    tint = if (i < lockIdx) ChemEmerald else MaterialTheme.colorScheme.primary
                )
            }
            Text(
                "${if (isArabic) cur.roomTagAr else cur.roomTagEn} (${lockIdx + 1}/${locks.size})",
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.labelMedium
            )
        }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (isArabic) cur.titleAr else cur.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(if (isArabic) cur.clueAr else cur.clueEn, style = MaterialTheme.typography.bodyLarge)
                OutlinedButton(onClick = { showClueNote = !showClueNote }) {
                    Text(if (showClueNote) (if (isArabic) cur.labNoteAr else cur.labNoteEn) else (if (isArabic) "فحص الدليل المخبري" else "Inspect Lab Clue"))
                }
            }
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            cur.quickChoices.forEach { ch ->
                FilterChip(
                    selected = answerInput.trim().equals(ch, ignoreCase = true),
                    onClick = { answerInput = ch; wrongError = false },
                    label = { Text(ch, fontFamily = JetBrainsMonoFamily) }
                )
            }
        }
        OutlinedTextField(
            value = answerInput,
            onValueChange = { answerInput = it; wrongError = false },
            label = { Text(if (isArabic) "أدخل رمز القفل" else "Enter Vault Code") },
            modifier = Modifier.fillMaxWidth()
        )
        if (showHint) {
            Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                Text(if (isArabic) cur.hintAr else cur.hintEn, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
        if (wrongError) {
            Surface(color = MaterialTheme.colorScheme.errorContainer, shape = MaterialTheme.shapes.small) {
                Text(
                    if (isArabic) "رمز خاطئ! افحص الدليل المخبري أو التلميح." else "Incorrect code! Inspect the lab clue or reveal a hint.",
                    modifier = Modifier.padding(10.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        unlockFeedback?.let { msg ->
            Surface(color = ChemEmerald.copy(alpha = 0.16f), shape = MaterialTheme.shapes.small) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(msg, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = ChemEmerald)
                    Button(
                        onClick = {
                            if (lockIdx < locks.lastIndex) lockIdx++ else onFinishGame(score, maxScore)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (lockIdx < locks.lastIndex) (if (isArabic) "انتقل للغرفة التالية" else "Enter Next Room") else (if (isArabic) "فتح باب الخروج!" else "Escape Vault!"))
                    }
                }
            }
        }
        if (unlockFeedback == null) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { showHint = true }) { Text(if (isArabic) "تلميح" else "Hint") }
                Button(
                    onClick = {
                        val clean = answerInput.trim().lowercase()
                        if (clean in cur.accepted) {
                            score += 25 * difficulty.multiplier
                            onPlayFeedback(true)
                            onScoreProgress(score, maxScore)
                            unlockFeedback = if (isArabic) "تم فتح القفل ✓ — ${cur.explainAr}" else "Unlocked ✓ — ${cur.explainEn}"
                        } else {
                            wrongError = true
                            onPlayFeedback(false)
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) { Text(if (isArabic) "افتح القفل" else "Unlock Door") }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChemWordPuzzleGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class WordClue(val word: String, val clueEn: String, val clueAr: String)
    val words = remember(difficulty) {
        val all = listOf(
            WordClue("MOLE", "6.022 × 10²³ particles chemistry unit", "وحدة قياس كمية المادة 6.022×10²³"),
            WordClue("IONIC", "Bond formed by electron transfer (Metal + Nonmetal)", "رابطة تنشأ عن انتقال الإلكترونات"),
            WordClue("ACID", "Solution with pH < 7 donating H⁺", "محلول رقمه الهيدروجيني أقل من 7"),
            WordClue("VSEPR", "Model predicting 3D molecular bond angles", "نموذج توقع الأشكال الجزيئية ثلاثية الأبعاد"),
            WordClue("KELVIN", "Absolute gas temperature scale (T = °C + 273)", "مقياس درجة الحرارة المطلق للغازات"),
            WordClue("CATALYST", "Lowers activation energy Ea without being consumed", "مادة تسرّع التفاعل بخفض طاقة التنشيط")
        )
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        all.take(count)
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    val cur = words[idx]
    val scrambled = remember(idx, difficulty) { cur.word.toList().shuffled() }
    val pickedIndices = remember(idx, difficulty) { mutableStateListOf<Int>() }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    val builtWord = pickedIndices.map { scrambled[it] }.joinToString("")
    val maxScore = words.size * 25 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "لغز ${idx + 1}/${words.size}: ${cur.clueAr}" else "Puzzle ${idx + 1}/${words.size}: ${cur.clueEn}",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = builtWord.ifBlank { "_ ".repeat(cur.word.length) },
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(14.dp)
            )
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            scrambled.forEachIndexed { cIdx, ch ->
                val used = cIdx in pickedIndices
                FilterChip(
                    selected = used,
                    onClick = { if (!used) pickedIndices.add(cIdx) else pickedIndices.remove(cIdx) },
                    label = { Text("$ch", fontWeight = FontWeight.Bold) }
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { pickedIndices.clear() }) { Text(if (isArabic) "مسح" else "Clear") }
            Button(
                onClick = {
                    if (builtWord == cur.word) {
                        score += 25 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, maxScore)
                        if (idx < words.lastIndex) idx++ else onFinishGame(score, maxScore)
                    } else onPlayFeedback(false)
                },
                modifier = Modifier.weight(1f)
            ) { Text(if (isArabic) "تأكيد الكلمة" else "Submit Word") }
        }
    }
}

@Composable
fun ChemMillionaireGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class MilQ(val qEn: String, val qAr: String, val optsEn: List<String>, val optsAr: List<String>, val ans: Int, val tipEn: String, val tipAr: String)
    val ladder = remember(difficulty) {
        val full = listOf(
            MilQ("100 pts • Symbol for Sodium?", "100 نقطة • ما رمز الصوديوم؟", listOf("S", "So", "Na", "Sn"), listOf("S", "So", "Na", "Sn"), 2, "From Latin Natrium.", "مشتق من الكلمة اللاتينية Natrium."),
            MilQ("250 pts • Neutral pure water pH?", "250 نقطة • قيمة pH للماء النقي؟", listOf("0", "7", "10", "14"), listOf("0", "7", "10", "14"), 1, "Exact midpoint of 0–14.", "المنتصف على مقياس pH."),
            MilQ("500 pts • Gas produced by vinegar + baking soda?", "500 نقطة • الغاز الناتج عن الخل والبيكربونات؟", listOf("O₂", "H₂", "CO₂", "N₂"), listOf("O₂", "H₂", "CO₂", "N₂"), 2, "Carbonate decomposes releasing carbon dioxide.", "يتفكك حمض الكربونيك مطلقاً CO₂."),
            MilQ("1000 pts • Shape of Methane (CH₄)?", "1000 نقطة • شكل جزيء الميثان؟", listOf("Linear", "Bent", "Tetrahedral", "Square"), listOf("خطي", "منحنٍ", "رباعي الأوجه", "مربع"), 2, "4 single bonds, 0 lone pairs = 109.5°.", "4 روابط أحادية متماثلة بزاوية 109.5°."),
            MilQ("2500 pts • Formula mass of Ca(OH)₂?", "2500 نقطة • الكتلة المولية لـ Ca(OH)₂؟", listOf("57 g/mol", "58 g/mol", "74 g/mol", "98 g/mol"), listOf("57", "58", "74", "98"), 2, "40 + 2×(16+1) = 74 g/mol.", "40 + 2×(16+1) = 74 جم/مول."),
            MilQ("5000 pts • What does a catalyst lower?", "5000 نقطة • ماذا يخفض العامل الحفاز؟", listOf("ΔH", "Activation Energy Ea", "Mass of reactants", "Temperature"), listOf("ΔH", "طاقة التنشيط Ea", "الكتلة", "درجة الحرارة"), 1, "Catalyst lowers transition-state barrier Ea.", "يخفض حاجز طاقة التنشيط دون تغيير ΔH."),
            MilQ("10,000 pts • Indicator color at Phenolphthalein titration endpoint?", "10,000 نقطة • لون الفينولفثالين عند نقطة التكافؤ؟", listOf("Deep Black", "Pale Pink", "Yellow", "Dark Blue"), listOf("أسود", "وردي فاتح", "أصفر", "أزرق داكن"), 1, "Stop burette at the first lasting pale pink tint.", "يتحول لوردي فاتح ثابت قرب pH 8.2."),
            MilQ("1,000,000 GRAND PRIZE • Boyle's Law at constant T:", "الجائزة الكبرى • قانون بويل عند ثبات الحرارة:", listOf("P₁V₁ = P₂V₂", "V₁/T₁ = V₂/T₂", "q = mcΔT", "pH = 14 + pOH"), listOf("P₁V₁ = P₂V₂", "V₁/T₁ = V₂/T₂", "q = mcΔT", "pH = 14 + pOH"), 0, "Pressure and Volume vary inversely!", "الضغط والحجم يتناسبان عكسياً عند ثبات T.")
        )
        val count = when (difficulty) { GameDifficulty.EASY -> 4; GameDifficulty.MEDIUM -> 6; GameDifficulty.HARD -> 8 }
        full.take(count)
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    var used5050 by remember(difficulty) { mutableStateOf(false) }
    var usedCoach by remember(difficulty) { mutableStateOf(false) }
    var hiddenOpts by remember(idx, difficulty) { mutableStateOf<Set<Int>>(emptySet()) }
    var showCoachTip by remember(idx, difficulty) { mutableStateOf(false) }
    var score by remember(difficulty) { mutableIntStateOf(0) }

    val cur = ladder[idx]
    val opts = if (isArabic) cur.optsAr else cur.optsEn
    val maxScore = ladder.size * 25 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    used5050 = true
                    val wrong = (0..3).filter { it != cur.ans }.shuffled().take(2).toSet()
                    hiddenOpts = wrong
                },
                enabled = !used5050,
                modifier = Modifier.weight(1f)
            ) { Text("50 : 50") }
            OutlinedButton(
                onClick = {
                    usedCoach = true
                    showCoachTip = true
                },
                enabled = !usedCoach,
                modifier = Modifier.weight(1f)
            ) { Text(if (isArabic) "اسأل المعلمة إسراء" else "Ask Mrs. Israa") }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (isArabic) cur.qAr else cur.qEn,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(14.dp)
            )
        }

        if (showCoachTip) {
            Surface(color = ChemEmerald.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                Text(if (isArabic) cur.tipAr else cur.tipEn, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
            }
        }

        opts.forEachIndexed { oIdx, txt ->
            if (oIdx !in hiddenOpts) {
                Button(
                    onClick = {
                        if (oIdx == cur.ans) {
                            score += 25 * difficulty.multiplier
                            onPlayFeedback(true)
                            onScoreProgress(score, maxScore)
                            if (idx < ladder.lastIndex) idx++ else onFinishGame(score, maxScore)
                        } else {
                            onPlayFeedback(false)
                            onFinishGame(score, maxScore)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text(txt) }
            }
        }
    }
}
