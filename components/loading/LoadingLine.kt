package com.androiduilab.components.loading

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * A soft grey line that fades in and out where text will appear.
 *
 * Put a few under each other while a list loads. [widthPart] is how much
 * of the space it fills, so 0.6f looks like a short last line.
 */
@Composable
fun LoadingLine(
    modifier: Modifier = Modifier,
    widthPart: Float = 1f,
    height: Dp = 16.dp,
) {
    val fade by rememberInfiniteTransition(label = "loading").animateFloat(
        initialValue = 1f,
        targetValue = 0.4f,
        animationSpec = infiniteRepeatable(tween(durationMillis = 800), RepeatMode.Reverse),
        label = "fade",
    )
    Box(
        modifier
            .fillMaxWidth(widthPart)
            .height(height)
            .graphicsLayer { alpha = fade }
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(4.dp)),
    )
}
