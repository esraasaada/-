package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonEntity
import com.example.data.local.UnitEntity
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemBaseBlue
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private enum class ChemistryTopicVisual {
    ISOTOPES_NUCLEUS,
    ELECTRON_SHELLS,
    PERIODIC_TRENDS,
    IONIC_COVALENT_BONDING,
    BALANCING_MOLE_SCALE,
    PH_INDICATORS_SPECTRUM,
    VINEGAR_BAKING_SODA_ENDOTHERMIC
}

private fun resolveVisualType(lesson: LessonEntity): ChemistryTopicVisual {
    return when (lesson.id) {
        "u1_l1" -> ChemistryTopicVisual.ISOTOPES_NUCLEUS
        "u1_l2" -> ChemistryTopicVisual.ELECTRON_SHELLS
        "u1_l3" -> ChemistryTopicVisual.PERIODIC_TRENDS
        "u2_l1" -> ChemistryTopicVisual.IONIC_COVALENT_BONDING
        "u3_l1" -> ChemistryTopicVisual.BALANCING_MOLE_SCALE
        "u4_l1" -> ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
        "u4_l2" -> ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC
        else -> {
            val combined = "${lesson.unitId} ${lesson.titleEn} ${lesson.keyEquation}".lowercase()
            when {
                "ph" in combined || "indicator" in combined || "acid" in combined || "base" in combined ->
                    ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
                "vinegar" in combined || "nahco" in combined || "co2" in combined ->
                    ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC
                "unit_4" in lesson.unitId -> ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
                "bond" in combined || "ionic" in combined || "covalent" in combined || "unit_2" in lesson.unitId ->
                    ChemistryTopicVisual.IONIC_COVALENT_BONDING
                "mole" in combined || "balanc" in combined || "stoich" in combined || "unit_3" in lesson.unitId ->
                    ChemistryTopicVisual.BALANCING_MOLE_SCALE
                "trend" in combined || "electroneg" in combined -> ChemistryTopicVisual.PERIODIC_TRENDS
                "electron" in combined || "valence" in combined || "orbital" in combined ->
                    ChemistryTopicVisual.ELECTRON_SHELLS
                else -> ChemistryTopicVisual.ISOTOPES_NUCLEUS
            }
        }
    }
}

private fun topicVisualDescription(type: ChemistryTopicVisual, isArabic: Boolean): String = when (type) {
    ChemistryTopicVisual.ISOTOPES_NUCLEUS -> if (isArabic) {
        "رسم علمي لنظيري الكربون 12 والكربون 14 يوضح البروتونات والنيوترونات في النواة والإلكترونات المدارية"
    } else {
        "Scientific illustration comparing Carbon-12 and Carbon-14 isotopes with protons, neutrons, and orbiting electrons"
    }
    ChemistryTopicVisual.ELECTRON_SHELLS -> if (isArabic) {
        "رسم تفاعلي لمستويات الطاقة وتوزيع إلكترونات التكافؤ لذرة الصوديوم والأكسجين"
    } else {
        "Animated Bohr energy shell diagram highlighting inner shells and outer valence electrons"
    }
    ChemistryTopicVisual.PERIODIC_TRENDS -> if (isArabic) {
        "رسم يوضح تدرج نصف القطر الذري وتزايد السالبية الكهربائية عبر عناصر الدورة الثانية"
    } else {
        "Periodic trend visual showing shrinking atomic radius and rising electronegativity from Li to F"
    }
    ChemistryTopicVisual.IONIC_COVALENT_BONDING -> if (isArabic) {
        "مقارنة بصرية بين انتقال الإلكترون في الرابطة الأيونية NaCl ومشاركة الأزواج في الرابطة التساهمية H2O"
    } else {
        "Visual comparison between ionic electron transfer in NaCl and shared covalent electron pairs in H2O"
    }
    ChemistryTopicVisual.BALANCING_MOLE_SCALE -> if (isArabic) {
        "ميزان حفظ الكتلة للمعادلة الموزونة ومفهوم المول الكيميائي"
    } else {
        "Conservation of mass chemical balance diagram showing balanced H2 and O2 forming H2O"
    }
    ChemistryTopicVisual.PH_INDICATORS_SPECTRUM -> if (isArabic) {
        "مقياس الرقم الهيدروجيني pH مع أنابيب اختبار بألوان كاشف الملفوف الأحمر في الحمض والمتعادل والقاعدة"
    } else {
        "0 to 14 pH spectrum bar with glowing test tubes showing red, violet, and turquoise indicator shifts"
    }
    ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC -> if (isArabic) {
        "دورق مخروطي يتفاعل فيه الخل والبيكربونات مع تصاعد فقاعات CO2 وانتفاخ البالون وانخفاض الحرارة"
    } else {
        "Erlenmeyer flask vinegar and baking soda reaction bubbling CO2 gas into a balloon with cooling thermometer"
    }
}

