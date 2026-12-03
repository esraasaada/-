package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.model.InvestigationFeedback
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ConstructiveFeedbackCard(
    title: String,
    feedback: InvestigationFeedback,
    modifier: Modifier = Modifier
) {
    val accent = when {
        feedback.readinessScore >= 80 -> ChemEmerald
        feedback.readinessScore >= 40 -> MaterialTheme.colorScheme.primary
        else -> ChemAmber
    }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, accent.copy(alpha = 0.45f), MaterialTheme.shapes.medium),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.08f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.TipsAndUpdates, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = accent)
                }
                Text(
                    text = "${feedback.readinessScore}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
            }
            LinearProgressIndicator(
                progress = { feedback.readinessScore / 100f },
                color = accent,
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(50.dp))
            )
            feedback.strengths.forEach { s ->
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ChemEmerald, modifier = Modifier.size(15.dp))
                    Text(s, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                }
            }
            feedback.improvements.forEach { hint ->
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = ChemAmber, modifier = Modifier.size(15.dp))
                    Text(hint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun TelemetryChip(modifier: Modifier = Modifier, label: String, value: String, accent: Color) {
    Surface(modifier = modifier, color = accent.copy(alpha = 0.14f), shape = MaterialTheme.shapes.small) {
        Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleSmall, fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold, color = accent)
        }
    }
}

