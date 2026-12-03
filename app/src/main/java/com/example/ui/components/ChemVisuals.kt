package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun AnimatedMoleculeBackdrop(
    modifier: Modifier = Modifier,
    alphaScale: Float = 0.28f
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    val transition = rememberInfiniteTransition(label = "molecules")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "moleculePhase"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Floating hexagon (benzene-inspired) in top-right
        val hexCenter = Offset(
            x = w * 0.82f + cos(phase) * 14f,
            y = h * 0.18f + sin(phase) * 12f
        )
        val hexR = 54f
        val hexPath = Path()
        val hexNodes = (0 until 6).map { idx ->
            val a = phase * 0.25f + idx * (PI / 3f).toFloat()
            Offset(hexCenter.x + cos(a) * hexR, hexCenter.y + sin(a) * hexR)
        }
        hexNodes.forEachIndexed { index, pt ->
            if (index == 0) hexPath.moveTo(pt.x, pt.y) else hexPath.lineTo(pt.x, pt.y)
        }
        hexPath.close()
        drawPath(
            path = hexPath,
            color = primary.copy(alpha = alphaScale * 0.65f),
            style = Stroke(width = 2.5f)
        )
        hexNodes.forEach { node ->
            drawCircle(
                color = primary.copy(alpha = alphaScale),
                radius = 5.5f,
                center = node
            )
        }

        // Orbiting diatomic/triatomic molecule in bottom-left
        val molCenter = Offset(
            x = w * 0.16f + sin(phase * 0.8f) * 18f,
            y = h * 0.78f + cos(phase * 0.8f) * 14f
        )
        val arm1 = Offset(
            molCenter.x + cos(phase + 0.5f) * 44f,
            molCenter.y + sin(phase + 0.5f) * 44f
        )
        val arm2 = Offset(
            molCenter.x + cos(phase + 2.6f) * 44f,
            molCenter.y + sin(phase + 2.6f) * 44f
        )
        drawLine(
            color = secondary.copy(alpha = alphaScale * 0.8f),
            start = molCenter,
            end = arm1,
            strokeWidth = 3f
        )
        drawLine(
            color = secondary.copy(alpha = alphaScale * 0.8f),
            start = molCenter,
            end = arm2,
            strokeWidth = 3f
        )
        drawCircle(color = secondary.copy(alpha = alphaScale), radius = 10f, center = molCenter)
        drawCircle(color = tertiary.copy(alpha = alphaScale), radius = 7f, center = arm1)
        drawCircle(color = primary.copy(alpha = alphaScale), radius = 7f, center = arm2)

        // Subtle ambient electron particles
        for (i in 0 until 8) {
            val px = ((w / 8f) * i + sin(phase + i) * 24f).coerceIn(0f, w)
            val py = (h * ((i * 0.13f + 0.1f) % 0.9f) + cos(phase * 1.1f + i) * 18f)
            drawCircle(
                color = (if (i % 2 == 0) primary else secondary).copy(alpha = alphaScale * 0.45f),
                radius = 3.5f + (i % 3),
                center = Offset(px, py)
            )
        }
    }
}

@Composable
fun AnimatedAtomBadge(modifier: Modifier = Modifier) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    val transition = rememberInfiniteTransition(label = "atomBadge")
    val spin by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(7000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "atomSpin"
    )

    Canvas(modifier = modifier) {
        val c = Offset(size.width / 2f, size.height / 2f)
        val rx = size.minDimension * 0.44f
        val ry = size.minDimension * 0.18f

        listOf(0f, 60f, 120f).forEachIndexed { idx, angle ->
            rotate(degrees = angle + spin * 0.35f, pivot = c) {
                drawOval(
                    color = (if (idx % 2 == 0) primary else secondary).copy(alpha = 0.7f),
                    topLeft = Offset(c.x - rx, c.y - ry),
                    size = androidx.compose.ui.geometry.Size(rx * 2f, ry * 2f),
                    style = Stroke(width = 2.6f)
                )
            }
        }
        drawCircle(
            color = primary,
            radius = size.minDimension * 0.12f,
            center = c
        )
        val rad = Math.toRadians(spin.toDouble())
        val ePos = Offset(
            c.x + (cos(rad) * rx).toFloat(),
            c.y + (sin(rad) * ry).toFloat()
        )
        drawCircle(color = tertiary, radius = size.minDimension * 0.06f, center = ePos)
    }
}

private data class ConfettiPiece(
    val xFraction: Float,
    val speed: Float,
    val size: Float,
    val colorIndex: Int,
    val phaseOffset: Float
)

@Composable
fun CelebrationConfettiOverlay(
    visible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!visible) return
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val palette = listOf(primary, secondary, ChemGold, ChemEmerald, ChemAmber)

    val pieces = remember {
        val rng = Random(42)
        List(56) {
            ConfettiPiece(
                xFraction = rng.nextFloat(),
                speed = 0.55f + rng.nextFloat() * 0.85f,
                size = 8f + rng.nextFloat() * 10f,
                colorIndex = rng.nextInt(5),
                phaseOffset = rng.nextFloat() * 6.28f
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "confetti")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confettiFall"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        pieces.forEach { p ->
            val y = ((progress * p.speed + p.phaseOffset / 6.28f) % 1.0f) * h
            val x = (p.xFraction * w + sin((progress * 10f + p.phaseOffset).toDouble()).toFloat() * 24f)
                .coerceIn(0f, w)
            val c: Color = palette[p.colorIndex]
            rotate(degrees = progress * 360f * p.speed, pivot = Offset(x, y)) {
                drawRect(
                    color = c.copy(alpha = 0.88f),
                    topLeft = Offset(x - p.size / 2f, y - p.size / 3f),
                    size = androidx.compose.ui.geometry.Size(p.size, p.size * 0.6f)
                )
            }
        }
    }
}