private fun topicVisualBadges(type: ChemistryTopicVisual, isArabic: Boolean): Pair<String, String> = when (type) {
    ChemistryTopicVisual.ISOTOPES_NUCLEUS ->
        if (isArabic) "نظيرا الكربون: ¹²C و ¹⁴C" to "6 p⁺ | 6 vs 8 n⁰"
        else "Isotopes: ¹²₆C vs ¹⁴₆C" to "6 p⁺ | 6 vs 8 n⁰"
    ChemistryTopicVisual.ELECTRON_SHELLS ->
        if (isArabic) "مستويات الطاقة وإلكترون التكافؤ" to "Na: 2, 8, 1"
        else "Energy Shells & Valence e⁻" to "Na: 2, 8, 1"
    ChemistryTopicVisual.PERIODIC_TRENDS ->
        if (isArabic) "الدورة 2: نصف القطر ↓ السالبية ↑" to "Li → C → O → F"
        else "Period 2: Radius ↓ | EN ↑" to "Li → C → O → F"
    ChemistryTopicVisual.IONIC_COVALENT_BONDING ->
        if (isArabic) "انتقال أيوني مقابل مشاركة تساهمية" to "Na⁺Cl⁻ | H₂O"
        else "Ionic Transfer vs Covalent Share" to "Na⁺Cl⁻ | H₂O"
    ChemistryTopicVisual.BALANCING_MOLE_SCALE ->
        if (isArabic) "ميزان حفظ الكتلة والمول" to "2H₂ + O₂ → 2H₂O"
        else "Mass Balance & Mole Concept" to "2H₂ + O₂ → 2H₂O"
    ChemistryTopicVisual.PH_INDICATORS_SPECTRUM ->
        if (isArabic) "مقياس pH وألوان الكاشف" to "Acid | Neutral | Base"
        else "pH Scale & Indicator Colors" to "pH 2.5 | 7.0 | 9.3"
    ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC ->
        if (isArabic) "تفاعل ماص للحرارة وتصاعد CO₂" to "CO₂↑ • ΔT < 0"
        else "Endothermic CO₂ Evolution" to "CO₂↑ • ΔT < 0"
}

