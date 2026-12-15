package com.example.ui.screens.games

import androidx.compose.foundation.Canvas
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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.game.GameCityCatalog
import com.example.domain.game.GameDifficulty
import com.example.domain.model.PeriodicCatalog
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AtomBuilderGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    val rounds = remember(difficulty) {
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        GameCityCatalog.atomTargets.take(count)
    }
    var roundIdx by remember(difficulty) { mutableIntStateOf(0) }
    var protons by remember(roundIdx, difficulty) { mutableIntStateOf(0) }
    var neutrons by remember(roundIdx, difficulty) { mutableIntStateOf(0) }
    var electrons by remember(roundIdx, difficulty) { mutableIntStateOf(0) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    var showHint by remember(roundIdx) { mutableStateOf(false) }
    var feedbackMsg by remember(roundIdx) { mutableStateOf("") }

    val target = rounds[roundIdx]
    val netCharge = protons - electrons
    val massNumber = protons + neutrons

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = if (isArabic) "الجولة ${roundIdx + 1}/${rounds.size}: كوّن ${target.nameAr} (${target.symbol})"
            else "Round ${roundIdx + 1}/${rounds.size}: Build ${target.nameEn} (${target.symbol})",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        // Live Bohr Atom Canvas
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
                    val c = Offset(size.width / 2f, size.height / 2f)
                    drawCircle(Color(0xFF06B6D4).copy(alpha = 0.25f), radius = 50f, center = c, style = Stroke(2.5f))
                    drawCircle(Color(0xFF6366F1).copy(alpha = 0.25f), radius = 82f, center = c, style = Stroke(2.5f))
                    // Nucleus particles
                    repeat(protons) { i ->
                        val a = i * 0.9f
                        drawCircle(Color(0xFFE11D48), radius = 7f, center = Offset(c.x + cos(a) * 14f, c.y + sin(a) * 14f))
                    }
                    repeat(neutrons) { i ->
                        val a = i * 1.1f + 0.5f
                        drawCircle(Color(0xFF64748B), radius = 7f, center = Offset(c.x + cos(a) * 18f, c.y + sin(a) * 18f))
                    }
                    // Electrons across shells (max 2 inner, rest outer)
                    repeat(electrons) { idx ->
                        val r = if (idx < 2) 50f else 82f
                        val countInShell = if (idx < 2) electrons.coerceAtMost(2) else (electrons - 2).coerceAtLeast(1)
                        val posInShell = if (idx < 2) idx else idx - 2
                        val ang = (2 * PI * posInShell / countInShell).toFloat()
                        drawCircle(Color(0xFF00C4B8), radius = 6.5f, center = Offset(c.x + cos(ang) * r, c.y + sin(ang) * r))
                    }
                }
                Text(
                    text = "A = $massNumber  |  Z = $protons  |  Charge = ${if (netCharge > 0) "+$netCharge" else "$netCharge"}",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = JetBrainsMonoFamily,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Particle Controls
        ParticleCounterRow(if (isArabic) "بروتون (+1)" else "Protons (+1)", protons, Color(0xFFE11D48),
            onMinus = { if (protons > 0) protons-- }, onPlus = { if (protons < 14) protons++ })
        ParticleCounterRow(if (isArabic) "نيوترون (0)" else "Neutrons (0)", neutrons, Color(0xFF64748B),
            onMinus = { if (neutrons > 0) neutrons-- }, onPlus = { if (neutrons < 16) neutrons++ })
        ParticleCounterRow(if (isArabic) "إلكترون (-1)" else "Electrons (-1)", electrons, Color(0xFF00838F),
            onMinus = { if (electrons > 0) electrons-- }, onPlus = { if (electrons < 14) electrons++ })

        if (showHint) {
            Surface(color = ChemAmber.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
                Text(if (isArabic) target.hintAr else target.hintEn, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
            }
        }
        if (feedbackMsg.isNotBlank()) {
            Text(feedbackMsg, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = ChemEmerald)
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { showHint = true }) {
                Text(if (isArabic) "تلميح" else "Hint")
            }
            Button(
                onClick = {
                    val exact = protons == target.protons && neutrons == target.neutrons && electrons == target.electrons
                    if (exact) {
                        score += 25 * difficulty.multiplier
                        onPlayFeedback(true)
                        onScoreProgress(score, rounds.size * 25 * difficulty.multiplier)
                        if (roundIdx < rounds.lastIndex) {
                            roundIdx++
                        } else {
                            onFinishGame(score, rounds.size * 25 * difficulty.multiplier)
                        }
                    } else {
                        onPlayFeedback(false)
                        feedbackMsg = if (isArabic) "تأكد من p⁺=${target.protons}, n⁰=${target.neutrons}, e⁻=${target.electrons}" else "Adjust particles carefully! Use Hint if stuck."
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (isArabic) "تحقق من الذرة" else "Check Atom")
            }
        }
    }
}

