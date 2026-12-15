package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.TeacherAttribution
import kotlinx.coroutines.delay

@Composable
fun AnimatedChemSplash(
    isArabic: Boolean,
    animationsEnabled: Boolean,
    onFinished: () -> Unit
) {
    var started by remember { mutableStateOf(false) }
    val alphaAnim by animateFloatAsState(
        targetValue = if (started) 1f else 0.15f,
        animationSpec = tween(durationMillis = if (animationsEnabled) 650 else 0),
        label = "splashAlpha"
    )
    val scaleAnim by animateFloatAsState(
        targetValue = if (started) 1f else 0.84f,
        animationSpec = tween(durationMillis = if (animationsEnabled) 700 else 0),
        label = "splashScale"
    )
    val inf = rememberInfiniteTransition(label = "orbit")
    val angle by inf.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "orbitAngle"
    )

    LaunchedEffect(Unit) {
        started = true
        delay(if (animationsEnabled) 1500L else 550L)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF061229), Color(0xFF0A2444), Color(0xFF041326))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .alpha(alphaAnim)
                .scale(scaleAnim),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(modifier = Modifier.size(180.dp), contentAlignment = Alignment.Center) {
                if (animationsEnabled) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val c = Offset(size.width / 2f, size.height / 2f)
                        rotate(angle, pivot = c) {
                            drawOval(
                                color = Color(0xFF00E5D4).copy(alpha = 0.55f),
                                topLeft = Offset(8f, size.height * 0.28f),
                                size = size.copy(width = size.width - 16f, height = size.height * 0.44f),
                                style = Stroke(3.5f)
                            )
                        }
                        rotate(-angle * 0.8f, pivot = c) {
                            drawOval(
                                color = Color(0xFFA282FF).copy(alpha = 0.55f),
                                topLeft = Offset(8f, size.height * 0.28f),
                                size = size.copy(width = size.width - 16f, height = size.height * 0.44f),
                                style = Stroke(3.5f)
                            )
                        }
                    }
                }
                Image(
                    painter = painterResource(id = R.drawable.img_splash_chem_emblem_1796709125045),
                    contentDescription = "Chemistry Universe Emblem",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(134.dp)
                        .clip(CircleShape)
                )
            }

            Text(
                text = if (isArabic) "عالم الكيمياء | Chemistry Universe" else "Chemistry Universe | عالم الكيمياء",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Text(
                text = if (isArabic) "منصة الكيمياء التفاعلية المتكاملة للصف العاشر" else "Interactive Grade 10 Chemistry Learning Platform",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF8FFCF1),
                textAlign = TextAlign.Center
            )

            Surface(
                color = Color.White.copy(alpha = 0.12f),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = "${TeacherAttribution.NAME_AR}  •  ${TeacherAttribution.NAME_EN}",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color(0xFFFFD57A),
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(6.dp))
            TextButton(onClick = onFinished) {
                Text(if (isArabic) "متابعة الآن →" else "Enter →", color = Color(0xFF00E5D4))
            }
        }
    }
}
