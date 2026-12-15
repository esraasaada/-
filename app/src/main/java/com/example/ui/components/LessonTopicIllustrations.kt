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
    VSEPR_SHAPES_3D,
    METALLIC_HBOND_NETWORK,
    BALANCING_MOLE_SCALE,
    FIVE_REACTION_TYPES,
    MOLE_STOICH_BRIDGE,
    PH_INDICATORS_SPECTRUM,
    VINEGAR_BAKING_SODA_ENDOTHERMIC,
    TITRATION_BURETTE_MOLARITY,
    GAS_KMT_BOYLE,
    ENTHALPY_EXO_ENDO,
    CATALYST_KINETICS
}

private fun resolveVisualType(lesson: LessonEntity): ChemistryTopicVisual {
    return when (lesson.id) {
        "u1_l1" -> ChemistryTopicVisual.ISOTOPES_NUCLEUS
        "u1_l2" -> ChemistryTopicVisual.ELECTRON_SHELLS
        "u1_l3" -> ChemistryTopicVisual.PERIODIC_TRENDS
        "u2_l1" -> ChemistryTopicVisual.IONIC_COVALENT_BONDING
        "u2_l2" -> ChemistryTopicVisual.VSEPR_SHAPES_3D
        "u2_l3" -> ChemistryTopicVisual.METALLIC_HBOND_NETWORK
        "u3_l1" -> ChemistryTopicVisual.BALANCING_MOLE_SCALE
        "u3_l2" -> ChemistryTopicVisual.FIVE_REACTION_TYPES
        "u3_l3" -> ChemistryTopicVisual.MOLE_STOICH_BRIDGE
        "u4_l1" -> ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
        "u4_l2" -> ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC
        "u4_l3" -> ChemistryTopicVisual.TITRATION_BURETTE_MOLARITY
        "u5_l1" -> ChemistryTopicVisual.GAS_KMT_BOYLE
        "u5_l2" -> ChemistryTopicVisual.ENTHALPY_EXO_ENDO
        "u5_l3" -> ChemistryTopicVisual.CATALYST_KINETICS
        else -> {
            val combined = "${lesson.unitId} ${lesson.titleEn} ${lesson.keyEquation}".lowercase()
            when {
                "catalyst" in combined || "collision" in combined || "surface" in combined ->
                    ChemistryTopicVisual.CATALYST_KINETICS
                "Δh" in combined || "enthalpy" in combined || "calorim" in combined ->
                    ChemistryTopicVisual.ENTHALPY_EXO_ENDO
                "unit_5" in lesson.unitId || "kelvin" in combined || "boyle" in combined || "kmt" in combined ->
                    ChemistryTopicVisual.GAS_KMT_BOYLE
                "titr" in combined || "m₁v₁" in combined || "dilut" in combined ->
                    ChemistryTopicVisual.TITRATION_BURETTE_MOLARITY
                "vinegar" in combined || "nahco" in combined || "co2" in combined ->
                    ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC
                "unit_4" in lesson.unitId || "ph" in combined || "indicator" in combined ->
                    ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
                "mole" in combined || "stoich" in combined || "6.022" in combined ->
                    ChemistryTopicVisual.MOLE_STOICH_BRIDGE
                "type" in combined || "precip" in combined || "classif" in combined ->
                    ChemistryTopicVisual.FIVE_REACTION_TYPES
                "unit_3" in lesson.unitId || "balanc" in combined ->
                    ChemistryTopicVisual.BALANCING_MOLE_SCALE
                "metallic" in combined || "hydrogen" in combined ->
                    ChemistryTopicVisual.METALLIC_HBOND_NETWORK
                "vsepr" in combined || "shape" in combined || "angle" in combined ->
                    ChemistryTopicVisual.VSEPR_SHAPES_3D
                "unit_2" in lesson.unitId || "bond" in combined || "ionic" in combined ->
                    ChemistryTopicVisual.IONIC_COVALENT_BONDING
                "trend" in combined || "electroneg" in combined ->
                    ChemistryTopicVisual.PERIODIC_TRENDS
                "electron" in combined || "valence" in combined ->
                    ChemistryTopicVisual.ELECTRON_SHELLS
                else -> ChemistryTopicVisual.ISOTOPES_NUCLEUS
            }
        }
    }
}

