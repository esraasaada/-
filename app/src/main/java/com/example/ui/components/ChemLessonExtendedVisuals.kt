package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.local.LessonEntity
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemBaseBlue
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

object ChemLessonExtendedVisuals {
    fun extendedBadge(lessonId: String, isArabic: Boolean): Pair<String, String>? = when (lessonId) {
        "u1_l4" -> if (isArabic) "أطياف اللهب الكمومية" to "ΔE = h·f (Na, Cu, Li)" else "Atomic Emission Spectra" to "ΔE = h·f • Na/Cu/Li"
        "u1_l5" -> if (isArabic) "العائلات وتكوين الأيونات" to "M⁺ / X⁻ Octet" else "Periodic Families & Ions" to "Group 1, 2, 17, 18"
        "u2_l4" -> if (isArabic) "الإلكتروليتات والقطبية" to "ΔEN • Na⁺ & Cl⁻" else "Polarity & Electrolytes" to "ΔEN • Strong Bulb"
        "u2_l5" -> if (isArabic) "الشبكة البلورية والكثافة" to "801°C | d = m/V" else "Crystal Lattice & Density" to "NaCl Lattice | Oil/Water"
        "u3_l4" -> if (isArabic) "الأيونية الصافية والرواسب" to "Pb²⁺ + 2I⁻ → PbI₂↓" else "Physical vs Chemical Change" to "Net Ionic Precipitates"
        "u3_l5" -> if (isArabic) "المتفاعل المحدد والمردود" to "%Yield = Act/Theo" else "Limiting Reactant & Yield" to "Mg + 2HCl → H₂↑"
        "u4_l4" -> if (isArabic) "المولارية ومعادلة التخفيف" to "M₁V₁ = M₂V₂" else "Molarity & Dilutions" to "M = n/V • M₁V₁ = M₂V₂"
        "u4_l5" -> if (isArabic) "منحنى المعايرة ونقطة التكافؤ" to "Eq pH 7.0 | End 8.2" else "Equivalence vs Endpoint" to "S-Curve • MₐVₐ = M_bV_b"
        "u5_l4" -> if (isArabic) "قوانين الغاز ومنحنى التسخين" to "P₁V₁ = P₂V₂ | Plateaus" else "Gas Laws & Heating Curve" to "Boyle, Charles & 100°C"
        "u5_l5" -> if (isArabic) "الاتزان ومبدأ لوشاتيليه" to "N₂O₄ ⇌ 2NO₂" else "Dynamic Equilibrium" to "Le Chatelier Shifts"
        else -> null
    }

    fun isExtendedLesson(lessonId: String): Boolean = extendedBadge(lessonId, false) != null