@Composable
fun FlaskSimulationCanvas(
    reactionProgress: Float,
    isReacting: Boolean,
    vinegarMl: Int,
    bakingSodaGrams: Int,
    tempCelsius: Double,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val animProgress by animateFloatAsState(
        targetValue = reactionProgress,
        animationSpec = tween(250, easing = FastOutSlowInEasing),
        label = "flaskProgress"
    )
    val inf = rememberInfiniteTransition(label = "bubbles")
    val bubblePhase by inf.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "bubblePhase"
    )

    val capacityFactor = ((vinegarMl / 150f) * 0.5f + (bakingSodaGrams / 15f) * 0.5f).coerceIn(0.45f, 1.0f)
    val balloonScale = (0.28f + animProgress * capacityFactor * 0.85f).coerceIn(0.28f, 1.15f)
    val liquidColor by animateColorAsState(
        targetValue = if (animProgress < 0.12f) Color(0xFFFF6B8B) else Color(0xFF00C4B8),
        animationSpec = tween(600),
        label = "liquidTint"
    )

    Canvas(
        modifier = modifier.semantics {
            contentDescription = "Animated Erlenmeyer flask with vinegar, baking soda bubbles, inflating balloon, and cooling thermometer"
        }
    ) {
        val w = size.width
        val h = size.height
        val cx = w * 0.44f
        val flaskBottom = h * 0.88f
        val flaskNeckTop = h * 0.43f
        val flaskBodyTop = h * 0.54f
        val halfNeck = w * 0.055f
        val halfBase = w * 0.19f

        // 1. Inflating Balloon over flask neck
        val bw = halfNeck * 2.2f * balloonScale * 2.2f
        val bh = bw * 0.92f
        val balloonCenter = Offset(cx, flaskNeckTop - bh * 0.52f)
        drawOval(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFCBB8FF), Color(0xFF6B5CE7)),
                center = Offset(balloonCenter.x - bw * 0.15f, balloonCenter.y - bh * 0.15f),
                radius = bw.coerceAtLeast(24f)
            ),
            topLeft = Offset(balloonCenter.x - bw / 2f, balloonCenter.y - bh / 2f),
            size = Size(bw, bh)
        )

        // 2. Liquid inside flask
        val fillFrac = (0.34f + (vinegarMl / 150f) * 0.22f).coerceIn(0.32f, 0.60f)
        val liquidTopY = flaskBottom - (flaskBottom - flaskBodyTop) * fillFrac
        val t = ((liquidTopY - flaskBodyTop) / (flaskBottom - flaskBodyTop)).coerceIn(0f, 1f)
        val liquidHalfTop = halfNeck + (halfBase - halfNeck) * t
        val liqPath = Path().apply {
            moveTo(cx - liquidHalfTop, liquidTopY)
            lineTo(cx + liquidHalfTop, liquidTopY)
            lineTo(cx + halfBase - 3f, flaskBottom - 2f)
            lineTo(cx - halfBase + 3f, flaskBottom - 2f)
            close()
        }
        drawPath(
            path = liqPath,
            brush = Brush.verticalGradient(listOf(liquidColor.copy(alpha = 0.86f), Color(0xFF1A6FB5).copy(alpha = 0.92f)))
        )

        // 3. CO2 gas bubbles rising when reacting
        if (isReacting || animProgress > 0.02f) {
            val bubbleCount = if (isReacting) 16 else 7
            for (i in 0 until bubbleCount) {
                val offsetP = (bubblePhase + i * 0.08f) % 1f
                val by = flaskBottom - 8f - offsetP * (flaskBottom - flaskNeckTop - 10f)
                val bx = cx + sin((i * 1.7f + offsetP * 6f).toDouble()).toFloat() * (halfBase * 0.48f) * (1f - offsetP * 0.65f)
                drawCircle(
                    color = Color.White.copy(alpha = (1f - offsetP * 0.7f) * 0.88f),
                    radius = (3f + (i % 3) * 2.1f),
                    center = Offset(bx, by)
                )
            }
        }

        // Effervescent foam collar
        if (isReacting || (animProgress > 0.05f && animProgress < 0.98f)) {
            drawRoundRect(
                color = Color.White.copy(alpha = 0.72f),
                topLeft = Offset(cx - liquidHalfTop, liquidTopY - 8f),
                size = Size(liquidHalfTop * 2f, 12f),
                cornerRadius = CornerRadius(10f, 10f)
            )
        }

        val flaskPath = Path().apply {
            moveTo(cx - halfNeck, flaskNeckTop)
            lineTo(cx - halfNeck, flaskBodyTop)
            lineTo(cx - halfBase, flaskBottom)
            lineTo(cx + halfBase, flaskBottom)
            lineTo(cx + halfNeck, flaskBodyTop)
            lineTo(cx + halfNeck, flaskNeckTop)
        }
        val flaskStroke = if (isDarkMode) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
        drawPath(flaskPath, flaskStroke, style = Stroke(width = 4.5f))

        // 4. Side Thermometer showing cooling drop visually
        val tx = w * 0.80f
        val thermTop = h * 0.22f
        val thermBot = h * 0.80f
        drawRoundRect(
            color = flaskStroke,
            topLeft = Offset(tx - 8f, thermTop),
            size = Size(16f, thermBot - thermTop),
            cornerRadius = CornerRadius(8f, 8f),
            style = Stroke(3f)
        )
        val coolFrac = ((tempCelsius - 17.0) / 6.0).toFloat().coerceIn(0.18f, 0.88f)
        val mercHeight = (thermBot - thermTop - 16f) * coolFrac
        val thermColor = if (tempCelsius < 20.6) Color(0xFF0EA5E9) else Color(0xFFE11D48)
        drawRect(
            color = thermColor,
            topLeft = Offset(tx - 4f, thermBot - 8f - mercHeight),
            size = Size(8f, mercHeight + 6f)
        )
        drawCircle(thermColor, radius = 14f, center = Offset(tx, thermBot + 4f))
    }
}