@Composable
fun LessonTopicIllustration(
    lesson: LessonEntity,
    isArabic: Boolean,
    isDarkMode: Boolean,
    animationsEnabled: Boolean,
    height: Dp = 176.dp,
    compact: Boolean = false,
    modifier: Modifier = Modifier
) {
    val visualType = resolveVisualType(lesson)
    val a11yDesc = topicVisualDescription(visualType, isArabic)
    val (captionTitle, captionFormula) = topicVisualBadges(visualType, isArabic)

    val phase = if (animationsEnabled) {
        val inf = rememberInfiniteTransition(label = "lesson_visual_${lesson.id}")
        val animated by inf.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 6500, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "lesson_phase"
        )
        animated
    } else {
        0.7f
    }

    val canvasBg = if (isDarkMode) {
        Brush.linearGradient(listOf(Color(0xFF0A1632), Color(0xFF122347)))
    } else {
        Brush.linearGradient(listOf(Color(0xFFEAF9FB), Color(0xFFF3EEFF)))
    }
    val borderColor = if (isDarkMode) Color(0xFF284375) else Color(0xFFB5DEE6)
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(if (compact) 14.dp else 18.dp))
            .background(canvasBg)
            .border(1.dp, borderColor, RoundedCornerShape(if (compact) 14.dp else 18.dp))
            .semantics { contentDescription = a11yDesc }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (visualType) {
                ChemistryTopicVisual.ISOTOPES_NUCLEUS ->
                    drawIsotopesScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.ELECTRON_SHELLS ->
                    drawElectronShellsScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.PERIODIC_TRENDS ->
                    drawPeriodicTrendsScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.IONIC_COVALENT_BONDING ->
                    drawBondingScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.BALANCING_MOLE_SCALE ->
                    drawBalancingScaleScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.PH_INDICATORS_SPECTRUM ->
                    drawPhIndicatorsScene(phase, isDarkMode, primary, secondary)
                ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC ->
                    drawVinegarReactionScene(phase, isDarkMode, primary, secondary, tertiary)
            }
        }

        if (!compact) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = captionTitle,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = captionFormula,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawIsotopesScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val centers = listOf(Offset(size.width * 0.28f, size.height * 0.45f), Offset(size.width * 0.72f, size.height * 0.45f))
    val orbitColor = if (isDark) Color(0xFF476EA8) else Color(0xFF7CAEC4)

    centers.forEachIndexed { atomIdx, center ->
        val rInner = size.minDimension * 0.19f
        val rOuter = size.minDimension * 0.30f
        drawCircle(orbitColor, radius = rInner, center = center, style = Stroke(2f))
        drawCircle(orbitColor.copy(alpha = 0.7f), radius = rOuter, center = center, style = Stroke(2f))

        // Nucleus cluster (more neutrons in C-14 on the right)
        val nucleonCount = if (atomIdx == 0) 6 else 8
        for (i in 0 until nucleonCount) {
            val ang = i * (2f * PI.toFloat() / nucleonCount) + phase * 0.1f
            val dist = if (i % 2 == 0) 7f else 13f
            val pos = Offset(center.x + cos(ang) * dist, center.y + sin(ang) * dist)
            drawCircle(
                color = if (i % 2 == 0) secondary else primary,
                radius = 6f,
                center = pos
            )
        }

        // Orbiting electrons
        for (e in 0 until 2) {
            val a = phase + e * PI.toFloat()
            drawCircle(
                color = tertiary,
                radius = 4.8f,
                center = Offset(center.x + cos(a) * rInner, center.y + sin(a) * rInner)
            )
        }
        for (e in 0 until 4) {
            val a = -phase * 0.7f + e * (PI.toFloat() / 2f)
            drawCircle(
                color = primary,
                radius = 5.2f,
                center = Offset(center.x + cos(a) * rOuter, center.y + sin(a) * rOuter)
            )
        }
    }
}

private fun DrawScope.drawElectronShellsScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val c = Offset(size.width * 0.5f, size.height * 0.45f)
    val radii = listOf(size.minDimension * 0.14f, size.minDimension * 0.25f, size.minDimension * 0.36f)
    val ringColor = if (isDark) Color(0xFF476EA8) else Color(0xFF7CB8C8)

    // Glowing core
    drawCircle(
        brush = Brush.radialGradient(listOf(secondary, secondary.copy(alpha = 0.25f)), center = c, radius = 34f),
        radius = 28f,
        center = c
    )
    drawCircle(secondary, radius = 14f, center = c)

    val counts = listOf(2, 8, 1)
    radii.forEachIndexed { shellIdx, r ->
        drawCircle(
            color = if (shellIdx == 2) primary else ringColor,
            radius = r,
            center = c,
            style = Stroke(width = if (shellIdx == 2) 3f else 2f)
        )
        val n = counts[shellIdx]
        val speed = if (shellIdx % 2 == 0) 1f else -0.65f
        for (e in 0 until n) {
            val ang = phase * speed + e * (2f * PI.toFloat() / n)
            val ex = c.x + cos(ang) * r
            val ey = c.y + sin(ang) * r
            val eColor = if (shellIdx == 2) Color(0xFFF59E0B) else tertiary
            drawCircle(eColor.copy(alpha = 0.32f), radius = if (shellIdx == 2) 11f else 7f, center = Offset(ex, ey))
            drawCircle(eColor, radius = if (shellIdx == 2) 6f else 4.2f, center = Offset(ex, ey))
        }
    }
}