    fun DrawScope.drawExtendedLessonScene(
        lessonId: String,
        phase: Float,
        isDarkMode: Boolean,
        primary: Color,
        secondary: Color,
        tertiary: Color
    ) {
        val w = size.width
        val h = size.height
        val outline = if (isDarkMode) Color(0xFFD6E6FF) else Color(0xFF1C3859)
        when (lessonId) {
            "u1_l4" -> { // 3 colored flame cones & spectral lines
                val colors = listOf(Color(0xFFEF4444), ChemGold, ChemEmerald)
                colors.forEachIndexed { idx, col ->
                    val bx = w * (0.20f + idx * 0.18f)
                    val sway = sin(phase + idx) * 6f
                    val flame = Path().apply {
                        moveTo(bx - 18f, h * 0.80f)
                        quadraticTo(bx - 22f, h * 0.42f, bx + sway, h * 0.18f)
                        quadraticTo(bx + 22f, h * 0.42f, bx + 18f, h * 0.80f)
                        close()
                    }
                    drawPath(flame, Brush.verticalGradient(listOf(Color.White, col)))
                    drawRect(Color(0xFF64748B), Offset(bx - 10f, h * 0.80f), Size(20f, 18f))
                }
                // Emission spectral lines panel on right
                drawRoundRect(Color(0xFF0A1224), Offset(w * 0.66f, h * 0.18f), Size(w * 0.28f, h * 0.62f), CornerRadius(12f, 12f))
                listOf(0.70f to Color(0xFFEF4444), 0.76f to ChemGold, 0.82f to ChemEmerald, 0.88f to Color(0xFF38BDF8)).forEach { (fx, lc) ->
                    drawLine(lc, Offset(w * fx, h * 0.24f), Offset(w * fx, h * 0.74f), strokeWidth = 5f)
                }
            }
            "u1_l5" -> { // Group 1 Na+ transferring e- to Group 17 Cl-
                val pulse = 0.5f + 0.5f * sin(phase)
                drawCircle(primary.copy(alpha = 0.25f), radius = 36f, center = Offset(w * 0.26f, h * 0.50f))
                drawCircle(primary, radius = 24f, center = Offset(w * 0.26f, h * 0.50f))
                drawCircle(secondary.copy(alpha = 0.25f), radius = 42f, center = Offset(w * 0.72f, h * 0.50f))
                drawCircle(secondary, radius = 28f, center = Offset(w * 0.72f, h * 0.50f))
                val ex = w * (0.34f + 0.30f * pulse)
                drawCircle(ChemGold, radius = 9f, center = Offset(ex, h * 0.38f))
                drawLine(ChemGold, Offset(w * 0.34f, h * 0.38f), Offset(w * 0.64f, h * 0.38f), strokeWidth = 2.5f)
            }
            "u2_l4" -> { // Conductivity circuit + bright bulb + ions
                drawRoundRect(primary.copy(alpha = 0.25f), Offset(w * 0.18f, h * 0.40f), Size(w * 0.64f, h * 0.44f), CornerRadius(14f, 14f))
                drawRoundRect(outline, Offset(w * 0.18f, h * 0.40f), Size(w * 0.64f, h * 0.44f), CornerRadius(14f, 14f), style = Stroke(3f))
                val glowR = 24f + 5f * sin(phase)
                drawCircle(ChemGold.copy(alpha = 0.38f), radius = glowR, center = Offset(w * 0.50f, h * 0.22f))
                drawCircle(ChemGold, radius = 14f, center = Offset(w * 0.50f, h * 0.22f))
                drawLine(outline, Offset(w * 0.42f, h * 0.22f), Offset(w * 0.34f, h * 0.66f), strokeWidth = 4f)
                drawLine(outline, Offset(w * 0.58f, h * 0.22f), Offset(w * 0.66f, h * 0.66f), strokeWidth = 4f)
                listOf(0.28f to ChemBaseBlue, 0.44f to ChemEmerald, 0.58f to ChemBaseBlue, 0.72f to ChemEmerald).forEachIndexed { i, (fx, c) ->
                    val dy = sin(phase + i) * 7f
                    drawCircle(c, radius = 8f, center = Offset(w * fx, h * 0.62f + dy))
                }
            }
            "u2_l5" -> { // 3D Ionic Lattice on left + 3-Layer Density Tower on right
                for (r in 0..2) {
                    for (c in 0..2) {
                        val isNa = (r + c) % 2 == 0
                        drawCircle(
                            if (isNa) primary else secondary,
                            radius = if (isNa) 9f else 12f,
                            center = Offset(w * 0.16f + c * 26f, h * 0.28f + r * 26f)
                        )
                    }
                }
                // 3-layer cylinder on right
                drawRoundRect(Color(0xFFFBBF24).copy(alpha = 0.85f), Offset(w * 0.62f, h * 0.22f), Size(w * 0.22f, h * 0.18f), CornerRadius(6f, 6f))
                drawRoundRect(Color(0xFF06B6D4).copy(alpha = 0.80f), Offset(w * 0.62f, h * 0.40f), Size(w * 0.22f, h * 0.20f))
                drawRoundRect(Color(0xFF92400E).copy(alpha = 0.90f), Offset(w * 0.62f, h * 0.60f), Size(w * 0.22f, h * 0.20f), CornerRadius(6f, 6f))
                drawRoundRect(outline, Offset(w * 0.62f, h * 0.20f), Size(w * 0.22f, h * 0.60f), CornerRadius(6f, 6f), style = Stroke(2.5f))
            }
            "u3_l4" -> { // Dropper mixing into golden yellow PbI2 precipitate
                drawRoundRect(Color(0xFF38BDF8).copy(alpha = 0.22f), Offset(w * 0.28f, h * 0.34f), Size(w * 0.44f, h * 0.50f), CornerRadius(14f, 14f))
                drawRoundRect(ChemGold, Offset(w * 0.30f, h * 0.64f), Size(w * 0.40f, h * 0.18f), CornerRadius(10f, 10f))
                drawRoundRect(outline, Offset(w * 0.28f, h * 0.34f), Size(w * 0.44f, h * 0.50f), CornerRadius(14f, 14f), style = Stroke(3f))
                val dropY = h * (0.20f + 0.14f * (0.5f + 0.5f * sin(phase)))
                drawCircle(Color(0xFF0EA5E9), radius = 6f, center = Offset(w * 0.50f, dropY))
                for (i in 0..8) {
                    val x = w * (0.34f + (i % 5) * 0.08f)
                    val y = h * (0.48f + (i % 3) * 0.06f)
                    drawCircle(ChemGold, radius = 4.5f, center = Offset(x, y))
                }
            }
            "u3_l5" -> { // Twin Mg + HCl flasks comparing small vs large H2 balloon
                listOf(0.30f to 22f, 0.68f to 42f).forEachIndexed { idx, (fx, r) ->
                    val cx = w * fx
                    drawOval(if (idx == 0) secondary else primary, Offset(cx - r, h * 0.14f), Size(r * 2f, r * 1.4f))
                    val fp = Path().apply {
                        moveTo(cx - 10f, h * 0.44f)
                        lineTo(cx - 28f, h * 0.84f)
                        lineTo(cx + 28f, h * 0.84f)
                        lineTo(cx + 10f, h * 0.44f)
                        close()
                    }
                    drawPath(fp, Color(0xFF06B6D4).copy(alpha = 0.25f))
                    drawPath(fp, outline, style = Stroke(2.5f))
                }
            }
            "u4_l4" -> { // Dilution flask 1.0 M -> 0.1 M
                drawCircle(ChemAcidRed.copy(alpha = 0.72f), radius = 32f, center = Offset(w * 0.28f, h * 0.64f))
                drawCircle(outline, radius = 32f, center = Offset(w * 0.28f, h * 0.64f), style = Stroke(2.5f))
                drawLine(primary, Offset(w * 0.42f, h * 0.55f), Offset(w * 0.56f, h * 0.55f), strokeWidth = 5f)
                drawCircle(ChemAcidRed.copy(alpha = 0.26f), radius = 46f, center = Offset(w * 0.72f, h * 0.58f))
                drawCircle(outline, radius = 46f, center = Offset(w * 0.72f, h * 0.58f), style = Stroke(2.5f))
            }
            "u4_l5" -> { // S-shaped Titration Curve with Equivalence & Endpoint dots
                val curve = Path().apply {
                    moveTo(w * 0.14f, h * 0.78f)
                    cubicTo(w * 0.44f, h * 0.75f, w * 0.46f, h * 0.72f, w * 0.50f, h * 0.50f)
                    cubicTo(w * 0.54f, h * 0.28f, w * 0.56f, h * 0.22f, w * 0.86f, h * 0.20f)
                }
                drawPath(curve, primary, style = Stroke(5f))
                drawCircle(ChemEmerald, radius = 9f, center = Offset(w * 0.50f, h * 0.50f))
                drawCircle(Color(0xFFEC4899), radius = 9f, center = Offset(w * 0.525f, h * 0.36f))
            }
            "u5_l4" -> { // Stepped Heating Curve with 0C & 100C plateaus
                val pts = listOf(
                    Offset(w * 0.12f, h * 0.82f),
                    Offset(w * 0.26f, h * 0.64f),
                    Offset(w * 0.42f, h * 0.64f),
                    Offset(w * 0.58f, h * 0.38f),
                    Offset(w * 0.76f, h * 0.38f),
                    Offset(w * 0.90f, h * 0.18f)
                )
                for (i in 0 until pts.size - 1) {
                    val isPlateau = pts[i].y == pts[i + 1].y
                    drawLine(if (isPlateau) ChemAmber else primary, pts[i], pts[i + 1], strokeWidth = 6f)
                }
            }
            else -> { // u5_l5: Ice tube (pale) vs Hot tube (deep brown NO2)
                drawRoundRect(Color(0xFF38BDF8).copy(alpha = 0.25f), Offset(w * 0.18f, h * 0.20f), Size(w * 0.24f, h * 0.62f), CornerRadius(14f, 14f))
                drawRoundRect(Color(0xFFE2E8F0).copy(alpha = 0.65f), Offset(w * 0.24f, h * 0.26f), Size(w * 0.12f, h * 0.48f), CornerRadius(10f, 10f))
                drawRoundRect(Color(0xFFFB923C).copy(alpha = 0.30f), Offset(w * 0.58f, h * 0.20f), Size(w * 0.24f, h * 0.62f), CornerRadius(14f, 14f))
                drawRoundRect(Color(0xFF7C2D12).copy(alpha = 0.86f), Offset(w * 0.64f, h * 0.26f), Size(w * 0.12f, h * 0.48f), CornerRadius(10f, 10f))
            }
        }
    }
}

