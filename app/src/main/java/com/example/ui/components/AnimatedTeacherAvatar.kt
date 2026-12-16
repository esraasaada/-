package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WavingHand
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.ChemGold
import kotlin.math.sin

enum class TeacherExpressionState {
    GREETING,
    TEACHING,
    SPEAKING,
    THINKING,
    HINTING,
    CELEBRATING
}

@Composable
fun AnimatedTeacherAvatar(
    expression: TeacherExpressionState,
    animationsEnabled: Boolean,
    isArabic: Boolean,
    size: Dp = 74.dp,
    onTap: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val ringColor = when (expression) {
        TeacherExpressionState.SPEAKING -> ChemEmerald
        TeacherExpressionState.THINKING -> ChemAmber
        TeacherExpressionState.CELEBRATING -> ChemGold
        TeacherExpressionState.HINTING -> Color(0xFF0EA5E9)
        TeacherExpressionState.GREETING, TeacherExpressionState.TEACHING -> MaterialTheme.colorScheme.primary
    }

    val badgeIcon = when (expression) {
        TeacherExpressionState.SPEAKING -> Icons.Default.GraphicEq
        TeacherExpressionState.THINKING -> Icons.Default.AutoAwesome
        TeacherExpressionState.CELEBRATING -> Icons.Default.EmojiEvents
        TeacherExpressionState.HINTING -> Icons.Default.Lightbulb
        TeacherExpressionState.GREETING -> Icons.Default.WavingHand
        TeacherExpressionState.TEACHING -> Icons.Default.School
    }

    val pulseScale: Float
    val nodRotation: Float
    val waveAlpha: Float
    val waveRadiusFactor: Float
    val blinkPhase: Float
    val mouthOpen: Float
    val gesturePhase: Float

    if (animationsEnabled) {
        val transition = rememberInfiniteTransition(label = "teacher_avatar_motion")
        val breath by transition.animateFloat(
            initialValue = 1.0f,
            targetValue = if (expression == TeacherExpressionState.SPEAKING) 1.055f else 1.028f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (expression == TeacherExpressionState.SPEAKING) 580 else 1850,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Reverse
            ),
            label = "breath_scale"
        )
        val nod by transition.animateFloat(
            initialValue = -1.8f,
            targetValue = 1.8f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (expression == TeacherExpressionState.SPEAKING || expression == TeacherExpressionState.GREETING) 900 else 2400,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Reverse
            ),
            label = "nod_tilt"
        )
        val ripple by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (expression == TeacherExpressionState.SPEAKING) 950 else 2200,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Restart
            ),
            label = "wave_ripple"
        )
        val blink by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 3600),
                repeatMode = RepeatMode.Restart
            ),
            label = "eye_blink"
        )
        val speakCycle by transition.animateFloat(
            initialValue = 0f,
            targetValue = 6.283f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 480),
                repeatMode = RepeatMode.Restart
            ),
            label = "speak_mouth"
        )
        pulseScale = breath
        nodRotation = if (expression == TeacherExpressionState.THINKING) -2.2f else nod
        waveAlpha = if (expression == TeacherExpressionState.SPEAKING || expression == TeacherExpressionState.THINKING || expression == TeacherExpressionState.CELEBRATING) {
            (1f - ripple) * 0.58f
        } else {
            (1f - ripple) * 0.22f
        }
        waveRadiusFactor = 0.44f + ripple * 0.14f
        blinkPhase = blink
        mouthOpen = if (expression == TeacherExpressionState.SPEAKING) ((sin(speakCycle) + 1f) * 0.5f) else 0f
        gesturePhase = ripple
    } else {
        pulseScale = 1f
        nodRotation = 0f
        waveAlpha = 0f
        waveRadiusFactor = 0.45f
        blinkPhase = 0f
        mouthOpen = 0f
        gesturePhase = 0f
    }

    val a11y = if (isArabic) {
        "المعلم الافتراضي ثلاثي الأبعاد — إعداد المعلمة: إسراء أبو سعادة"
    } else {
        "Animated 3D Chemistry Teacher — Prepared by: Mrs. Israa Abu Saada"
    }

    Box(
        modifier = modifier
            .size(size + 16.dp)
            .semantics { contentDescription = a11y }
            .then(if (onTap != null) Modifier.clickable(onClick = onTap) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        if (animationsEnabled) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                if (waveAlpha > 0.01f) {
                    drawCircle(
                        color = ringColor.copy(alpha = waveAlpha),
                        radius = this.size.minDimension * waveRadiusFactor,
                        style = Stroke(width = 4f)
                    )
                }
                // Subtle animated gesture orbit dot showing active teaching/hinting state
                val angle = gesturePhase * 6.283f
                val orbitR = this.size.minDimension * 0.46f
                val gx = center.x + kotlin.math.cos(angle.toDouble()).toFloat() * orbitR
                val gy = center.y + kotlin.math.sin(angle.toDouble()).toFloat() * orbitR
                if (expression == TeacherExpressionState.SPEAKING || expression == TeacherExpressionState.HINTING || expression == TeacherExpressionState.CELEBRATING) {
                    drawCircle(
                        color = ringColor.copy(alpha = 0.78f),
                        radius = 4.5f,
                        center = Offset(gx, gy)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .size(size)
                .scale(pulseScale)
                .graphicsLayer { rotationZ = nodRotation }
                .clip(CircleShape)
                .border(2.5.dp, ringColor, CircleShape)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_male_chem_teacher_3d_1796709127033),
                contentDescription = a11y,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            if (animationsEnabled) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Natural periodic eye blink overlay over upper face region
                    if (blinkPhase > 0.94f) {
                        val blinkTint = Color(0xFFF3C6A5).copy(alpha = 0.65f)
                        drawLine(
                            color = blinkTint,
                            start = Offset(this.size.width * 0.37f, this.size.height * 0.34f),
                            end = Offset(this.size.width * 0.45f, this.size.height * 0.34f),
                            strokeWidth = 3.5f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = blinkTint,
                            start = Offset(this.size.width * 0.55f, this.size.height * 0.34f),
                            end = Offset(this.size.width * 0.63f, this.size.height * 0.34f),
                            strokeWidth = 3.5f,
                            cap = StrokeCap.Round
                        )
                    }
                    // Voice equalizer arc near chin when speaking
                    if (expression == TeacherExpressionState.SPEAKING && mouthOpen > 0.1f) {
                        val eqH = 3.dp.toPx() + mouthOpen * 6.dp.toPx()
                        drawArc(
                            color = ChemEmerald.copy(alpha = 0.85f),
                            startAngle = 15f,
                            sweepAngle = 150f,
                            useCenter = false,
                            topLeft = Offset(this.size.width * 0.38f, this.size.height * 0.78f - eqH / 2f),
                            size = Size(this.size.width * 0.24f, eqH),
                            style = Stroke(width = 3f, cap = StrokeCap.Round)
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(2.dp)
                .size(24.dp)
                .clip(CircleShape)
                .background(ringColor)
                .border(1.5.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = badgeIcon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}