private fun DrawScope.drawPeriodicTrendsScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val y = size.height * 0.44f
    val xs = listOf(0.18f, 0.40f, 0.62f, 0.83f)
    val radii = listOf(30f, 23f, 18f, 14f)
    val colors = listOf(tertiary, primary, secondary, ChemAcidRed)

    // Electronegativity arrow bar across top
    drawLine(
        brush = Brush.horizontalGradient(listOf(primary, secondary, ChemAcidRed)),
        start = Offset(size.width * 0.14f, size.height * 0.17f),
        end = Offset(size.width * 0.86f, size.height * 0.17f),
        strokeWidth = 5f
    )
    // Arrow head
    drawLine(
        color = ChemAcidRed,
        start = Offset(size.width * 0.86f, size.height * 0.17f),
        end = Offset(size.width * 0.83f, size.height * 0.13f),
        strokeWidth = 4f
    )
    drawLine(
        color = ChemAcidRed,
        start = Offset(size.width * 0.86f, size.height * 0.17f),
        end = Offset(size.width * 0.83f, size.height * 0.21f),
        strokeWidth = 4f
    )

    xs.forEachIndexed { idx, xf ->
        val pulse = 1f + sin(phase + idx) * 0.05f
        val r = radii[idx] * (size.minDimension / 240f).coerceIn(0.8f, 1.3f) * pulse
        val center = Offset(size.width * xf, y)
        drawCircle(
            brush = Brush.radialGradient(listOf(Color.White.copy(alpha = 0.7f), colors[idx]), center = Offset(center.x - r * 0.25f, center.y - r * 0.25f), radius = r * 1.4f),
            radius = r,
            center = center
        )
        drawCircle(
            color = if (isDark) Color.White.copy(alpha = 0.2f) else Color.Black.copy(alpha = 0.1f),
            radius = r,
            center = center,
            style = Stroke(1.8f)
        )
    }
}

private fun DrawScope.drawBondingScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val midX = size.width * 0.5f
    val dividerColor = if (isDark) Color.White.copy(alpha = 0.18f) else Color(0xFF9AC5D1)
    drawLine(dividerColor, Offset(midX, size.height * 0.14f), Offset(midX, size.height * 0.78f), strokeWidth = 2f)

    // Left: Ionic transfer Na+ -> Cl-
    val na = Offset(size.width * 0.16f, size.height * 0.45f)
    val cl = Offset(size.width * 0.36f, size.height * 0.45f)
    drawCircle(secondary, radius = 19f, center = na)
    drawCircle(ChemEmerald, radius = 25f, center = cl)
    // Electron hopping from Na to Cl
    val hop = ((sin(phase) + 1f) / 2f)
    val ex = na.x + (cl.x - na.x) * hop
    val ey = na.y - sin(hop * PI.toFloat()) * 26f
    drawCircle(ChemAmber, radius = 6f, center = Offset(ex, ey))

    // Right: Covalent H2O molecule
    val oPos = Offset(size.width * 0.75f, size.height * 0.36f)
    val h1 = Offset(size.width * 0.65f, size.height * 0.57f)
    val h2 = Offset(size.width * 0.85f, size.height * 0.57f)
    drawLine(tertiary, oPos, h1, strokeWidth = 6f)
    drawLine(tertiary, oPos, h2, strokeWidth = 6f)
    drawCircle(ChemAcidRed, radius = 21f, center = oPos)
    drawCircle(primary, radius = 13f, center = h1)
    drawCircle(primary, radius = 13f, center = h2)
    // Shared electron cloud glow
    val pulseR = 9f + sin(phase * 2f) * 2f
    drawCircle(Color(0xFF38BDF8).copy(alpha = 0.55f), radius = pulseR, center = Offset((oPos.x + h1.x) / 2f, (oPos.y + h1.y) / 2f))
    drawCircle(Color(0xFF38BDF8).copy(alpha = 0.55f), radius = pulseR, center = Offset((oPos.x + h2.x) / 2f, (oPos.y + h2.y) / 2f))
}