/**
 * Maps each of the 25 curriculum lessons to its dedicated 3D cartoon cover illustration.
 */
fun lessonCoverRes(lessonId: String, unitOrder: Int = 1): Int = when (lessonId) {
    "u1_l1" -> R.drawable.img_cover_u1_l1
    "u1_l2" -> R.drawable.img_cover_u1_l2
    "u1_l3" -> R.drawable.img_cover_u1_l3
    "u1_l4" -> R.drawable.img_cover_u1_l4
    "u1_l5" -> R.drawable.img_cover_u1_l5
    "u2_l1" -> R.drawable.img_cover_u2_l1
    "u2_l2" -> R.drawable.img_cover_u2_l2
    "u2_l3" -> R.drawable.img_cover_u2_l3
    "u2_l4" -> R.drawable.img_cover_u2_l4
    "u2_l5" -> R.drawable.img_cover_u2_l5
    "u3_l1" -> R.drawable.img_cover_u3_l1
    "u3_l2" -> R.drawable.img_cover_u3_l2
    "u3_l3" -> R.drawable.img_cover_u3_l3
    "u3_l4" -> R.drawable.img_cover_u3_l4
    "u3_l5" -> R.drawable.img_cover_u3_l5
    "u4_l1" -> R.drawable.img_cover_u4_l1
    "u4_l2" -> R.drawable.img_cover_u4_l2
    "u4_l3" -> R.drawable.img_cover_u4_l3
    "u4_l4" -> R.drawable.img_cover_u4_l4
    "u4_l5" -> R.drawable.img_cover_u4_l5
    "u5_l1" -> R.drawable.img_cover_u5_l1
    "u5_l2" -> R.drawable.img_cover_u5_l2
    "u5_l3" -> R.drawable.img_cover_u5_l3
    "u5_l4" -> R.drawable.img_cover_u5_l4
    "u5_l5" -> R.drawable.img_cover_u5_l5
    else -> when (unitOrder) {
        1 -> R.drawable.img_cover_u1_l2
        2 -> R.drawable.img_cover_u2_l2
        3 -> R.drawable.img_cover_u3_l1
        4 -> R.drawable.img_cover_u4_l3
        else -> R.drawable.img_cover_u5_l4
    }
}

