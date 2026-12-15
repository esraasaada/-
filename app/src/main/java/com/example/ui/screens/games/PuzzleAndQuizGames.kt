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

@Composable
fun EscapeRoomGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class VaultLock(val titleEn: String, val titleAr: String, val clueEn: String, val clueAr: String, val accepted: List<String>, val hintEn: String, val hintAr: String)
    val locks = remember(difficulty) {
        val all = listOf(
            VaultLock("Lock 1: Periodic Vault", "القفل 1: خزنة الجدول الدوري", "Enter the atomic number Z of Carbon (key to all organic chemistry).", "أدخل العدد الذري Z للكربون (أساس الكيمياء العضوية).", listOf("6"), "Carbon sits in Group 14, Period 2.", "يقع الكربون في الدورة 2 المجموعة 14."),
            VaultLock("Lock 2: Valence Code", "القفل 2: رمز التكافؤ", "How many electrons are in a filled neutral Oxygen outer shell (2s² 2p⁴)?", "كم عدد إلكترونات التكافؤ في الغلاف الخارجي للأكسجين؟", listOf("6"), "Count s + p electrons in shell n = 2.", "اجمع إلكترونات 2s و 2p."),
            VaultLock("Lock 3: Neutralization Seal", "القفل 3: ختم التعادل", "What is the exact pH of pure neutral water at 25 °C?", "ما قيمة الرقم الهيدروجيني pH للماء النقي المتعادل؟", listOf("7", "7.0"), "Midpoint of the 0–14 pH scale.", "المنتصف تماماً على مقياس 0–14."),
            VaultLock("Lock 4: Stoichiometry Master", "القفل 4: بوابة الكتلة المولية", "Enter the Molar Mass (integer g/mol) of CO₂ (C=12, O=16).", "أدخل الكتلة المولية الصحيحة لثاني أكسيد الكربون CO₂ (C=12, O=16).", listOf("44", "44.0"), "12 + 2 × 16 = ?", "12 + 2 × 16 = ؟"),
            VaultLock("Lock 5: Gas Piston Lock", "القفل 5: قفل الغاز", "Compress 4.0 L gas at 1.0 atm to 2.0 L at constant T. Enter P₂ (atm):", "اضغط 4.0 لتر عند 1.0 atm إلى 2.0 لتر. أدخل الضغط النهائي P₂:", listOf("2", "2.0"), "Boyle's Law P₁V₁ = P₂V₂.", "قانون بويل: 1 × 4 = P₂ × 2."),
            VaultLock("Lock 6: Kelvin Gate", "القفل 6: بوابة كلفن", "Convert 27 °C to Kelvin temperature (just the integer number):", "حوّل 27 درجة مئوية إلى كلفن (اكتب الرقم فقط):", listOf("300", "300k"), "T(K) = °C + 273.", "27 + 273 = ؟")
        )
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        all.take(count)
    }
    var lockIdx by remember(difficulty) { mutableIntStateOf(0) }
    var answerInput by remember(lockIdx, difficulty) { mutableStateOf("") }
    var showHint by remember(lockIdx, difficulty) { mutableStateOf(false) }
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
            Text("(${lockIdx + 1}/${locks.size})", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
        }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(if (isArabic) cur.titleAr else cur.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(if (isArabic) cur.clueAr else cur.clueEn, style = MaterialTheme.typography.bodyLarge)
            }
        }
        OutlinedTextField(
            value = answerInput,
            onValueChange = { answerInput = it },
            label = { Text(if (isArabic) "أدخل رمز القفل" else "Enter Vault Code") },
            modifier = Modifier.fillMaxWidth()
        )
        if (showHint) {
            Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                Text(if (isArabic) cur.hintAr else cur.hintEn, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { showHint = true }) { Text(if (isArabic) "تلميح" else "Hint") }
            Button(
                onClick = {
                    val clean = answerInput.trim().lowercase()
                    if (clean in cur.accepted) {
                        score += 25 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, maxScore)
                        if (lockIdx < locks.lastIndex) lockIdx++ else onFinishGame(score, maxScore)
                    } else onPlayFeedback(false)
                },
                modifier = Modifier.weight(1f)
            ) { Text(if (isArabic) "افتح القفل" else "Unlock Door") }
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
            ) { Text(if (isArabic) "اسأل أ. عمر" else "Ask Mr. Omar") }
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