private fun DrawScope.drawBalancingScaleScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val cx = size.width * 0.5f
    val beamY = size.height * 0.34f
    val tilt = sin(phase * 0.8f) * 4f // almost level balanced beam
    val metalColor = if (isDark) Color(0xFFB5C7E8) else Color(0xFF355175)

    // Fulcrum & beam
    drawLine(metalColor, Offset(cx, beamY), Offset(cx, size.height * 0.74f), strokeWidth = 5f)
    drawLine(metalColor, Offset(cx - 50f, size.height * 0.74f), Offset(cx + 50f, size.height * 0.74f), strokeWidth = 6f)
    drawLine(metalColor, Offset(size.width * 0.22f, beamY + tilt), Offset(size.width * 0.78f, beamY - tilt), strokeWidth = 5f)

    // Left pan: 2 H2 + O2
    val lp = Offset(size.width * 0.25f, beamY + 48f + tilt)
    drawLine(metalColor.copy(alpha = 0.7f), Offset(size.width * 0.22f, beamY + tilt), Offset(lp.x - 24f, lp.y), strokeWidth = 2f)
    drawLine(metalColor.copy(alpha = 0.7f), Offset(size.width * 0.22f, beamY + tilt), Offset(lp.x + 24f, lp.y), strokeWidth = 2f)
    drawLine(primary, Offset(lp.x - 36f, lp.y), Offset(lp.x + 36f, lp.y), strokeWidth = 5f)
    drawCircle(tertiary, radius = 9f, center = Offset(lp.x - 18f, lp.y - 12f))
    drawCircle(tertiary, radius = 9f, center = Offset(lp.x - 4f, lp.y - 12f))
    drawCircle(ChemAcidRed, radius = 12f, center = Offset(lp.x + 18f, lp.y - 14f))

    // Right pan: 2 H2O
    val rp = Offset(size.width * 0.75f, beamY + 48f - tilt)
    drawLine(metalColor.copy(alpha = 0.7f), Offset(size.width * 0.78f, beamY - tilt), Offset(rp.x - 24f, rp.y), strokeWidth = 2f)
    drawLine(metalColor.copy(alpha = 0.7f), Offset(size.width * 0.78f, beamY - tilt), Offset(rp.x + 24f, rp.y), strokeWidth = 2f)
    drawLine(secondary, Offset(rp.x - 36f, rp.y), Offset(rp.x + 36f, rp.y), strokeWidth = 5f)
    drawCircle(ChemAcidRed, radius = 12f, center = Offset(rp.x, rp.y - 18f))
    drawCircle(tertiary, radius = 8f, center = Offset(rp.x - 13f, rp.y - 9f))
    drawCircle(tertiary, radius = 8f, center = Offset(rp.x + 13f, rp.y - 9f))
}

