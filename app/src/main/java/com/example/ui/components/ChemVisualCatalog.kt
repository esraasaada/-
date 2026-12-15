package com.example.ui.components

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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.domain.lab.VirtualExperimentSpec
import com.example.ui.theme.ChemAcidRed
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class ExperimentArtSpec(
    val accentHex: Long,
    val secondaryHex: Long,
    val tagEn: String,
    val tagAr: String,
    val motif: Int
)

private val experimentArtById: Map<String, ExperimentArtSpec> = mapOf(
    "vinegar_baking_soda" to ExperimentArtSpec(0xFF00A896, 0xFF7C3AED, "Balloon Flask • CO₂↑", "دورق البالون • CO₂↑", 0),
    "indicators_dissolving" to ExperimentArtSpec(0xFFEC4899, 0xFF06B6D4, "Red Cabbage • pH", "كاشف الملفوف • pH", 1),
    "titration_burette" to ExperimentArtSpec(0xFFF43F5E, 0xFF6366F1, "50 mL Burette • MₐVₐ", "سحاحة المعايرة • MₐVₐ", 2),
    "ph_dilution_series" to ExperimentArtSpec(0xFF3B82F6, 0xFF14B8A6, "Volumetric Flask • M₁V₁", "دورق التخفيف • M₁V₁", 3),
    "limiting_reactant_balloon" to ExperimentArtSpec(0xFF0EA5E9, 0xFFF59E0B, "Mg + 2HCl → H₂↑", "شريط Mg وحمض HCl", 4),
    "double_replacement_precip" to ExperimentArtSpec(0xFFEAB308, 0xFF0EA5E9, "PbI₂ Golden Rain", "راسب PbI₂ الذهبي", 5),
    "single_replacement_series" to ExperimentArtSpec(0xFF2563EB, 0xFFD97706, "Zn + CuSO₄ Plating", "إحلال الفلزات • Cu", 6),
    "decomposition_h2o2" to ExperimentArtSpec(0xFFF97316, 0xFF10B981, "MnO₂ Oxygen Foam", "تفكك H₂O₂ بحفاز", 7),
    "flame_test_spectra" to ExperimentArtSpec(0xFFEF4444, 0xFF10B981, "Atomic Emission λ", "اختبار اللهب والطيف", 8),
    "electrolyte_conductivity" to ExperimentArtSpec(0xFFFACC15, 0xFF0284C7, "Bulb Circuit • Ions", "مصباح التوصيل الأيوني", 9),
    "crystal_lattice_melt" to ExperimentArtSpec(0xFFEA580C, 0xFF64748B, "Hot Plate & Lattice", "صهر الشبكة البلورية", 10),
    "density_column_mix" to ExperimentArtSpec(0xFF0284C7, 0xFFD97706, "3-Layer Density Tower", "برج الكثافة والقطبية", 11),
    "calorimetry_exo_endo" to ExperimentArtSpec(0xFF0EA5E9, 0xFFF97316, "Calorimeter q = mcΔT", "المسعر الحراري ΔT", 12),
    "rate_temperature" to ExperimentArtSpec(0xFF14B8A6, 0xFFEF4444, "Water Bath +10°C", "سرعة التفاعل والحرارة", 13),
    "rate_surface_area" to ExperimentArtSpec(0xFF059669, 0xFF6366F1, "Crushed CaCO₃ Powder", "مساحة السطح والطحن", 14),
    "catalyst_energy_hill" to ExperimentArtSpec(0xFF8B5CF6, 0xFF10B981, "Lowered Barrier Ea", "منحنى العامل الحفاز", 15),
    "boyles_law_piston" to ExperimentArtSpec(0xFF0284C7, 0xFF7C3AED, "Piston • P₁V₁ = P₂V₂", "مكبس قانون بويل", 16),
    "charles_law_balloon" to ExperimentArtSpec(0xFFA855F7, 0xFFEC4899, "Kelvin Thermal Balloon", "بالون شارل بالكلفن", 17),
    "kmt_phase_chamber" to ExperimentArtSpec(0xFF06B6D4, 0xFF3B82F6, "Solid ⇌ Liquid ⇌ Gas", "غرفة حالات المادة", 18),
    "reversible_equilibrium" to ExperimentArtSpec(0xFF9A3412, 0xFFF59E0B, "N₂O₄ ⇌ 2NO₂ Ampoule", "اتزان لوشاتيليه", 19),
    "atom_isotopes_lab" to ExperimentArtSpec(0xFF0EA5E9, 0xFFF59E0B, "Isotopes A = Z + N", "تحليل النظائر الذرية", 10),
    "electron_config_lab" to ExperimentArtSpec(0xFF06B6D4, 0xFF8B5CF6, "Aufbau & Valence e⁻", "التوزيع الإلكتروني", 11),
    "periodic_trends_lab" to ExperimentArtSpec(0xFF0284C7, 0xFF10B981, "Radius, IE & EN Trends", "تدرج الجدول الدوري", 12),
    "ionic_covalent_lab" to ExperimentArtSpec(0xFFF59E0B, 0xFF6366F1, "ΔEN Bond Polarity", "الروابط الأيونية والتساهمية", 13),
    "vsepr_shapes_lab" to ExperimentArtSpec(0xFF6366F1, 0xFF14B8A6, "2.5D VSEPR Geometry", "الأشكال الجزيئية VSEPR", 14),
    "imf_boiling_lab" to ExperimentArtSpec(0xFF3B82F6, 0xFFEC4899, "IMF & Boiling Points", "القوى بين الجزيئية", 15),
    "conservation_balance_lab" to ExperimentArtSpec(0xFF10B981, 0xFF0284C7, "Lavoisier Mass Scale", "قانون حفظ الكتلة", 0),
    "physical_chemical_changes_lab" to ExperimentArtSpec(0xFFB45309, 0xFF38BDF8, "Physical vs Chemical", "التغيرات الفيزيائية والكيميائية", 5)
)

