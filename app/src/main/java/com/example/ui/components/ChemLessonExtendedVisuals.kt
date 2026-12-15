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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
 * Interactive Digital Textbook Cover Banner shown at the top of each Lesson in LearnScreen.
 */
@Composable
fun LessonDigitalBookCover(
    lesson: LessonEntity,
    unitTitle: String,
    isArabic: Boolean,
    isDarkMode: Boolean,
    currentPage: Int,
    totalPages: Int,
    modifier: Modifier = Modifier
) {
    val coverRes = when (lesson.unitOrder) {
        1 -> R.drawable.img_ebook_cover_3d
        2 -> R.drawable.img_welcome_students_light_1796294246271
        3 -> R.drawable.img_lab_reaction_scene_1796293220984
        4 -> R.drawable.img_hijab_student_3d
        else -> R.drawable.img_lab_titration_3d
    }
    val overlay = if (isDarkMode) Color(0xFF0A1931).copy(alpha = 0.72f) else Color(0xFF0F2942).copy(alpha = 0.58f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(132.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.40f), RoundedCornerShape(18.dp))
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
                        listOf(overlay, overlay.copy(alpha = 0.35f))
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
                Surface(
                    color = Color.Black.copy(alpha = 0.45f),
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
 * Scientific Visual Diagram Card attached to visual analysis questions inside QuizScreen.
 */
@Composable
fun QuizVisualDiagramCard(
    questionId: String,
    isArabic: Boolean,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val visualTag = when {
        questionId.startsWith("q_vis_vsepr") -> "VSEPR"
        questionId.startsWith("q_vis_titration") -> "TITRATION"
        questionId.startsWith("q_vis_enthalpy") -> "ENTHALPY"
        questionId.startsWith("q_vis_heating") -> "HEATING"
        questionId.startsWith("q_vis_bohr") -> "BOHR"
        else -> return
    }
    val label = when (visualTag) {
        "VSEPR" -> if (isArabic) "نموذج VSEPR: جزيء الماء المنحني (104.5°)" else "VSEPR Diagram: Water Bent 104.5°"
        "TITRATION" -> if (isArabic) "منحنى المعايرة: HCl + NaOH" else "Titration Curve: HCl + NaOH"
        "ENTHALPY" -> if (isArabic) "مخطط الطاقة مع المحفز" else "Reaction Energy Diagram (Catalyst)"
        "HEATING" -> if (isArabic) "منحنى تسخين الماء (0°م و 100°م)" else "Water Heating Curve (0°C & 100°C)"
        else -> if (isArabic) "توزيع مستويات بور (2, 8, 1)" else "Bohr Shell Diagram (2, 8, 1)"
    }
    val bg = if (isDarkMode) Color(0xFF0E1F3E) else Color(0xFFF0FBFC)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .semantics { contentDescription = label }
        ) {
            val w = size.width
            val h = size.height
            val axisCol = if (isDarkMode) Color(0xFF94A3B8) else Color(0xFF334155)
            when (visualTag) {
                "VSEPR" -> {
                    val cx = w / 2f
                    val cy = h * 0.42f
                    drawCircle(Color(0xFFEF4444), radius = 20f, center = Offset(cx, cy))
                    drawCircle(Color(0xFF38BDF8), radius = 12f, center = Offset(cx - 56f, cy + 44f))
                    drawCircle(Color(0xFF38BDF8), radius = 12f, center = Offset(cx + 56f, cy + 44f))
                    drawLine(axisCol, Offset(cx, cy), Offset(cx - 56f, cy + 44f), strokeWidth = 5f)
                    drawLine(axisCol, Offset(cx, cy), Offset(cx + 56f, cy + 44f), strokeWidth = 5f)
                    // Lone pairs on oxygen
                    drawCircle(ChemGold, radius = 5f, center = Offset(cx - 12f, cy - 28f))
                    drawCircle(ChemGold, radius = 5f, center = Offset(cx + 12f, cy - 28f))
                }
                "TITRATION" -> {
                    drawLine(axisCol, Offset(36f, 10f), Offset(36f, h - 16f), strokeWidth = 3f)
                    drawLine(axisCol, Offset(36f, h - 16f), Offset(w - 20f, h - 16f), strokeWidth = 3f)
                    val p = Path().apply {
                        moveTo(40f, h * 0.80f)
                        cubicTo(w * 0.45f, h * 0.78f, w * 0.47f, h * 0.72f, w * 0.52f, h * 0.48f)
                        cubicTo(w * 0.57f, h * 0.22f, w * 0.60f, h * 0.16f, w - 24f, h * 0.15f)
                    }
                    drawPath(p, Color(0xFF00A896), style = Stroke(5f))
                    drawCircle(Color(0xFFEC4899), radius = 7f, center = Offset(w * 0.52f, h * 0.48f))
                }
                "ENTHALPY" -> {
                    drawLine(axisCol, Offset(36f, 10f), Offset(36f, h - 16f), strokeWidth = 3f)
                    drawLine(axisCol, Offset(36f, h - 16f), Offset(w - 20f, h - 16f), strokeWidth = 3f)
                    val uncat = Path().apply {
                        moveTo(44f, h * 0.52f)
                        quadraticTo(w * 0.48f, h * 0.04f, w - 28f, h * 0.78f)
                    }
                    val cat = Path().apply {
                        moveTo(44f, h * 0.52f)
                        quadraticTo(w * 0.48f, h * 0.26f, w - 28f, h * 0.78f)
                    }
                    drawPath(uncat, Color(0xFFEF4444), style = Stroke(4f))
                    drawPath(
                        cat,
                        ChemEmerald,
                        style = Stroke(4f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)))
                    )
                }
                "HEATING" -> {
                    drawLine(axisCol, Offset(36f, 10f), Offset(36f, h - 16f), strokeWidth = 3f)
                    drawLine(axisCol, Offset(36f, h - 16f), Offset(w - 20f, h - 16f), strokeWidth = 3f)
                    val pts = listOf(
                        Offset(42f, h * 0.80f), Offset(w * 0.28f, h * 0.62f), Offset(w * 0.46f, h * 0.62f),
                        Offset(w * 0.62f, h * 0.32f), Offset(w * 0.80f, h * 0.32f), Offset(w - 24f, h * 0.14f)
                    )
                    for (i in 0 until pts.size - 1) {
                        drawLine(if (pts[i].y == pts[i + 1].y) ChemAmber else Color(0xFF0EA5E9), pts[i], pts[i + 1], strokeWidth = 5f)
                    }
                }
                else -> { // BOHR 2,8,1
                    val cx = w / 2f
                    val cy = h / 2f
                    drawCircle(Color(0xFFEF4444), radius = 12f, center = Offset(cx, cy))
                    listOf(22f to 2, 36f to 8, 50f to 1).forEach { (r, eCount) ->
                        drawCircle(axisCol.copy(alpha = 0.5f), radius = r, center = Offset(cx, cy), style = Stroke(2f))
                        for (k in 0 until eCount) {
                            val angle = (2 * PI * k / eCount).toFloat()
                            drawCircle(Color(0xFF00B4D8), radius = 4.5f, center = Offset(cx + cos(angle) * r, cy + sin(angle) * r))
                        }
                    }
                }
            }
        }
    }
}