@Composable
private fun ParticleCounterRow(label: String, count: Int, accent: Color, onMinus: () -> Unit, onPlus: () -> Unit) {
    Surface(color = accent.copy(alpha = 0.10f), shape = MaterialTheme.shapes.small) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, style = MaterialTheme.typography.labelLarge, color = accent, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onMinus) { Text("-") }
                Text("$count", style = MaterialTheme.typography.titleMedium, fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                Button(onClick = onPlus) { Text("+") }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MoleculeBuilderGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class MolTarget(val formula: String, val nameEn: String, val nameAr: String, val atoms: Map<String, Int>, val angleOpt: Int)
    val targets = remember(difficulty) {
        val all = listOf(
            MolTarget("H₂O", "Water (Bent)", "الماء (منحنٍ)", mapOf("H" to 2, "O" to 1), 1),
            MolTarget("CO₂", "Carbon Dioxide (Linear)", "ثاني أكسيد الكربون (خطي)", mapOf("C" to 1, "O" to 2), 0),
            MolTarget("CH₄", "Methane (Tetrahedral)", "الميثان (رباعي الأوجه)", mapOf("C" to 1, "H" to 4), 2),
            MolTarget("NH₃", "Ammonia (Pyramidal)", "الأمونيا (هرمي)", mapOf("N" to 1, "H" to 3), 3),
            MolTarget("NO", "Nitric Oxide (Linear)", "أكسيد النيتريك (خطي)", mapOf("N" to 1, "O" to 1), 0),
            MolTarget("HCN", "Hydrogen Cyanide (Linear)", "سيانيد الهيدروجين (خطي)", mapOf("H" to 1, "C" to 1, "N" to 1), 0)
        )
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        all.take(count)
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    var hCnt by remember(idx, difficulty) { mutableIntStateOf(0) }
    var cCnt by remember(idx, difficulty) { mutableIntStateOf(0) }
    var oCnt by remember(idx, difficulty) { mutableIntStateOf(0) }
    var nCnt by remember(idx, difficulty) { mutableIntStateOf(0) }
    var angleSel by remember(idx, difficulty) { mutableIntStateOf(-1) }
    var score by remember(difficulty) { mutableIntStateOf(0) }

    val angleOpts = listOf("Linear 180°", "Bent 104.5°", "Tetrahedral 109.5°", "Pyramidal 107°")
    val cur = targets[idx]
    val maxScore = targets.size * 25 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "الجولة ${idx + 1}/${targets.size}: ابنِ جزيء ${cur.nameAr} (${cur.formula})"
            else "Round ${idx + 1}/${targets.size}: Build ${cur.nameEn} (${cur.formula})",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        ParticleCounterRow("H", hCnt, Color(0xFF0284C7), { if (hCnt > 0) hCnt-- }, { if (hCnt < 6) hCnt++ })
        ParticleCounterRow("C", cCnt, Color(0xFF334155), { if (cCnt > 0) cCnt-- }, { if (cCnt < 4) cCnt++ })
        ParticleCounterRow("O", oCnt, Color(0xFFDC2626), { if (oCnt > 0) oCnt-- }, { if (oCnt < 4) oCnt++ })
        ParticleCounterRow("N", nCnt, Color(0xFF6366F1), { if (nCnt > 0) nCnt-- }, { if (nCnt < 4) nCnt++ })

        Text(if (isArabic) "اختر الشكل والزاوية:" else "Select VSEPR Shape & Angle:", style = MaterialTheme.typography.labelLarge)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            angleOpts.forEachIndexed { aIdx, label ->
                FilterChip(selected = angleSel == aIdx, onClick = { angleSel = aIdx }, label = { Text(label) })
            }
        }
        Button(
            onClick = {
                val ok = hCnt == (cur.atoms["H"] ?: 0) && cCnt == (cur.atoms["C"] ?: 0) &&
                    oCnt == (cur.atoms["O"] ?: 0) && nCnt == (cur.atoms["N"] ?: 0) && angleSel == cur.angleOpt
                if (ok) {
                    score += 25 * difficulty.multiplier
                    onPlayFeedback(true)
                    onScoreProgress(score, maxScore)
                    if (idx < targets.lastIndex) idx++ else onFinishGame(score, maxScore)
                } else {
                    onPlayFeedback(false)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (isArabic) "تحقق من الجزيء" else "Verify Molecule") }
    }
}

