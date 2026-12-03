package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.i18n.AppStrings
import kotlin.math.cos
import kotlin.math.sin

private data class AtomNode(
    val x: Float,
    val y: Float,
    val z: Float,
    val radius: Float,
    val color: Color,
    val label: String
)

private data class ProjectedAtom(
    val sx: Float,
    val sy: Float,
    val sz: Float,
    val r: Float,
    val color: Color
)

private data class MoleculeSpec(
    val titleEn: String,
    val titleAr: String,
    val legendEn: String,
    val legendAr: String,
    val atoms: List<AtomNode>,
    val bonds: List<Pair<Int, Int>>
)

@Composable
fun InteractiveMoleculeCard(
    strings: AppStrings,
    isArabic: Boolean,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedMolecule by remember { mutableIntStateOf(0) }
    var rotY by remember { mutableFloatStateOf(0.5f) }
    var rotX by remember { mutableFloatStateOf(0.3f) }
    var zoom by remember { mutableFloatStateOf(1.0f) }

    val molecules = remember {
        listOf(
            MoleculeSpec(
                titleEn = "CO₂ (Linear 180°)",
                titleAr = "ثاني أكسيد الكربون (خطي 180°)",
                legendEn = "Purple: Carbon (C) • Cyan: Oxygen (O)",
                legendAr = "بنفسجي: كربون (C) • تركواز: أكسجين (O)",
                atoms = listOf(
                    AtomNode(0f, 0f, 0f, 24f, Color(0xFF7C5CFF), "C"),
                    AtomNode(-68f, 0f, 0f, 20f, Color(0xFF00B8AD), "O"),
                    AtomNode(68f, 0f, 0f, 20f, Color(0xFF00B8AD), "O")
                ),
                bonds = listOf(0 to 1, 0 to 2)
            ),
            MoleculeSpec(
                titleEn = "H₂O (Bent 104.5°)",
                titleAr = "الماء (منحنٍ 104.5°)",
                legendEn = "Coral: Oxygen (O) • Pale Blue: Hydrogen (H)",
                legendAr = "مرجاني: أكسجين (O) • أزرق فاتح: هيدروجين (H)",
                atoms = listOf(
                    AtomNode(0f, -18f, 0f, 25f, Color(0xFFE11D48), "O"),
                    AtomNode(-54f, 32f, 12f, 16f, Color(0xFF38BDF8), "H"),
                    AtomNode(54f, 32f, -12f, 16f, Color(0xFF38BDF8), "H")
                ),
                bonds = listOf(0 to 1, 0 to 2)
            ),
            MoleculeSpec(
                titleEn = "CH₄ (Tetrahedral 109.5°)",
                titleAr = "الميثان (رباعي الأوجه 109.5°)",
                legendEn = "Purple: Carbon (C) • Cyan: Hydrogen (H)",
                legendAr = "بنفسجي: كربون (C) • تركواز: هيدروجين (H)",
                atoms = listOf(
                    AtomNode(0f, 0f, 0f, 24f, Color(0xFF7C5CFF), "C"),
                    AtomNode(0f, -62f, 0f, 15f, Color(0xFF00B8AD), "H"),
                    AtomNode(58f, 24f, 28f, 15f, Color(0xFF00B8AD), "H"),
                    AtomNode(-58f, 24f, 28f, 15f, Color(0xFF00B8AD), "H"),
                    AtomNode(0f, 24f, -62f, 15f, Color(0xFF00B8AD), "H")
                ),
                bonds = listOf(0 to 1, 0 to 2, 0 to 3, 0 to 4)
            ),
            MoleculeSpec(
                titleEn = "NaCl Crystal Lattice",
                titleAr = "شبكة ملح الطعام NaCl",
                legendEn = "Purple: Sodium Ion (Na⁺) • Emerald: Chloride Ion (Cl⁻)",
                legendAr = "بنفسجي: أيون الصوديوم (Na⁺) • أخضر: أيون الكلوريد (Cl⁻)",
                atoms = listOf(
                    AtomNode(-36f, -36f, -24f, 20f, Color(0xFF7C5CFF), "Na⁺"),
                    AtomNode(36f, -36f, -24f, 24f, Color(0xFF10B981), "Cl⁻"),
                    AtomNode(-36f, 36f, -24f, 24f, Color(0xFF10B981), "Cl⁻"),
                    AtomNode(36f, 36f, -24f, 20f, Color(0xFF7C5CFF), "Na⁺"),
                    AtomNode(-36f, -36f, 36f, 24f, Color(0xFF10B981), "Cl⁻"),
                    AtomNode(36f, -36f, 36f, 20f, Color(0xFF7C5CFF), "Na⁺")
                ),
                bonds = listOf(0 to 1, 0 to 2, 1 to 3, 2 to 3, 0 to 4, 1 to 5, 4 to 5)
            )
        )
    }

    val currentSpec = molecules[selectedMolecule]
    val atoms = currentSpec.atoms
    val bonds = currentSpec.bonds
    val stageBg = if (isDarkMode) Color(0xFF070E1F) else Color(0xFFE7F6F9)
    val bondColor = if (isDarkMode) Color(0xFFB5C7E8).copy(alpha = 0.78f) else Color(0xFF3E6189).copy(alpha = 0.75f)
    val stageBorder = if (isDarkMode) Color(0xFF284375) else Color(0xFFAEDCE6)

    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(strings.moleculeModelTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                text = strings.moleculeModelDisclaimer,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("CO₂", "H₂O", "CH₄", "NaCl").forEachIndexed { idx, label ->
                    FilterChip(
                        selected = selectedMolecule == idx,
                        onClick = { selectedMolecule = idx },
                        label = { Text(label) }
                    )
                }
            }

            Text(
                text = if (isArabic) currentSpec.titleAr else currentSpec.titleEn,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(stageBg)
                    .border(1.dp, stageBorder, RoundedCornerShape(16.dp))
                    .semantics {
                        contentDescription = if (isArabic) currentSpec.titleAr else currentSpec.titleEn
                    }
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            rotY += dragAmount.x * 0.012f
                            rotX = (rotX + dragAmount.y * 0.012f).coerceIn(-1.4f, 1.4f)
                        }
                    }
            ) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val cosY = cos(rotY)
                val sinY = sin(rotY)
                val cosX = cos(rotX)
                val sinX = sin(rotX)

                val projected = atoms.map { a ->
                    val x1 = a.x * cosY - a.z * sinY
                    val z1 = a.x * sinY + a.z * cosY
                    val y2 = a.y * cosX - z1 * sinX
                    val z2 = a.y * sinX + z1 * cosX
                    val perspective = (280f / (280f - z2)).coerceIn(0.6f, 1.6f) * zoom
                    ProjectedAtom(
                        sx = cx + x1 * perspective,
                        sy = cy + y2 * perspective,
                        sz = z2,
                        r = a.radius * perspective,
                        color = a.color
                    )
                }

                // Draw bonds
                bonds.forEach { (i, j) ->
                    val p1 = projected[i]
                    val p2 = projected[j]
                    drawLine(
                        color = bondColor,
                        start = Offset(p1.sx, p1.sy),
                        end = Offset(p2.sx, p2.sy),
                        strokeWidth = 5.5f * zoom
                    )
                }

                // Depth sort atoms so closer spheres render on top
                projected.sortedBy { it.sz }.forEach { atom ->
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color.White, atom.color, atom.color.copy(alpha = 0.78f)),
                            center = Offset(atom.sx - atom.r * 0.3f, atom.sy - atom.r * 0.3f),
                            radius = atom.r.coerceAtLeast(4f) * 1.4f
                        ),
                        radius = atom.r,
                        center = Offset(atom.sx, atom.sy)
                    )
                }
            }

            Text(
                text = if (isArabic) currentSpec.legendAr else currentSpec.legendEn,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(if (isArabic) "تكبير/تصغير" else "Zoom (${"%.1f".format(zoom)}x)", style = MaterialTheme.typography.labelSmall)
                    Slider(value = zoom, onValueChange = { zoom = it }, valueRange = 0.7f..1.7f)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(if (isArabic) "تدوير أفقي (أو اسحب الشكل)" else "Rotate (or Drag Canvas)", style = MaterialTheme.typography.labelSmall)
                    Slider(value = rotY, onValueChange = { rotY = it }, valueRange = -3.14f..3.14f)
                }
            }
        }
    }
}