fun quizVisualDiagramRes(visualAssetId: String, questionId: String): Pair<Int, String>? {
    val key = visualAssetId.ifBlank {
        when {
            questionId.startsWith("q_vis_bohr") -> "vis_bohr"
            questionId.startsWith("q_vis_isotope") -> "vis_isotope"
            questionId.startsWith("q_vis_trend") -> "vis_trends"
            questionId.startsWith("q_vis_vsepr") -> "vis_vsepr"
            questionId.startsWith("q_vis_titration") -> "vis_titration"
            questionId.startsWith("q_vis_enthalpy") -> "vis_enthalpy"
            questionId.startsWith("q_vis_heating") -> "vis_heating"
            questionId.startsWith("q_vis_mole") -> "vis_mole"
            questionId.startsWith("q_vis_ph") -> "vis_ph"
            questionId.startsWith("q_vis_boyle") -> "vis_boyle"
            questionId.startsWith("q_vis_lattice") -> "vis_lattice"
            questionId.startsWith("q_vis_eq") -> "vis_equilibrium"
            else -> ""
        }
    }
    return when (key) {
        "vis_bohr", "img_quiz_vis_01" -> R.drawable.img_quiz_vis_01 to "Bohr Electron Shells: Na [2, 8, 1]"
        "vis_isotope", "img_quiz_vis_02" -> R.drawable.img_quiz_vis_02 to "Isotopes: Carbon-12 vs Carbon-14"
        "vis_trends", "img_quiz_vis_03" -> R.drawable.img_quiz_vis_03 to "Period 2 Radius & Electronegativity"
        "vis_vsepr", "img_quiz_vis_04" -> R.drawable.img_quiz_vis_04 to "VSEPR Shapes & Bond Angles"
        "vis_titration", "img_quiz_vis_05" -> R.drawable.img_quiz_vis_05 to "Titration S-Curve (HCl + NaOH)"
        "vis_enthalpy", "img_quiz_vis_06" -> R.drawable.img_quiz_vis_06 to "Enthalpy & Catalyst Profile"
        "vis_heating", "img_quiz_vis_07" -> R.drawable.img_quiz_vis_07 to "Water Heating Curve (0°C & 100°C)"
        "vis_mole", "img_quiz_vis_08" -> R.drawable.img_quiz_vis_08 to "Stoichiometry Mole Bridge"
        "vis_ph", "img_quiz_vis_09" -> R.drawable.img_quiz_vis_09 to "pH Scale (0-14) & Indicators"
        "vis_boyle", "img_quiz_vis_10" -> R.drawable.img_quiz_vis_10 to "Boyle's Law Syringe P₁V₁ = P₂V₂"
        "vis_lattice", "img_quiz_vis_11" -> R.drawable.img_quiz_vis_11 to "Ionic Lattice vs Covalent Wax"
        "vis_equilibrium", "img_quiz_vis_12" -> R.drawable.img_quiz_vis_12 to "Equilibrium: N₂O₄ ⇌ 2NO₂"
        else -> null
    }
}