@Composable
fun ElectronConfigGameView(
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    val rounds = remember(difficulty) {
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        GameCityCatalog.electronTargets.take(count)
    }
    var idx by remember(difficulty) { mutableIntStateOf(0) }
    var s1 by remember(idx, difficulty) { mutableIntStateOf(0) }
    var s2 by remember(idx, difficulty) { mutableIntStateOf(0) }
    var p2 by remember(idx, difficulty) { mutableIntStateOf(0) }
    var s3 by remember(idx, difficulty) { mutableIntStateOf(0) }
    var p3 by remember(idx, difficulty) { mutableIntStateOf(0) }
    var score by remember(difficulty) { mutableIntStateOf(0) }
    val cur = rounds[idx]
    val maxScore = rounds.size * 20 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            if (isArabic) "الجولة ${idx + 1}/${rounds.size}: وزّع إلكترونات ${cur.nameAr}"
            else "Round ${idx + 1}/${rounds.size}: Fill Electron Shells for ${cur.nameEn}",
            style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
        )
        Text("1s² 2s² 2p⁶ 3s² 3p⁶  →  1s=$s1 2s=$s2 2p=$p2 3s=$s3 3p=$p3", fontFamily = JetBrainsMonoFamily, color = MaterialTheme.colorScheme.primary)
        ParticleCounterRow("1s (max 2)", s1, MaterialTheme.colorScheme.primary, { if (s1 > 0) s1-- }, { if (s1 < 2) s1++ })
        ParticleCounterRow("2s (max 2)", s2, MaterialTheme.colorScheme.primary, { if (s2 > 0) s2-- }, { if (s2 < 2) s2++ })
        ParticleCounterRow("2p (max 6)", p2, MaterialTheme.colorScheme.secondary, { if (p2 > 0) p2-- }, { if (p2 < 6) p2++ })
        ParticleCounterRow("3s (max 2)", s3, MaterialTheme.colorScheme.tertiary, { if (s3 > 0) s3-- }, { if (s3 < 2) s3++ })
        ParticleCounterRow("3p (max 6)", p3, MaterialTheme.colorScheme.tertiary, { if (p3 > 0) p3-- }, { if (p3 < 6) p3++ })
        Button(
            onClick = {
                val ok = s1 == cur.target1s && s2 == cur.target2s && p2 == cur.target2p && s3 == cur.target3s && p3 == cur.target3p
                if (ok) {
                    score += 20 * difficulty.multiplier
                    onPlayFeedback(true)
                    onScoreProgress(score, maxScore)
                    if (idx < rounds.lastIndex) idx++ else onFinishGame(score, maxScore)
                } else onPlayFeedback(false)
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (isArabic) "تحقق من التوزيع" else "Check Configuration") }
    }
}