private fun topicVisualDescription(type: ChemistryTopicVisual, isArabic: Boolean): String = when (type) {
    ChemistryTopicVisual.ISOTOPES_NUCLEUS -> if (isArabic) {
        "رسم علمي لنظيري الكربون 12 والكربون 14 يوضح البروتونات والنيوترونات"
    } else {
        "Scientific illustration comparing Carbon-12 and Carbon-14 isotopes with protons and neutrons"
    }
    ChemistryTopicVisual.ELECTRON_SHELLS -> if (isArabic) {
        "رسم تفاعلي لمستويات الطاقة وتوزيع إلكترونات التكافؤ لذرة الصوديوم"
    } else {
        "Animated Bohr energy shell diagram highlighting inner shells and outer valence electrons"
    }
    ChemistryTopicVisual.PERIODIC_TRENDS -> if (isArabic) {
        "رسم يوضح تدرج نصف القطر الذري وتزايد السالبية الكهربائية"
    } else {
        "Periodic trend visual showing shrinking atomic radius and rising electronegativity"
    }
    ChemistryTopicVisual.IONIC_COVALENT_BONDING -> if (isArabic) {
        "مقارنة بصرية بين الرابطة الأيونية في NaCl والرابطة التساهمية في H2O"
    } else {
        "Visual comparison between ionic electron transfer in NaCl and covalent bonding in H2O"
    }
    ChemistryTopicVisual.VSEPR_SHAPES_3D -> if (isArabic) {
        "نماذج الأشكال الهندسية الفراغية VSEPR للجزيئات الخطية والمنحنية ورباعية الأوجه"
    } else {
        "3D VSEPR molecular geometry showing Linear 180, Bent 104.5, and Tetrahedral 109.5 shapes"
    }
    ChemistryTopicVisual.METALLIC_HBOND_NETWORK -> if (isArabic) {
        "بحر الإلكترونات في الروابط الفلزية وشبكة الروابط الهيدروجينية في الماء"
    } else {
        "Metallic sea of delocalized electrons alongside intermolecular hydrogen bonds in water"
    }
    ChemistryTopicVisual.BALANCING_MOLE_SCALE -> if (isArabic) {
        "ميزان حفظ الكتلة للمعادلة الموزونة 2H2 + O2 -> 2H2O"
    } else {
        "Conservation of mass chemical balance diagram showing balanced H2 and O2 forming H2O"
    }
    ChemistryTopicVisual.FIVE_REACTION_TYPES -> if (isArabic) {
        "تصنيف أنواع التفاعلات الخمسة وتكون راسب يوديد الرصاص الأصفر"
    } else {
        "Classification diagram of the 5 reaction types featuring colorful precipitate formation"
    }
    ChemistryTopicVisual.MOLE_STOICH_BRIDGE -> if (isArabic) {
        "جسر المول الكيميائي الذي يربط الكتلة بالجرام بعدد الجسيمات وحجم الغاز"
    } else {
        "Stoichiometry mole bridge linking mass in grams, moles n = m/M, and Avogadro particles"
    }
    ChemistryTopicVisual.PH_INDICATORS_SPECTRUM -> if (isArabic) {
        "مقياس الرقم الهيدروجيني pH مع أنابيب اختبار كاشف الملفوف الأحمر"
    } else {
        "0 to 14 pH spectrum bar with glowing indicator test tubes"
    }
    ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC -> if (isArabic) {
        "دورق الخل والبيكربونات مع انتفاخ البالون وانخفاض الحرارة"
    } else {
        "Erlenmeyer flask vinegar and baking soda reaction inflating balloon with cooling thermometer"
    }
    ChemistryTopicVisual.TITRATION_BURETTE_MOLARITY -> if (isArabic) {
        "جهاز السحاحة للمعايرة الحمضية القاعدية ونقطة التكافؤ الوردية"
    } else {
        "Precision titration burette dripping base into pink phenolphthalein endpoint flask"
    }
    ChemistryTopicVisual.GAS_KMT_BOYLE -> if (isArabic) {
        "مكبس قانون بويل وحركة جزيئات الغاز وفق نظرية الحركة الجزيئية"
    } else {
        "Boyle's Law compression piston and fast-moving Kinetic Molecular Theory gas particles"
    }
    ChemistryTopicVisual.ENTHALPY_EXO_ENDO -> if (isArabic) {
        "مقارنة مخططات المحتوى الحراري للتفاعل الطارد والماص للحرارة"
    } else {
        "Side-by-side Exothermic and Endothermic enthalpy profile diagrams"
    }
    ChemistryTopicVisual.CATALYST_KINETICS -> if (isArabic) {
        "منحنى خفض طاقة التنشيط Ea بوجود العامل الحفاز وتأثير مساحة السطح"
    } else {
        "Catalyzed versus uncatalyzed activation energy Ea curve and surface collision particles"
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
    ChemistryTopicVisual.VSEPR_SHAPES_3D ->
        if (isArabic) "الهندسة الفراغية VSEPR" to "180° | 104.5° | 109.5°"
        else "3D VSEPR Shapes" to "180° | 104.5° | 109.5°"
    ChemistryTopicVisual.METALLIC_HBOND_NETWORK ->
        if (isArabic) "الرابطة الفلزية والهيدروجينية" to "Cu⁺ + e⁻ | H₂O···H₂O"
        else "Metallic Sea & H-Bonds" to "M⁺ + e⁻ | δ⁺···δ⁻"
    ChemistryTopicVisual.BALANCING_MOLE_SCALE ->
        if (isArabic) "ميزان حفظ الكتلة" to "2H₂ + O₂ → 2H₂O"
        else "Law of Mass Balance" to "2H₂ + O₂ → 2H₂O"
    ChemistryTopicVisual.FIVE_REACTION_TYPES ->
        if (isArabic) "أنواع التفاعلات الخمسة" to "A+B→AB | PbI₂↓"
        else "5 Reaction Pathways" to "Synth | Decomp | Repl"
    ChemistryTopicVisual.MOLE_STOICH_BRIDGE ->
        if (isArabic) "جسر المول وأفوجادرو" to "n = m/M • 6.022×10²³"
        else "Stoichiometry Mole Bridge" to "n = m/M • 22.4 L/mol"
    ChemistryTopicVisual.PH_INDICATORS_SPECTRUM ->
        if (isArabic) "مقياس pH وألوان الكاشف" to "Acid | Neutral | Base"
        else "pH Scale & Indicator Colors" to "pH 2.5 | 7.0 | 9.3"
    ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC ->
        if (isArabic) "تفاعل ماص للحرارة وتصاعد CO₂" to "CO₂↑ • ΔT < 0"
        else "Endothermic CO₂ Evolution" to "CO₂↑ • ΔT < 0"
    ChemistryTopicVisual.TITRATION_BURETTE_MOLARITY ->
        if (isArabic) "المعايرة وقانون التخفيف" to "M₁V₁ = M₂V₂ • MₐVₐ"
        else "Burette Titration & M₁V₁" to "HCl + NaOH → NaCl"
    ChemistryTopicVisual.GAS_KMT_BOYLE ->
        if (isArabic) "الغازات وقانون بويل وشارل" to "P₁V₁ = P₂V₂ | V₁/T₁"
        else "Gas KMT, Boyle & Charles" to "P₁V₁ = P₂V₂ • T(K)"
    ChemistryTopicVisual.ENTHALPY_EXO_ENDO ->
        if (isArabic) "المحتوى الحراري ΔH" to "Exo ΔH<0 | Endo ΔH>0"
        else "Enthalpy Energy Profiles" to "q = m·c·ΔT"
    ChemistryTopicVisual.CATALYST_KINETICS ->
        if (isArabic) "سرعة التفاعل والحفاز" to "Ea↓ • Collision Rate↑"
        else "Rates & Catalyzed Ea" to "Ea(cat) < Ea(uncat)"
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
    val (captionTitle, captionFormula) = ChemLessonExtendedVisuals.extendedBadge(lesson.id, isArabic)
        ?: topicVisualBadges(visualType, isArabic)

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
            if (ChemLessonExtendedVisuals.isExtendedLesson(lesson.id)) {
                with(ChemLessonExtendedVisuals) {
                    drawExtendedLessonScene(lesson.id, phase, isDarkMode, primary, secondary, tertiary)
                }
                return@Canvas
            }
            when (visualType) {
                ChemistryTopicVisual.ISOTOPES_NUCLEUS ->
                    drawIsotopesScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.ELECTRON_SHELLS ->
                    drawElectronShellsScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.PERIODIC_TRENDS ->
                    drawPeriodicTrendsScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.IONIC_COVALENT_BONDING ->
                    drawBondingScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.VSEPR_SHAPES_3D ->
                    drawVsepr3DScene(phase, primary, secondary, tertiary)
                ChemistryTopicVisual.METALLIC_HBOND_NETWORK ->
                    drawMetallicHBondScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.BALANCING_MOLE_SCALE ->
                    drawBalancingScaleScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.FIVE_REACTION_TYPES ->
                    drawFiveReactionTypesScene(phase, primary, secondary, tertiary)
                ChemistryTopicVisual.MOLE_STOICH_BRIDGE ->
                    drawMoleBridgeScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.PH_INDICATORS_SPECTRUM ->
                    drawPhIndicatorsScene(phase, isDarkMode, primary, secondary)
                ChemistryTopicVisual.VINEGAR_BAKING_SODA_ENDOTHERMIC ->
                    drawVinegarReactionScene(phase, isDarkMode, primary, secondary, tertiary)
                ChemistryTopicVisual.TITRATION_BURETTE_MOLARITY ->
                    drawTitrationLessonScene(phase, isDarkMode, primary, secondary)
                ChemistryTopicVisual.GAS_KMT_BOYLE ->
                    drawGasKmtBoyleScene(phase, isDarkMode, primary, secondary)
                ChemistryTopicVisual.ENTHALPY_EXO_ENDO ->
                    drawEnthalpyExoEndoScene(isDarkMode, primary, secondary)
                ChemistryTopicVisual.CATALYST_KINETICS ->
                    drawGasEnergyScene(phase, isDarkMode, primary, secondary, tertiary)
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

private fun DrawScope.drawGasEnergyScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val frameStroke = if (isDark) Color(0xFF6BA6D8) else Color(0xFF2B5B84)
    // Left half: bouncing KMT gas particles inside box
    val boxLeft = size.width * 0.08f
    val boxTop = size.height * 0.16f
    val boxW = size.width * 0.36f
    val boxH = size.height * 0.58f
    drawRoundRect(
        color = frameStroke,
        topLeft = Offset(boxLeft, boxTop),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(12f, 12f),
        style = Stroke(3f)
    )
    for (p in 0 until 7) {
        val fx = ((sin(phase * 1.3f + p * 1.7f) + 1f) * 0.5f)
        val fy = ((cos(phase * 1.1f + p * 2.1f) + 1f) * 0.5f)
        val px = boxLeft + 14f + fx * (boxW - 28f)
        val py = boxTop + 14f + fy * (boxH - 28f)
        drawCircle(if (p % 2 == 0) primary else secondary, radius = 6.5f, center = Offset(px, py))
    }

    // Right half: Activation Energy Ea uncatalyzed vs catalyzed curves
    val startX = size.width * 0.52f
    val endX = size.width * 0.92f
    val baseL = size.height * 0.42f
    val baseR = size.height * 0.66f
    val uncatalyzed = Path().apply {
        moveTo(startX, baseL)
        cubicTo(
            startX + (endX - startX) * 0.35f, size.height * 0.08f,
            startX + (endX - startX) * 0.60f, size.height * 0.08f,
            endX, baseR
        )
    }
    val catalyzed = Path().apply {
        moveTo(startX, baseL)
        cubicTo(
            startX + (endX - startX) * 0.35f, size.height * 0.26f,
            startX + (endX - startX) * 0.60f, size.height * 0.26f,
            endX, baseR
        )
    }
    drawPath(uncatalyzed, ChemAmber, style = Stroke(3.5f))
    drawPath(catalyzed, tertiary, style = Stroke(4f))
}

private fun DrawScope.drawVsepr3DScene(
    phase: Float,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val sway = sin(phase) * 5f
    // Linear 180° CO2 on Left
    val c1 = Offset(size.width * 0.19f, size.height * 0.45f)
    val o1 = Offset(c1.x - 36f, c1.y + sway)
    val o2 = Offset(c1.x + 36f, c1.y - sway)
    drawLine(tertiary, o1, o2, strokeWidth = 5f)
    drawCircle(ChemAcidRed, radius = 12f, center = o1)
    drawCircle(ChemAcidRed, radius = 12f, center = o2)
    drawCircle(Color(0xFF334155), radius = 14f, center = c1)

    // Bent 104.5° H2O in Center
    val c2 = Offset(size.width * 0.50f, size.height * 0.34f)
    val h1 = Offset(c2.x - 26f, c2.y + 34f + sway * 0.5f)
    val h2 = Offset(c2.x + 26f, c2.y + 34f - sway * 0.5f)
    drawLine(primary, c2, h1, strokeWidth = 5f)
    drawLine(primary, c2, h2, strokeWidth = 5f)
    drawCircle(ChemAcidRed, radius = 16f, center = c2)
    drawCircle(primary, radius = 10f, center = h1)
    drawCircle(primary, radius = 10f, center = h2)

    // Tetrahedral 109.5° CH4 on Right
    val c3 = Offset(size.width * 0.81f, size.height * 0.45f)
    val apex = Offset(c3.x, c3.y - 34f)
    val fl = Offset(c3.x - 28f, c3.y + 22f)
    val fr = Offset(c3.x + 28f, c3.y + 22f)
    val back = Offset(c3.x + 12f, c3.y + 8f - sway * 0.5f)
    listOf(apex, fl, fr, back).forEach { leg ->
        drawLine(secondary, c3, leg, strokeWidth = 4.5f)
        drawCircle(primary, radius = 9.5f, center = leg)
    }
    drawCircle(Color(0xFF334155), radius = 14f, center = c3)
}

private fun DrawScope.drawMetallicHBondScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    // Left: Metallic Lattice + free electrons sea
    for (row in 0..1) {
        for (col in 0..2) {
            val mx = size.width * (0.14f + col * 0.11f)
            val my = size.height * (0.30f + row * 0.28f)
            drawCircle(ChemAmber.copy(alpha = 0.85f), radius = 14f, center = Offset(mx, my))
            val ex = mx + cos(phase + col + row) * 18f
            val ey = my + sin(phase * 1.3f + col) * 12f
            drawCircle(primary, radius = 4.5f, center = Offset(ex, ey))
        }
    }
    val div = if (isDark) Color.White.copy(alpha = 0.2f) else Color(0xFF9AC5D1)
    drawLine(div, Offset(size.width * 0.48f, size.height * 0.16f), Offset(size.width * 0.48f, size.height * 0.74f), strokeWidth = 2f)

    // Right: Water H-bond network
    val o1 = Offset(size.width * 0.62f, size.height * 0.34f)
    val h1 = Offset(o1.x + 20f, o1.y + 12f)
    val o2 = Offset(size.width * 0.84f, size.height * 0.54f)
    drawLine(tertiary, o1, h1, strokeWidth = 5f)
    drawLine(secondary, h1, o2, strokeWidth = 3f, pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    drawCircle(ChemAcidRed, radius = 15f, center = o1)
    drawCircle(primary, radius = 9f, center = h1)
    drawCircle(ChemAcidRed, radius = 15f, center = o2)
}

private fun DrawScope.drawFiveReactionTypesScene(
    phase: Float,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    // Two reagent vials pouring & forming golden PbI2 precipitate
    val cx = size.width * 0.5f
    drawRoundRect(primary.copy(alpha = 0.35f), Offset(size.width * 0.20f, size.height * 0.22f), Size(38f, 64f), CornerRadius(10f, 10f))
    drawRoundRect(secondary.copy(alpha = 0.35f), Offset(size.width * 0.70f, size.height * 0.22f), Size(38f, 64f), CornerRadius(10f, 10f))
    // Center precipitate beaker
    val bx = cx - 44f
    val by = size.height * 0.28f
    drawRoundRect(Color(0xFFBAE6FD).copy(alpha = 0.45f), Offset(bx, by), Size(88f, size.height * 0.46f), CornerRadius(12f, 12f))
    // Golden precipitate layer settling at bottom
    val settle = 14f + sin(phase).coerceAtLeast(0f) * 4f
    drawRoundRect(Color(0xFFFACC15), Offset(bx + 4f, by + size.height * 0.46f - settle - 4f), Size(80f, settle), CornerRadius(8f, 8f))
    drawRoundRect(tertiary, Offset(bx, by), Size(88f, size.height * 0.46f), CornerRadius(12f, 12f), style = Stroke(3.2f))
}

private fun DrawScope.drawMoleBridgeScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val lineColor = if (isDark) Color(0xFF93C5FD) else Color(0xFF1D4ED8)
    val left = Offset(size.width * 0.20f, size.height * 0.46f)
    val mid = Offset(size.width * 0.50f, size.height * 0.34f)
    val right = Offset(size.width * 0.80f, size.height * 0.46f)
    // Arch Bridge
    val arch = Path().apply {
        moveTo(left.x, left.y)
        quadraticTo(mid.x, size.height * 0.12f, right.x, right.y)
    }
    drawPath(arch, lineColor, style = Stroke(4f))
    val pulse = 1f + sin(phase * 1.5f) * 0.08f
    drawCircle(tertiary, radius = 20f * pulse, center = left)
    drawCircle(primary, radius = 26f * pulse, center = mid)
    drawCircle(secondary, radius = 20f * pulse, center = right)
}

private fun DrawScope.drawTitrationLessonScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color
) {
    val stroke = if (isDark) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
    val cx = size.width * 0.38f
    // Burette column + dripping drop
    drawRect(primary.copy(alpha = 0.55f), Offset(cx - 7f, size.height * 0.12f), Size(14f, size.height * 0.30f))
    drawRect(stroke, Offset(cx - 7f, size.height * 0.10f), Size(14f, size.height * 0.32f), style = Stroke(2.5f))
    val dropY = size.height * (0.44f + ((phase / (2f * PI.toFloat())) % 1f) * 0.14f)
    drawCircle(Color(0xFFF472B6), radius = 4.5f, center = Offset(cx, dropY))
    // Erlenmeyer flask tinted pale pink
    val flask = Path().apply {
        moveTo(cx - 12f, size.height * 0.54f)
        lineTo(cx - 38f, size.height * 0.78f)
        lineTo(cx + 38f, size.height * 0.78f)
        lineTo(cx + 12f, size.height * 0.54f)
        close()
    }
    drawPath(flask, Color(0xFFF9A8D4).copy(alpha = 0.85f))
    drawPath(flask, stroke, style = Stroke(3f))
    // Mini pH S-curve beside flask
    val gx = size.width * 0.58f
    val curve = Path().apply {
        moveTo(gx, size.height * 0.70f)
        cubicTo(gx + 55f, size.height * 0.68f, gx + 45f, size.height * 0.22f, gx + 100f, size.height * 0.18f)
    }
    drawPath(curve, secondary, style = Stroke(3.5f))
    drawCircle(ChemEmerald, radius = 6f, center = Offset(gx + 50f, size.height * 0.44f))
}