/**
 * Interactive Digital Textbook Cover Banner shown in lesson library & at the top of each Lesson in LearnScreen.
 */
@Composable
fun LessonDigitalBookCover(
    lesson: LessonEntity,
    unitTitle: String,
    isArabic: Boolean,
    isDarkMode: Boolean,
    currentPage: Int,
    totalPages: Int,
    modifier: Modifier = Modifier,
    heightDp: Int = 140,
    showPageCounter: Boolean = true
) {
    val coverRes = lessonCoverRes(lesson.id, lesson.unitOrder)
    val overlay = if (isDarkMode) Color(0xFF07162B).copy(alpha = 0.66f) else Color(0xFF09223B).copy(alpha = 0.48f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
            .semantics {
                contentDescription = if (isArabic) "غلاف الكتاب الرقمي للدرس: ${lesson.titleAr}" else "Digital textbook cover for ${lesson.titleEn}"
            }
    ) {
        Image(
            painter = painterResource(id = coverRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(overlay, overlay.copy(alpha = 0.22f))
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.90f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = unitTitle,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                if (showPageCounter) {
                    Surface(
                        color = Color.Black.copy(alpha = 0.48f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (isArabic) "صفحة ${currentPage + 1} من $totalPages" else "Page ${currentPage + 1} / $totalPages",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = if (isArabic) lesson.titleAr else lesson.titleEn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 2
                )
                if (lesson.keyEquation.isNotBlank()) {
                    Text(
                        text = lesson.keyEquation,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        color = Color(0xFF99F6E4),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

/**
 * Scientific Visual Diagram Card attached to visual analysis questions inside QuizScreen,
 * supporting tap-to-zoom with pinch and slider magnification.
 */
@Composable
fun QuizVisualDiagramCard(
    questionId: String,
    isArabic: Boolean,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier,
    visualAssetId: String = "",
    onOpenZoom: ((Int, String) -> Unit)? = null
) {
    val resolved = quizVisualDiagramRes(visualAssetId, questionId) ?: return
    val (resId, defaultLabel) = resolved
    val label = when {
        visualAssetId == "vis_bohr" || questionId.startsWith("q_vis_bohr") ->
            if (isArabic) "توزيع مستويات بور (2, 8, 1)" else "Bohr Shell Diagram: Na [2, 8, 1]"
        visualAssetId == "vis_isotope" || questionId.startsWith("q_vis_isotope") ->
            if (isArabic) "مقارنة النظائر: كربون-12 مقابل كربون-14" else "Isotopes: Carbon-12 vs Carbon-14"
        visualAssetId == "vis_trends" || questionId.startsWith("q_vis_trend") ->
            if (isArabic) "تدرج نصف القطر والسالبية في الدورة" else "Periodic Trends: Radius & Electronegativity"
        visualAssetId == "vis_vsepr" || questionId.startsWith("q_vis_vsepr") ->
            if (isArabic) "نموذج VSEPR: الأشكال الجزيئية والزوايا" else "VSEPR Diagram: Molecular Shapes & Bond Angles"
        visualAssetId == "vis_titration" || questionId.startsWith("q_vis_titration") ->
            if (isArabic) "منحنى المعايرة: HCl + NaOH" else "Titration Curve: HCl + NaOH"
        visualAssetId == "vis_enthalpy" || questionId.startsWith("q_vis_enthalpy") ->
            if (isArabic) "مخطط الطاقة مع العامل الحفاز" else "Reaction Energy Diagram (Catalyst)"
        visualAssetId == "vis_heating" || questionId.startsWith("q_vis_heating") ->
            if (isArabic) "منحنى تسخين الماء (0°م و 100°م)" else "Water Heating Curve (0°C & 100°C)"
        visualAssetId == "vis_mole" || questionId.startsWith("q_vis_mole") ->
            if (isArabic) "جسر المول والحسابات الكيميائية" else "Stoichiometry Mole Bridge"
        visualAssetId == "vis_ph" || questionId.startsWith("q_vis_ph") ->
            if (isArabic) "مقياس pH (0–14) وألوان الكواشف" else "pH Scale (0–14) & Indicators"
        visualAssetId == "vis_boyle" || questionId.startsWith("q_vis_boyle") ->
            if (isArabic) "قانون بويل: مكبس الضغط والحجم" else "Boyle's Law Syringe: P₁V₁ = P₂V₂"
        visualAssetId == "vis_lattice" || questionId.startsWith("q_vis_lattice") ->
            if (isArabic) "الشبكة البلورية الأيونية مقابل الجزيئية" else "Ionic Crystal Lattice vs Molecular Solid"
        visualAssetId == "vis_equilibrium" || questionId.startsWith("q_vis_eq") ->
            if (isArabic) "اتزان لوشاتيليه: N₂O₄ ⇌ 2NO₂" else "Le Chatelier Equilibrium: N₂O₄ ⇌ 2NO₂"
        else -> defaultLabel
    }
    val bg = if (isDarkMode) Color(0xFF0E1F3E) else Color(0xFFF0FBFC)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.38f), RoundedCornerShape(14.dp))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            if (onOpenZoom != null) {
                Surface(
                    onClick = { onOpenZoom(resId, label) },
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (isArabic) "تكبير الشكل 🔍" else "Tap to Zoom 🔍",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
        Surface(
            onClick = { onOpenZoom?.invoke(resId, label) },
            enabled = onOpenZoom != null,
            color = Color.Transparent,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = resId),
                contentDescription = label,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(152.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .then(
                        if (onOpenZoom != null) {
                            Modifier.border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f), RoundedCornerShape(10.dp))
                        } else {
                            Modifier
                        }
                    )
            )
        }
    }
}

fun lessonVisualDiagramRes(lessonId: String): Int = when (lessonId) {
    "u1_l1" -> R.drawable.img_quiz_vis_02
    "u1_l2", "u1_l4" -> R.drawable.img_quiz_vis_01
    "u1_l3", "u1_l5" -> R.drawable.img_quiz_vis_03
    "u2_l1", "u2_l2", "u2_l3", "u2_l4" -> R.drawable.img_quiz_vis_04
    "u2_l5" -> R.drawable.img_quiz_vis_11
    "u3_l1", "u3_l2", "u3_l3", "u3_l4", "u3_l5" -> R.drawable.img_quiz_vis_08
    "u4_l1", "u4_l2", "u4_l4" -> R.drawable.img_quiz_vis_09
    "u4_l3", "u4_l5" -> R.drawable.img_quiz_vis_05
    "u5_l1" -> R.drawable.img_quiz_vis_10
    "u5_l2", "u5_l3" -> R.drawable.img_quiz_vis_06
    "u5_l4" -> R.drawable.img_quiz_vis_07
    "u5_l5" -> R.drawable.img_quiz_vis_12
    else -> R.drawable.img_quiz_vis_08
}

@Composable
fun ZoomableVisualDialog(
    resId: Int,
    title: String,
    isArabic: Boolean,
    onDismiss: () -> Unit
) {
    var scale by remember(resId) { mutableFloatStateOf(1f) }
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onDismiss) {
                        Text(if (isArabic) "إغلاق" else "Close")
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFFF8FAFC))
                ) {
                    Image(
                        painter = painterResource(id = resId),
                        contentDescription = title,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale
                            )
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(onClick = { scale = (scale - 0.5f).coerceAtLeast(1f) }) {
                        Text("−")
                    }
                    Text(
                        text = "${(scale * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(onClick = { scale = (scale + 0.5f).coerceAtMost(3f) }) {
                        Text("+")
                    }
                    OutlinedButton(onClick = { scale = 1f }) {
                        Text(if (isArabic) "إعادة" else "Reset")
                    }
                }
            }
        }
    }
}
