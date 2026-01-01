package com.trackmyhours.presentation.theme

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun Modifier.shimmer(
    enabled: Boolean = true,
    durationMillis: Int = 900,
    tilt: Float = 20f,
    baseAlpha: Float = 0.55f,
    highlightAlpha: Float = 0.85f,
): Modifier = composed {
    if (!enabled) return@composed this

    // Use graphicsLayer to make BlendMode work reliably on Android
    val transition = rememberInfiniteTransition(label = "shimmer")
    val progress by transition.animateFloat(
        initialValue = -1f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerProgress"
    )

    this
        .graphicsLayer(alpha = 0.99f)
        .drawWithContent {
            drawContent()

            val w = size.width
            val h = size.height

            // Move gradient across the component
            val startX = progress * w
            val start = Offset(startX, 0f)
            val end = Offset(startX + w / tilt, h)

            val brush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = baseAlpha),
                    Color.White.copy(alpha = highlightAlpha),
                    Color.White.copy(alpha = baseAlpha),
                ),
                start = start,
                end = end
            )

            // Overlay shimmer on top of existing placeholder background
            drawRect(
                brush = brush,
                blendMode = BlendMode.SrcAtop
            )
        }
}