@Composable
fun IndicatorDissolvingCanvas(
    mode: Int,
    progress: Float,
    isRunning: Boolean,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val targetColor = when (mode) {
        0 -> Color(0xFFFF477E) // Acid Magenta/Red
        1 -> Color(0xFF8B5CF6) // Neutral Violet
        2 -> Color(0xFF00B8AD) // Base Teal/Turquoise
        else -> Color(0xFF38BDF8) // Aqueous NaCl solution
    }
    val fluidColor by animateColorAsState(
        targetValue = if (progress < 0.08f && mode != 3) Color(0xFF7C3AED).copy(alpha = 0.72f)
        else if (mode == 3) Color(0xFF38BDF8).copy(alpha = 0.55f)
        else targetColor.copy(alpha = 0.85f),
        animationSpec = tween(500),
        label = "indColor"
    )
    val inf = rememberInfiniteTransition(label = "dissolve")
    val drift by inf.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
        label = "drift"
    )

    Canvas(
        modifier = modifier.semantics {
            contentDescription = "Beaker simulation showing dropper color change or NaCl salt dissolving into ions"
        }
    ) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val bkW = w * 0.44f
        val bkTop = h * 0.28f
        val bkBot = h * 0.88f

        // Dropper releasing droplet for indicator modes (0, 1, 2)
        if (mode != 3) {
            val dropColor = when (mode) {
                0 -> Color(0xFFFF477E)
                1 -> Color(0xFFA78BFA)
                else -> Color(0xFF00C4B8)
            }
            val tipY = h * 0.21f
            drawLine(if (isDarkMode) Color(0xFFE2ECFF) else Color(0xFF2B4D6F), Offset(cx - 10f, h * 0.06f), Offset(cx, tipY), strokeWidth = 4f)
            drawLine(if (isDarkMode) Color(0xFFE2ECFF) else Color(0xFF2B4D6F), Offset(cx + 10f, h * 0.06f), Offset(cx, tipY), strokeWidth = 4f)
            if (isRunning || progress in 0.02f..0.95f) {
                val dropFrac = (drift / (2f * PI.toFloat()))
                val dy = tipY + dropFrac * (bkTop + 44f - tipY)
                drawCircle(dropColor, radius = 6f, center = Offset(cx, dy))
            }
        }

        // Liquid volume inside beaker
        val liqTop = bkTop + 34f
        drawRoundRect(
            color = fluidColor,
            topLeft = Offset(cx - bkW / 2f + 4f, liqTop),
            size = Size(bkW - 8f, bkBot - liqTop - 4f),
            cornerRadius = CornerRadius(12f, 12f)
        )

        if (mode == 3) {
            // Solid NaCl crystal lattice cubes shrinking + hydrated Na+ / Cl- ions dispersing
            val crystalSize = ((1f - progress * 0.85f) * 18f).coerceAtLeast(2.5f)
            val crystalStroke = if (isDarkMode) Color.White else Color(0xFF475569)
            for (c in -2..2) {
                val crX = cx + c * 15f
                val crY = bkBot - 16f - (if (c % 2 == 0) 8f else 0f)
                drawRect(Color.White.copy(alpha = 0.92f), Offset(crX - crystalSize / 2f, crY - crystalSize / 2f), Size(crystalSize, crystalSize))
                drawRect(crystalStroke.copy(alpha = 0.45f), Offset(crX - crystalSize / 2f, crY - crystalSize / 2f), Size(crystalSize, crystalSize), style = Stroke(1.2f))
            }
            val ionCount = (progress * 16).toInt().coerceAtLeast(2)
            for (i in 0 until ionCount) {
                val ang = drift + i * 0.8f
                val px = cx + cos(ang) * (bkW * 0.30f * progress.coerceAtLeast(0.18f))
                val py = bkBot - 22f - ((i * 11f + progress * 90f) % (bkBot - liqTop - 24f))
                drawCircle(
                    color = if (i % 2 == 0) Color(0xFF7C5CFF) else Color(0xFF10B981),
                    radius = if (i % 2 == 0) 6.5f else 8.5f,
                    center = Offset(px, py)
                )
            }
        } else {
            // Color diffusion swirls
            if (isRunning || progress > 0.05f) {
                for (i in 0 until 6) {
                    val ang = drift + i * 1.05f
                    val px = cx + cos(ang) * (bkW * 0.25f)
                    val py = (liqTop + bkBot) / 2f + sin(ang * 1.3f) * 26f
                    drawCircle(Color.White.copy(alpha = 0.40f), radius = 7f, center = Offset(px, py))
                }
            }
        }

        val beakerStroke = if (isDarkMode) Color(0xFFE2ECFF) else Color(0xFF2B4D6F)
        val path = Path().apply {
            moveTo(cx - bkW / 2f, bkTop)
            lineTo(cx - bkW / 2f, bkBot)
            lineTo(cx + bkW / 2f, bkBot)
            lineTo(cx + bkW / 2f, bkTop)
        }
        drawPath(path, beakerStroke, style = Stroke(4.5f))
    }
}