@Composable
fun LabEquipmentTrayCanvas(
    bakingSodaGrams: Int,
    tempCelsius: Double,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val benchLineColor = if (isDarkMode) Color(0xFF38BDF8) else Color(0xFF008B84)
    val glassStrokeColor = if (isDarkMode) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
    val balanceBodyColor = if (isDarkMode) Color(0xFF1E293B) else Color(0xFF64748B)
    val powderColor = if (isDarkMode) Color.White.copy(alpha = 0.9f) else Color(0xFFF8FAFC)

    Canvas(
        modifier = modifier.semantics {
            contentDescription = "Laboratory equipment tray with balance, beaker, test tubes, and thermometer"
        }
    ) {
        val w = size.width
        val h = size.height
        val benchY = h * 0.85f

        // Lab bench line
        drawLine(benchLineColor, Offset(16f, benchY), Offset(w - 16f, benchY), strokeWidth = 3f)

        // 1. Digital Balance (Left)
        val balX = w * 0.14f
        drawRoundRect(
            color = balanceBodyColor,
            topLeft = Offset(balX - 32f, benchY - 20f),
            size = Size(64f, 20f),
            cornerRadius = CornerRadius(6f, 6f)
        )
        drawRect(
            color = Color(0xFF00C4B8),
            topLeft = Offset(balX - 24f, benchY - 25f),
            size = Size(48f, 5f)
        )
        val moundR = 6f + bakingSodaGrams * 0.6f
        drawCircle(powderColor, radius = moundR, center = Offset(balX, benchY - 28f))

        // 2. Beaker (Center-Left)
        val bkX = w * 0.38f
        val bkPath = Path().apply {
            moveTo(bkX - 22f, benchY - 56f)
            lineTo(bkX - 22f, benchY)
            lineTo(bkX + 22f, benchY)
            lineTo(bkX + 22f, benchY - 56f)
        }
        drawRect(Color(0xFF00C4B8).copy(alpha = 0.50f), Offset(bkX - 20f, benchY - 32f), Size(40f, 32f))
        drawPath(bkPath, glassStrokeColor, style = Stroke(2.8f))

        // 3. Test Tube Rack (Center-Right)
        val ttX = w * 0.62f
        drawRoundRect(
            color = Color(0xFF7C5CFF).copy(alpha = 0.72f),
            topLeft = Offset(ttX - 18f, benchY - 52f),
            size = Size(12f, 48f),
            cornerRadius = CornerRadius(6f, 6f)
        )
        drawRoundRect(
            color = Color(0xFF00C4B8).copy(alpha = 0.72f),
            topLeft = Offset(ttX + 4f, benchY - 52f),
            size = Size(12f, 48f),
            cornerRadius = CornerRadius(6f, 6f)
        )

        // 4. Thermometer (Right)
        val thX = w * 0.85f
        drawLine(glassStrokeColor, Offset(thX, benchY - 62f), Offset(thX, benchY - 10f), strokeWidth = 5f)
        val bulbColor = if (tempCelsius < 20.5) Color(0xFF0EA5E9) else Color(0xFFE11D48)
        drawCircle(bulbColor, radius = 8f, center = Offset(thX, benchY - 8f))
    }
}