private fun DrawScope.drawGasKmtBoyleScene(
    phase: Float,
    isDark: Boolean,
    primary: Color,
    secondary: Color
) {
    val frame = if (isDark) Color(0xFF93C5FD) else Color(0xFF1E3A8A)
    val compress = ((sin(phase) + 1f) * 0.5f) * (size.width * 0.14f)
    val left = size.width * 0.20f + compress
    val right = size.width * 0.80f
    val top = size.height * 0.18f
    val bot = size.height * 0.72f
    drawRoundRect(primary.copy(alpha = 0.14f), Offset(left, top), Size(right - left, bot - top), CornerRadius(12f, 12f))
    drawRoundRect(frame, Offset(left, top), Size(right - left, bot - top), CornerRadius(12f, 12f), style = Stroke(3.5f))
    // Moving piston handle
    drawLine(ChemAmber, Offset(left, (top + bot) / 2f), Offset(size.width * 0.10f, (top + bot) / 2f), strokeWidth = 6f)
    for (i in 0 until 9) {
        val px = left + 16f + ((i * 41f + phase * 45f) % (right - left - 32f).coerceAtLeast(16f))
        val py = top + 16f + ((i * 27f + phase * 35f) % (bot - top - 32f))
        drawCircle(if (i % 2 == 0) primary else secondary, radius = 6.5f, center = Offset(px, py))
    }
}