@Composable
fun PeriodicAndStatesTriviaView(
    isPeriodicGame: Boolean,
    isArabic: Boolean,
    difficulty: GameDifficulty,
    onScoreProgress: (Int, Int) -> Unit,
    onFinishGame: (Int, Int) -> Unit,
    onPlayFeedback: (Boolean) -> Unit
) {
    data class TriviaItem(val qEn: String, val qAr: String, val optsEn: List<String>, val optsAr: List<String>, val ans: Int)
    val questions = remember(isPeriodicGame, difficulty) {
        val all = if (isPeriodicGame) {
            listOf(
                TriviaItem("Most electronegative element on the Periodic Table?", "ما أعلى العناصر سالبية كهربائية؟", listOf("Oxygen", "Fluorine", "Sodium", "Helium"), listOf("الأكسجين", "الفلور", "الصوديوم", "الهيليوم"), 1),
                TriviaItem("Group 18 elements are stable because they have:", "عناصر المجموعة 18 مستقرة لأنها تمتلك:", listOf("1 valence e⁻", "Full outer octet", "High melting point", "Liquid form"), listOf("إلكترون تكافؤ واحد", "غلافاً خارجياً مكتملاً", "انصهاراً عالياً", "حالة سائلة"), 1),
                TriviaItem("Which element has atomic number Z = 11?", "أي عنصر عدده الذري 11؟", listOf("Magnesium (Mg)", "Sodium (Na)", "Potassium (K)", "Neon (Ne)"), listOf("المغنيسيوم", "الصوديوم", "البوتاسيوم", "النيون"), 1),
                TriviaItem("As you move DOWN Group 1 (Li → Na → K), atomic radius:", "عند النزول في المجموعة الأولى (Li → K) فإن نصف القطر:", listOf("Decreases", "Increases", "Stays zero", "Disappears"), listOf("يقل", "يزداد", "يبقى صفراً", "ينعدم"), 1),
                TriviaItem("Which element is a metalloid powering UAE solar cells?", "ما شبه الفلز المستخدم في الخلايا الشمسية؟", listOf("Silicon (Si)", "Chlorine (Cl)", "Argon (Ar)", "Calcium (Ca)"), listOf("السيليكون", "الكلور", "الأرغون", "الكالسيوم"), 0),
                TriviaItem("Elements in the SAME column (Group) share similar:", "تتشابه عناصر العمود الواحد (المجموعة) في:", listOf("Neutron count", "Valence electrons", "Mass number", "Color"), listOf("عدد النيوترونات", "إلكترونات التكافؤ", "العدد الكتلي", "اللون"), 1)
            )
        } else {
            listOf(
                TriviaItem("Particles packed tightly and vibrating in place describe:", "جسيمات متراصة تهتز في مكانها تصف الحالة:", listOf("Solid", "Liquid", "Gas", "Plasma"), listOf("الصلبة", "السائلة", "الغازية", "البلازما"), 0),
                TriviaItem("Direct transition from solid dry ice (CO₂) to gas is:", "التحول المباشر من الصلب إلى الغاز يسمى:", listOf("Condensation", "Sublimation", "Freezing", "Deposition"), listOf("التكثف", "التسامي", "التجمد", "الترسب"), 1),
                TriviaItem("Average kinetic energy of gas particles depends directly on:", "يتناسب متوسط الطاقة الحركية لجسيمات الغاز طردياً مع:", listOf("Color", "Kelvin Temperature", "Container shape", "Gravity"), listOf("اللون", "درجة الحرارة بالكلفن", "شكل الوعاء", "الجاذبية"), 1),
                TriviaItem("Convert 27 °C to Kelvin (K = °C + 273):", "حوّل 27°م إلى كلفن:", listOf("246 K", "273 K", "300 K", "373 K"), listOf("246 K", "273 K", "300 K", "373 K"), 2),
                TriviaItem("Compression at fixed temperature (Boyle's Law) makes gas pressure:", "ضغط الغاز عند تقليل الحجم بثبات الحرارة (بويل):", listOf("Decrease", "Increase", "Drop to 0", "Freeze"), listOf("ينخفض", "يزداد", "ينعدم", "يتجمد"), 1),
                TriviaItem("Heating a flexible Helium balloon from 300 K to 600 K makes volume:", "تسخين بالون هيليوم من 300 K إلى 600 K يجعل الحجم:", listOf("Halve", "Double", "Stay equal", "Zero out"), listOf("ينخفض للنصف", "يتضاعف", "يبقى ثابتاً", "ينعدم"), 1)
            )
        }
        val count = when (difficulty) { GameDifficulty.EASY -> 3; GameDifficulty.MEDIUM -> 4; GameDifficulty.HARD -> 6 }
        all.take(count)
    }
    var idx by remember(isPeriodicGame, difficulty) { mutableIntStateOf(0) }
    var score by remember(isPeriodicGame, difficulty) { mutableIntStateOf(0) }
    val cur = questions[idx]
    val opts = if (isArabic) cur.optsAr else cur.optsEn
    val maxScore = questions.size * 20 * difficulty.multiplier

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = if (isArabic) "سؤال ${idx + 1}/${questions.size}: ${cur.qAr}" else "Question ${idx + 1}/${questions.size}: ${cur.qEn}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        opts.forEachIndexed { oIdx, txt ->
            OutlinedButton(
                onClick = {
                    val correct = oIdx == cur.ans
                    if (correct) score += 20 * difficulty.multiplier
                    onPlayFeedback(correct)
                    onScoreProgress(score, maxScore)
                    if (idx < questions.lastIndex) idx++ else onFinishGame(score, maxScore)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(txt)
            }
        }
        if (isPeriodicGame) {
            val preview = PeriodicCatalog.elements.take(6).joinToString(" • ") { "${it.symbol}(${it.atomicNumber})" }
            Text(preview, style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily)
        }
    }
}
