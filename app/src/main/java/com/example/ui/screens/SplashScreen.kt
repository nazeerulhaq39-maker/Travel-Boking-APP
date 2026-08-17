package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.NasoLogoBadge
import com.example.ui.theme.NasoNavy
import com.example.ui.theme.NasoTextSecondary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onContinue: () -> Unit
) {
    var progress by remember { mutableFloatStateOf(0.1f) }

    LaunchedEffect(Unit) {
        delay(300)
        progress = 0.85f
        delay(1200)
        progress = 1.0f
        delay(400)
        onContinue()
    }

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 800),
        label = "progress"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F8))
            .clickable { onContinue() }
    ) {
        // Decorative geometric rhombus floating pattern
        Canvas(modifier = Modifier.fillMaxSize()) {
            val rhombColor = Color(0xFFE9EAF0)
            val w = size.width
            val h = size.height

            fun drawRhombus(center: Offset, sizeDp: Float) {
                val path = Path().apply {
                    moveTo(center.x, center.y - sizeDp)
                    lineTo(center.x + sizeDp, center.y)
                    lineTo(center.x, center.y + sizeDp)
                    lineTo(center.x - sizeDp, center.y)
                    close()
                }
                drawPath(path, rhombColor)
            }

            drawRhombus(Offset(w * 0.22f, h * 0.08f), 45f)
            drawRhombus(Offset(w * 0.82f, h * 0.07f), 52f)
            drawRhombus(Offset(w * 0.18f, h * 0.28f), 48f)
            drawRhombus(Offset(w * 0.84f, h * 0.28f), 50f)
            drawRhombus(Offset(w * 0.16f, h * 0.50f), 56f)
            drawRhombus(Offset(w * 0.86f, h * 0.51f), 54f)
            drawRhombus(Offset(w * 0.22f, h * 0.72f), 50f)
            drawRhombus(Offset(w * 0.80f, h * 0.73f), 48f)
            drawRhombus(Offset(w * 0.20f, h * 0.96f), 54f)
            drawRhombus(Offset(w * 0.82f, h * 0.95f), 50f)
        }

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NasoLogoBadge(
                size = 110.dp,
                cornerRadius = 24.dp,
                elevation = 10.dp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "NASO",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NasoNavy,
                letterSpacing = 2.5.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "SEAMLESS EXPLORATION",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = NasoTextSecondary,
                letterSpacing = 3.5.sp
            )
        }

        // Bottom progress indicator
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 48.dp, start = 80.dp, end = 80.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(Color(0xFFE2E8F0), RoundedCornerShape(2.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .background(NasoNavy, RoundedCornerShape(2.dp))
                )
            }
        }
    }
}
