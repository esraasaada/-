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
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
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

enum class TeacherExpressionState {
    TEACHING,
    SPEAKING,
    THINKING,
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
        TeacherExpressionState.TEACHING -> MaterialTheme.colorScheme.primary
    }

    val badgeIcon = when (expression) {
        TeacherExpressionState.SPEAKING -> Icons.Default.GraphicEq
        TeacherExpressionState.THINKING -> Icons.Default.AutoAwesome
        TeacherExpressionState.CELEBRATING -> Icons.Default.EmojiEvents
        TeacherExpressionState.TEACHING -> Icons.Default.School
    }

    val pulseScale: Float
    val waveAlpha: Float
    val waveRadiusFactor: Float

    if (animationsEnabled) {
        val transition = rememberInfiniteTransition(label = "teacher_avatar_motion")
        val breath by transition.animateFloat(
            initialValue = 1.0f,
            targetValue = if (expression == TeacherExpressionState.SPEAKING) 1.05f else 1.025f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (expression == TeacherExpressionState.SPEAKING) 620 else 1900,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Reverse
            ),
            label = "breath_scale"
        )
        val ripple by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (expression == TeacherExpressionState.SPEAKING) 1050 else 2200,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Restart
            ),
            label = "wave_ripple"
        )
        pulseScale = breath
        waveAlpha = if (expression == TeacherExpressionState.SPEAKING || expression == TeacherExpressionState.THINKING) {
            (1f - ripple) * 0.55f
        } else {
            (1f - ripple) * 0.20f
        }
        waveRadiusFactor = 0.44f + ripple * 0.14f
    } else {
        pulseScale = 1f
        waveAlpha = 0f
        waveRadiusFactor = 0.45f
    }

    val a11y = if (isArabic) {
        "المعلم الافتراضي ثلاثي الأبعاد الأستاذ عمر فرج الله"
    } else {
        "Animated 3D Chemistry Teacher Mr. Omar Farajallah"
    }

    Box(
        modifier = modifier
            .size(size + 14.dp)
            .semantics { contentDescription = a11y }
            .then(if (onTap != null) Modifier.clickable(onClick = onTap) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        if (waveAlpha > 0.01f) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    color = ringColor.copy(alpha = waveAlpha),
                    radius = this.size.minDimension * waveRadiusFactor,
                    style = Stroke(width = 4f)
                )
            }
        }

        Image(
            painter = painterResource(id = R.drawable.img_male_chem_teacher_3d_1796709127033),
            contentDescription = a11y,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(size)
                .scale(pulseScale)
                .clip(CircleShape)
                .border(2.5.dp, ringColor, CircleShape)
        )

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