private fun DrawScope.drawEnthalpyExoEndoScene(
    isDark: Boolean,
    primary: Color,
    secondary: Color
) {
    val axis = if (isDark) Color.White.copy(alpha = 0.3f) else Color(0xFF64748B)
    // Left Exothermic (downhill)
    drawLine(axis, Offset(size.width * 0.10f, size.height * 0.20f), Offset(size.width * 0.10f, size.height * 0.74f), strokeWidth = 2.5f)
    val exo = Path().apply {
        moveTo(size.width * 0.12f, size.height * 0.30f)
        lineTo(size.width * 0.22f, size.height * 0.30f)
        cubicTo(size.width * 0.28f, size.height * 0.14f, size.width * 0.32f, size.height * 0.64f, size.width * 0.44f, size.height * 0.64f)
    }
    drawPath(exo, Color(0xFFF97316), style = Stroke(4f))

    // Right Endothermic (uphill)
    drawLine(axis, Offset(size.width * 0.56f, size.height * 0.20f), Offset(size.width * 0.56f, size.height * 0.74f), strokeWidth = 2.5f)
    val endo = Path().apply {
        moveTo(size.width * 0.58f, size.height * 0.64f)
        lineTo(size.width * 0.68f, size.height * 0.64f)
        cubicTo(size.width * 0.74f, size.height * 0.14f, size.width * 0.78f, size.height * 0.28f, size.width * 0.90f, size.height * 0.28f)
    }
    drawPath(endo, primary, style = Stroke(4f))
    drawCircle(secondary, radius = 6f, center = Offset(size.width * 0.44f, size.height * 0.64f))
    drawCircle(primary, radius = 6f, center = Offset(size.width * 0.90f, size.height * 0.28f))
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
        "unit_5" -> ChemistryTopicVisual.GAS_KMT_BOYLE
        else -> {
            val text = "${unit.titleEn} ${unit.formulaBadge}".lowercase()
            when {
                "ea" in text || "rate" in text -> ChemistryTopicVisual.CATALYST_KINETICS
                "Δh" in text -> ChemistryTopicVisual.ENTHALPY_EXO_ENDO
                "kmt" in text -> ChemistryTopicVisual.GAS_KMT_BOYLE
                "ph" in text || "acid" in text || "co2" in text || "m₁v₁" in text -> ChemistryTopicVisual.PH_INDICATORS_SPECTRUM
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
        "game_city_champion" -> Triple(Color(0xFFEA580C), Icons.Default.Star, "Game City Champion Emblem")
        "titration_master" -> Triple(Color(0xFF0284C7), Icons.Default.Science, "Titration Precisionist Emblem")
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