private fun DrawScope.drawPhIndicatorsScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color
) {
    // 0-14 Spectrum Bar
    val barY = size.height * 0.16f
    drawRoundRect(
        brush = Brush.horizontalGradient(listOf(ChemAcidRed, Color(0xFFF59E0B), secondary, primary, ChemBaseBlue)),
        topLeft = Offset(size.width * 0.10f, barY),
        size = Size(size.width * 0.80f, 14f),
        cornerRadius = CornerRadius(8f, 8f)
    )

    // 3 glowing test tubes: Acid (Red/Pink), Neutral (Violet), Base (Turquoise)
    val tubeColors = listOf(ChemAcidRed, secondary, primary)
    val tubeX = listOf(0.24f, 0.50f, 0.76f)
    val glassStroke = if (isDark) Color(0xFFD5E8FF) else Color(0xFF476C8A)
    tubeX.forEachIndexed { idx, xf ->
        val x = size.width * xf
        val topY = size.height * 0.30f
        val botY = size.height * 0.74f
        val w = 34f
        val wave = sin(phase * 1.5f + idx) * 2.5f
        drawRoundRect(
            color = tubeColors[idx].copy(alpha = 0.85f),
            topLeft = Offset(x - w / 2f + 2f, topY + 26f + wave),
            size = Size(w - 4f, botY - (topY + 26f + wave)),
            cornerRadius = CornerRadius(12f, 12f)
        )
        drawRoundRect(
            color = glassStroke,
            topLeft = Offset(x - w / 2f, topY),
            size = Size(w, botY - topY),
            cornerRadius = CornerRadius(14f, 14f),
            style = Stroke(3f)
        )
    }
}

private fun DrawScope.drawVinegarReactionScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val cx = size.width * 0.45f
    val flaskBot = size.height * 0.76f
    val flaskTop = size.height * 0.38f
    val glassStroke = if (isDark) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)

    // Balloon inflating gently
    val bPulse = 1f + sin(phase * 1.5f) * 0.08f
    drawOval(
        brush = Brush.radialGradient(listOf(secondary.copy(alpha = 0.9f), secondary)),
        topLeft = Offset(cx - 26f * bPulse, size.height * 0.08f),
        size = Size(52f * bPulse, 48f * bPulse)
    )

    // Flask liquid + rising bubbles
    val liqPath = Path().apply {
        moveTo(cx - 32f, size.height * 0.56f)
        lineTo(cx + 32f, size.height * 0.56f)
        lineTo(cx + 50f, flaskBot)
        lineTo(cx - 50f, flaskBot)
        close()
    }
    drawPath(liqPath, Brush.verticalGradient(listOf(primary.copy(alpha = 0.72f), tertiary.copy(alpha = 0.86f))))

    for (b in 0 until 6) {
        val frac = ((phase / (2f * PI.toFloat())) + b * 0.16f) % 1f
        val by = flaskBot - frac * (flaskBot - size.height * 0.45f)
        val bx = cx + sin(b * 2.1f + phase) * 20f * (1f - frac * 0.5f)
        drawCircle(Color.White.copy(alpha = 0.85f), radius = 4f, center = Offset(bx, by))
    }

    val flaskPath = Path().apply {
        moveTo(cx - 12f, flaskTop)
        lineTo(cx - 12f, size.height * 0.48f)
        lineTo(cx - 52f, flaskBot)
        lineTo(cx + 52f, flaskBot)
        lineTo(cx + 12f, size.height * 0.48f)
        lineTo(cx + 12f, flaskTop)
    }
    drawPath(flaskPath, glassStroke, style = Stroke(3.2f))

    // Cooling Thermometer on the right
    val tx = size.width * 0.74f
    drawRoundRect(
        color = glassStroke,
        topLeft = Offset(tx - 6f, size.height * 0.24f),
        size = Size(12f, size.height * 0.46f),
        cornerRadius = CornerRadius(6f, 6f),
        style = Stroke(2.5f)
    )
    drawCircle(Color(0xFF0EA5E9), radius = 11f, center = Offset(tx, size.height * 0.70f))
    drawRect(
        color = Color(0xFF0EA5E9),
        topLeft = Offset(tx - 3f, size.height * 0.46f),
        size = Size(6f, size.height * 0.24f)
    )
}