@Composable
fun ExperimentVisualHeader(
    experiment: VirtualExperimentSpec,
    isArabic: Boolean,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val art = experimentArtById[experiment.id]
        ?: ExperimentArtSpec(0xFF008B84, 0xFF6366F1, experiment.equation, experiment.equation, experiment.number % 20)
    val accent = Color(art.accentHex)
    val secondary = Color(art.secondaryHex)
    val bgBrush = if (isDarkMode) {
        Brush.horizontalGradient(listOf(accent.copy(alpha = 0.22f), secondary.copy(alpha = 0.16f)))
    } else {
        Brush.horizontalGradient(listOf(accent.copy(alpha = 0.14f), secondary.copy(alpha = 0.10f)))
    }
    val desc = if (isArabic) "رسم توضيحي خاص بتجربة ${experiment.titleAr}" else "Custom educational illustration for ${experiment.titleEn}"

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(bgBrush)
            .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
            .semantics { contentDescription = desc }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Canvas(modifier = Modifier.size(68.dp)) {
                val w = size.width
                val h = size.height
                val cx = w / 2f
                val cy = h / 2f
                val outline = if (isDarkMode) Color(0xFFE2ECFF) else Color(0xFF1E3A5F)

                drawCircle(accent.copy(alpha = 0.16f), radius = w * 0.46f, center = Offset(cx, cy))
                when (art.motif % 10) {
                    0 -> { // Flask + balloon
                        drawOval(secondary, Offset(cx - 12f, 4f), Size(24f, 20f))
                        val p = Path().apply {
                            moveTo(cx - 6f, 24f)
                            lineTo(cx - 20f, h - 8f)
                            lineTo(cx + 20f, h - 8f)
                            lineTo(cx + 6f, 24f)
                            close()
                        }
                        drawPath(p, accent.copy(alpha = 0.8f))
                        drawPath(p, outline, style = Stroke(2.4f))
                    }
                    1 -> { // 3 Test Tubes pH
                        listOf(ChemAcidRed, Color(0xFF8B5CF6), accent).forEachIndexed { idx, col ->
                            val x = 14f + idx * 16f
                            drawRoundRect(col, Offset(x, 18f), Size(10f, 36f), CornerRadius(5f, 5f))
                            drawRoundRect(outline, Offset(x, 12f), Size(10f, 42f), CornerRadius(5f, 5f), style = Stroke(1.8f))
                        }
                    }
                    2, 3 -> { // Burette / Volumetric dropper
                        drawRect(accent.copy(alpha = 0.65f), Offset(cx - 4f, 8f), Size(8f, 24f))
                        drawRect(outline, Offset(cx - 4f, 8f), Size(8f, 24f), style = Stroke(2f))
                        drawCircle(secondary, radius = 3.5f, center = Offset(cx, 38f))
                        drawCircle(accent.copy(alpha = 0.75f), radius = 14f, center = Offset(cx, h - 18f))
                        drawCircle(outline, radius = 14f, center = Offset(cx, h - 18f), style = Stroke(2.2f))
                    }
                    4, 7 -> { // Graduated Cylinder + foam / bubbles
                        drawRoundRect(accent.copy(alpha = 0.7f), Offset(cx - 10f, 20f), Size(20f, 38f), CornerRadius(6f, 6f))
                        drawRoundRect(outline, Offset(cx - 10f, 14f), Size(20f, 44f), CornerRadius(6f, 6f), style = Stroke(2.2f))
                        drawCircle(secondary, radius = 7f, center = Offset(cx - 4f, 12f))
                        drawCircle(secondary.copy(alpha = 0.8f), radius = 6f, center = Offset(cx + 6f, 10f))
                    }
                    5, 6 -> { // Precipitate / metal strip in beaker
                        drawRoundRect(secondary.copy(alpha = 0.4f), Offset(14f, 16f), Size(40f, 42f), CornerRadius(6f, 6f))
                        drawRoundRect(accent, Offset(18f, 44f), Size(32f, 10f), CornerRadius(4f, 4f))
                        drawRoundRect(outline, Offset(14f, 16f), Size(40f, 42f), CornerRadius(6f, 6f), style = Stroke(2.2f))
                    }
                    8 -> { // Bunsen Flame Spectrum
                        drawRect(Color(0xFF64748B), Offset(cx - 7f, 44f), Size(14f, 16f))
                        val flame = Path().apply {
                            moveTo(cx - 12f, 44f)
                            quadraticTo(cx - 14f, 22f, cx, 8f)
                            quadraticTo(cx + 14f, 22f, cx + 12f, 44f)
                            close()
                        }
                        drawPath(flame, Brush.verticalGradient(listOf(accent, secondary)))
                    }
                    9 -> { // Bulb Circuit / Electrodes
                        drawCircle(ChemGold, radius = 12f, center = Offset(cx, 20f))
                        drawLine(outline, Offset(cx - 8f, 32f), Offset(cx - 8f, 52f), strokeWidth = 3f)
                        drawLine(outline, Offset(cx + 8f, 32f), Offset(cx + 8f, 52f), strokeWidth = 3f)
                        drawRoundRect(accent.copy(alpha = 0.35f), Offset(16f, 38f), Size(36f, 20f), CornerRadius(6f, 6f))
                    }
                }
                // Differentiating energy / molecule rings for second 10 labs (motif >= 10)
                if (art.motif >= 10) {
                    val shift = (art.motif - 10) * 0.6f
                    for (k in 0..2) {
                        val a = shift + k * (2f * PI.toFloat() / 3f)
                        drawCircle(secondary, radius = 4f, center = Offset(cx + cos(a) * 24f, cy + sin(a) * 24f))
                    }
                }
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Surface(
                    color = accent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (isArabic) art.tagAr else art.tagEn,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Text(
                    text = if (isArabic) experiment.titleAr else experiment.titleEn,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                Text(
                    text = experiment.equation,
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = JetBrainsMonoFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun GameVisualBadge(
    gameId: String,
    size: Dp = 50.dp,
    modifier: Modifier = Modifier
) {
    val (accent, secondary, motif) = when (gameId) {
        "atom_builder" -> Triple(Color(0xFF00A896), Color(0xFFE11D48), 0)
        "molecule_builder" -> Triple(Color(0xFF6366F1), Color(0xFF06B6D4), 1)
        "periodic_challenge" -> Triple(Color(0xFF0284C7), Color(0xFFF59E0B), 2)
        "equation_race" -> Triple(Color(0xFF059669), Color(0xFF3B82F6), 3)
        "reaction_detective" -> Triple(Color(0xFFEC4899), Color(0xFF8B5CF6), 4)
        "acid_base_challenge" -> Triple(Color(0xFFEF4444), Color(0xFF14B8A6), 5)
        "memory_cards" -> Triple(Color(0xFF7C3AED), Color(0xFF0EA5E9), 6)
        "lab_safety_game" -> Triple(ChemEmerald, ChemAmber, 7)
        "escape_room" -> Triple(Color(0xFFD97706), Color(0xFF1E3A8A), 8)
        "chem_puzzle" -> Triple(Color(0xFF2563EB), Color(0xFF10B981), 9)
        "electron_config" -> Triple(Color(0xFF06B6D4), Color(0xFF8B5CF6), 10)
        "states_matter" -> Triple(Color(0xFF0EA5E9), Color(0xFFEC4899), 11)
        "chem_millionaire" -> Triple(ChemGold, Color(0xFF7C3AED), 12)
        "periodic_sorting" -> Triple(Color(0xFF0D9488), Color(0xFF38BDF8), 2)
        "reaction_classifier" -> Triple(Color(0xFFEC4899), Color(0xFF06B6D4), 4)
        "titration_endpoint_game" -> Triple(Color(0xFFF43F5E), Color(0xFFA855F7), 5)
        "limiting_reactant_factory" -> Triple(Color(0xFF10B981), Color(0xFF0284C7), 3)
        else -> Triple(Color(0xFFEA580C), Color(0xFF008B84), 13)
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.radialGradient(listOf(accent.copy(alpha = 0.24f), secondary.copy(alpha = 0.14f))))
            .border(1.5.dp, accent.copy(alpha = 0.65f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f
            when (motif) {
                0 -> { // Atom orbits
                    drawCircle(accent, radius = w * 0.42f, center = Offset(cx, cy), style = Stroke(2.4f))
                    drawCircle(secondary, radius = 5.5f, center = Offset(cx, cy))
                    drawCircle(accent, radius = 3.5f, center = Offset(cx + w * 0.42f, cy))
                }
                1 -> { // Bent H2O molecule
                    drawLine(accent, Offset(cx, cy - 5f), Offset(cx - 10f, cy + 8f), strokeWidth = 3f)
                    drawLine(accent, Offset(cx, cy - 5f), Offset(cx + 10f, cy + 8f), strokeWidth = 3f)
                    drawCircle(secondary, radius = 5.5f, center = Offset(cx, cy - 5f))
                    drawCircle(accent, radius = 4f, center = Offset(cx - 10f, cy + 8f))
                    drawCircle(accent, radius = 4f, center = Offset(cx + 10f, cy + 8f))
                }
                2 -> { // Periodic tiles grid
                    for (r in 0..1) for (c in 0..2) {
                        drawRoundRect(if ((r + c) % 2 == 0) accent else secondary, Offset(4f + c * 9f, 7f + r * 9f), Size(7f, 7f), CornerRadius(2f, 2f))
                    }
                }
                3 -> { // Balance Scale
                    drawLine(accent, Offset(4f, cy), Offset(w - 4f, cy), strokeWidth = 3f)
                    drawLine(secondary, Offset(cx, cy - 8f), Offset(cx, h - 4f), strokeWidth = 3f)
                    drawCircle(accent, radius = 4f, center = Offset(7f, cy - 5f))
                    drawCircle(secondary, radius = 4f, center = Offset(w - 7f, cy - 5f))
                }
                4 -> { // Magnifying Flask
                    drawCircle(accent, radius = w * 0.28f, center = Offset(cx - 2f, cy - 2f), style = Stroke(3f))
                    drawLine(secondary, Offset(cx + 5f, cy + 5f), Offset(w - 4f, h - 4f), strokeWidth = 4f)
                }
                5 -> { // 2 Acid/Base Vials
                    drawRoundRect(accent, Offset(cx - 11f, 6f), Size(8f, 20f), CornerRadius(4f, 4f))
                    drawRoundRect(secondary, Offset(cx + 3f, 6f), Size(8f, 20f), CornerRadius(4f, 4f))
                }
                6 -> { // Twin Memory Cards
                    drawRoundRect(accent, Offset(5f, 6f), Size(14f, 18f), CornerRadius(3f, 3f))
                    drawRoundRect(secondary, Offset(13f, 10f), Size(14f, 18f), CornerRadius(3f, 3f))
                }
                7 -> { // Safety Shield
                    val sh = Path().apply {
                        moveTo(cx, 3f); lineTo(w - 5f, 9f); lineTo(w - 7f, h - 8f); lineTo(cx, h - 3f); lineTo(7f, h - 8f); lineTo(5f, 9f); close()
                    }
                    drawPath(sh, accent.copy(alpha = 0.85f))
                }
                8 -> { // Escape Vault Lock
                    drawArc(secondary, 180f, 180f, false, Offset(cx - 7f, 4f), Size(14f, 14f), style = Stroke(3f))
                    drawRoundRect(accent, Offset(6f, 13f), Size(w - 12f, 16f), CornerRadius(4f, 4f))
                }
                9 -> { // Letter Tile Grid
                    drawRoundRect(accent, Offset(5f, 5f), Size(11f, 11f), CornerRadius(2.5f, 2.5f))
                    drawRoundRect(secondary, Offset(w - 16f, 5f), Size(11f, 11f), CornerRadius(2.5f, 2.5f))
                    drawRoundRect(secondary, Offset(5f, h - 16f), Size(11f, 11f), CornerRadius(2.5f, 2.5f))
                    drawRoundRect(accent, Offset(w - 16f, h - 16f), Size(11f, 11f), CornerRadius(2.5f, 2.5f))
                }
                10 -> { // Concentric electron shells
                    drawCircle(accent, radius = w * 0.42f, center = Offset(cx, cy), style = Stroke(2f))
                    drawCircle(secondary, radius = w * 0.24f, center = Offset(cx, cy), style = Stroke(2f))
                    drawCircle(accent, radius = 3.5f, center = Offset(cx, cy))
                }
                11 -> { // Solid-Liquid-Gas trio
                    drawCircle(accent, radius = 4f, center = Offset(8f, h - 8f))
                    drawCircle(secondary, radius = 4f, center = Offset(cx, cy))
                    drawCircle(accent, radius = 4f, center = Offset(w - 8f, 8f))
                }
                12 -> { // Millionaire Diamond Star
                    val dm = Path().apply {
                        moveTo(cx, 3f); lineTo(w - 4f, cy); lineTo(cx, h - 3f); lineTo(4f, cy); close()
                    }
                    drawPath(dm, Brush.linearGradient(listOf(accent, secondary)))
                }
                else -> { // Stoich Triangle / Weight
                    val tr = Path().apply {
                        moveTo(cx, 4f); lineTo(w - 4f, h - 5f); lineTo(4f, h - 5f); close()
                    }
                    drawPath(tr, accent, style = Stroke(3f))
                    drawCircle(secondary, radius = 4f, center = Offset(cx, cy + 3f))
                }
            }
        }
    }
}
