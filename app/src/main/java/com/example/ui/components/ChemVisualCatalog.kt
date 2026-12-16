package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.R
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

fun experimentVisualRes(experimentId: String, number: Int = 1): Int = when (experimentId) {
    "vinegar_baking_soda" -> R.drawable.img_lab_01
    "indicators_dissolving" -> R.drawable.img_lab_02
    "titration_burette" -> R.drawable.img_lab_03
    "conservation_balance_lab" -> R.drawable.img_lab_04
    "limiting_reactant_balloon" -> R.drawable.img_lab_05
    "double_replacement_precip" -> R.drawable.img_lab_06
    "physical_chemical_changes_lab" -> R.drawable.img_lab_07
    "flame_test_spectra" -> R.drawable.img_lab_08
    "electrolyte_conductivity" -> R.drawable.img_lab_09
    "vsepr_shapes_lab" -> R.drawable.img_lab_10
    "crystal_lattice_melt" -> R.drawable.img_lab_11
    "density_column_mix" -> R.drawable.img_lab_12
    "ph_dilution_series" -> R.drawable.img_lab_13
    "calorimetry_exo_endo" -> R.drawable.img_lab_14
    "decomposition_h2o2" -> R.drawable.img_lab_15
    "rate_surface_area", "rate_temperature" -> R.drawable.img_lab_16
    "boyles_law_piston" -> R.drawable.img_lab_17
    "charles_law_balloon" -> R.drawable.img_lab_18
    "kmt_phase_chamber" -> R.drawable.img_lab_19
    "reversible_equilibrium" -> R.drawable.img_lab_20
    "atom_isotopes_lab" -> R.drawable.img_lab_21
    "electron_config_lab" -> R.drawable.img_lab_22
    "periodic_trends_lab" -> R.drawable.img_lab_23
    "ionic_covalent_lab" -> R.drawable.img_lab_24
    "imf_boiling_lab" -> R.drawable.img_lab_25
    "single_replacement_series" -> R.drawable.img_lab_26
    "catalyst_energy_hill" -> R.drawable.img_lab_15
    else -> when ((number - 1).coerceIn(0, 27)) {
        0 -> R.drawable.img_lab_01; 1 -> R.drawable.img_lab_02; 2 -> R.drawable.img_lab_03; 3 -> R.drawable.img_lab_04
        4 -> R.drawable.img_lab_05; 5 -> R.drawable.img_lab_06; 6 -> R.drawable.img_lab_07; 7 -> R.drawable.img_lab_08
        8 -> R.drawable.img_lab_09; 9 -> R.drawable.img_lab_10; 10 -> R.drawable.img_lab_11; 11 -> R.drawable.img_lab_12
        12 -> R.drawable.img_lab_13; 13 -> R.drawable.img_lab_14; 14 -> R.drawable.img_lab_15; 15 -> R.drawable.img_lab_16
        16 -> R.drawable.img_lab_17; 17 -> R.drawable.img_lab_18; 18 -> R.drawable.img_lab_19; 19 -> R.drawable.img_lab_20
        20 -> R.drawable.img_lab_21; 21 -> R.drawable.img_lab_22; 22 -> R.drawable.img_lab_23; 23 -> R.drawable.img_lab_24
        24 -> R.drawable.img_lab_25; 25 -> R.drawable.img_lab_26; 26 -> R.drawable.img_lab_27; else -> R.drawable.img_lab_28
    }
}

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
    val thumbRes = experimentVisualRes(experiment.id, experiment.number)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(106.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(bgBrush)
            .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
            .semantics { contentDescription = desc }
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = thumbRes),
                contentDescription = desc,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 112.dp, height = 88.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, accent.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
            )

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = accent.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (isArabic) art.tagAr else art.tagEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (isArabic) "محاكاة" else "SIM",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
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

@DrawableRes
fun gameCoverRes(gameId: String, number: Int = 1): Int = when (gameId) {
    "atom_builder" -> R.drawable.img_game_01
    "molecule_builder" -> R.drawable.img_game_02
    "periodic_challenge" -> R.drawable.img_game_03
    "equation_race" -> R.drawable.img_game_04
    "reaction_detective" -> R.drawable.img_game_05
    "acid_base_challenge" -> R.drawable.img_game_06
    "memory_cards" -> R.drawable.img_game_07
    "lab_safety_game" -> R.drawable.img_game_08
    "escape_room" -> R.drawable.img_game_09
    "chem_puzzle" -> R.drawable.img_game_10
    "electron_config" -> R.drawable.img_game_11
    "states_matter" -> R.drawable.img_game_12
    "chem_millionaire" -> R.drawable.img_game_13
    "stoich_challenge" -> R.drawable.img_game_14
    "periodic_sorting" -> R.drawable.img_game_15
    "reaction_classifier" -> R.drawable.img_game_16
    "titration_endpoint_game" -> R.drawable.img_game_17
    "limiting_reactant_factory" -> R.drawable.img_game_18
    else -> when (number) {
        1 -> R.drawable.img_game_01
        2 -> R.drawable.img_game_02
        3 -> R.drawable.img_game_03
        4 -> R.drawable.img_game_04
        5 -> R.drawable.img_game_05
        6 -> R.drawable.img_game_06
        7 -> R.drawable.img_game_07
        8 -> R.drawable.img_game_08
        9 -> R.drawable.img_game_09
        10 -> R.drawable.img_game_10
        11 -> R.drawable.img_game_11
        12 -> R.drawable.img_game_12
        13 -> R.drawable.img_game_13
        14 -> R.drawable.img_game_14
        15 -> R.drawable.img_game_15
        16 -> R.drawable.img_game_16
        17 -> R.drawable.img_game_17
        else -> R.drawable.img_game_18
    }
}

fun gameAccentColor(gameId: String): Color = when (gameId) {
    "atom_builder" -> Color(0xFF00A896)
    "molecule_builder" -> Color(0xFF6366F1)
    "periodic_challenge" -> Color(0xFF0284C7)
    "equation_race" -> Color(0xFF059669)
    "reaction_detective" -> Color(0xFFEC4899)
    "acid_base_challenge" -> Color(0xFFEF4444)
    "memory_cards" -> Color(0xFF7C3AED)
    "lab_safety_game" -> ChemEmerald
    "escape_room" -> Color(0xFFD97706)
    "chem_puzzle" -> Color(0xFF2563EB)
    "electron_config" -> Color(0xFF06B6D4)
    "states_matter" -> Color(0xFF0EA5E9)
    "chem_millionaire" -> ChemGold
    "periodic_sorting" -> Color(0xFF0D9488)
    "reaction_classifier" -> Color(0xFFEC4899)
    "titration_endpoint_game" -> Color(0xFFF43F5E)
    "limiting_reactant_factory" -> Color(0xFF10B981)
    else -> Color(0xFFEA580C)
}

@Composable
fun GameVisualBadge(
    gameId: String,
    size: Dp = 56.dp,
    modifier: Modifier = Modifier
) {
    val accent = gameAccentColor(gameId)
    val coverRes = gameCoverRes(gameId)
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(accent.copy(alpha = 0.12f))
            .border(1.5.dp, accent.copy(alpha = 0.65f), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = coverRes),
            contentDescription = "3D game artwork for $gameId",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Suppress("unused")
@Composable
private fun LegacyGameIconFallback(
    accent: Color,
    secondary: Color,
    motif: Int
) {
    Box(modifier = Modifier.size(32.dp)) {
        Canvas(modifier = Modifier.fillMaxSize().padding(4.dp)) {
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