@Composable
fun UnitTopicIllustration(
    unit: UnitEntity,
    isArabic: Boolean,
    isDarkMode: Boolean,
    animationsEnabled: Boolean,
    height: Dp = 76.dp,
    modifier: Modifier = Modifier
) {
    val visualType = when (unit.id) {
        "unit_1" -> ChemistryTopicVisual.ELECTRON_SHELLS
        "unit_2" -> ChemistryTopicVisual.IONIC_COVALENT_BONDING
        "unit_3" -> ChemistryTopicVisual.BALANCING_MOLE_SCALE
        "unit_4" -> ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
        else -> {
            val text = "${unit.titleEn} ${unit.formulaBadge}".lowercase()
            when {
                "ph" in text || "acid" in text || "co2" in text -> ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
                "mole" in text || "balanc" in text -> ChemistryTopicVisual.BALANCING_MOLE_SCALE
                "bond" in text || "h2o" in text || "nacl" in text -> ChemistryTopicVisual.IONIC_COVALENT_BONDING
                else -> ChemistryTopicVisual.PERIODIC_TRENDS
            }
        }
    }
    val syntheticLesson = LessonEntity(
        id = "unit_preview_${unit.id}",
        unitId = unit.id,
        unitOrder = unit.orderIndex,
        lessonOrder = 1,
        titleEn = unit.titleEn,
        titleAr = unit.titleAr,
        objectivesEn = "",
        objectivesAr = "",
        vocabularyEn = "",
        vocabularyAr = "",
        summaryEn = unit.summaryEn,
        summaryAr = unit.summaryAr,
        contentEn = "",
        contentAr = "",
        keyEquation = unit.formulaBadge,
        reviewEn = "",
        reviewAr = "",
        activityPromptEn = "",
        activityPromptAr = "",
        activityQuestionEn = "",
        activityQuestionAr = "",
        activityOptionsEn = "",
        activityOptionsAr = "",
        activityCorrectIndex = 0
    )
    val a11y = topicVisualDescription(visualType, isArabic)
    LessonTopicIllustration(
        lesson = syntheticLesson,
        isArabic = isArabic,
        isDarkMode = isDarkMode,
        animationsEnabled = animationsEnabled,
        height = height,
        compact = true,
        modifier = modifier.semantics { contentDescription = a11y }
    )
}

@Composable
fun AchievementBadgeEmblem(
    badgeId: String,
    isUnlocked: Boolean,
    modifier: Modifier = Modifier
) {
    val (accent, icon, desc) = when (badgeId) {
        "investigation_planner" -> Triple(Color(0xFF008B84), Icons.Default.EditNote, "Investigation Planner Emblem")
        "lab_explorer" -> Triple(Color(0xFF0EA5E9), Icons.Default.Science, "Lab Explorer Emblem")
        "safety_champion" -> Triple(ChemEmerald, Icons.Default.HealthAndSafety, "Safety Champion Emblem")
        "reaction_expert" -> Triple(Color(0xFF7C3AED), Icons.Default.Psychology, "Reaction Expert Emblem")
        "unit_star" -> Triple(ChemGold, Icons.Default.Star, "Unit Star Emblem")
        "report_author" -> Triple(Color(0xFFD97706), Icons.Default.Description, "Lab Chronicler Emblem")
        else -> Triple(ChemGold, Icons.Default.AssignmentTurnedIn, "Chemistry Achievement Emblem")
    }
    val ringColor = if (isUnlocked) accent else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
    val fillBrush = if (isUnlocked) {
        Brush.radialGradient(listOf(accent.copy(alpha = 0.28f), accent.copy(alpha = 0.10f)))
    } else {
        Brush.radialGradient(
            listOf(
                MaterialTheme.colorScheme.surfaceVariant,
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            )
        )
    }

    Box(
        modifier = modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(fillBrush)
            .border(2.dp, ringColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isUnlocked) icon else Icons.Default.Lock,
            contentDescription = if (isUnlocked) desc else "Locked $desc",
            tint = if (isUnlocked) accent else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(26.dp)
        )
    }
}
