package com.liquidlauncher.ui.animation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.pressDepth(
    pressed: Boolean,
    pressedScale: Float = 0.88f,
    pressedBlur: Float = 2f,
    cornerRadius: Int = 16
): Modifier {
    val scale by animateFloatAsState(
        targetValue = if (pressed) pressedScale else 1f,
        animationSpec = SpringSpecs.iconPress,
        label = "pressScale"
    )
    val blurAmount by animateFloatAsState(
        targetValue = if (pressed) pressedBlur else 0f,
        animationSpec = SpringSpecs.iconPress,
        label = "pressBlur"
    )
    val shadow by animateFloatAsState(
        targetValue = if (pressed) 2f else 8f,
        animationSpec = SpringSpecs.iconPress,
        label = "pressShadow"
    )

    return this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
            shadowElevation = shadow
            shape = RoundedCornerShape(cornerRadius.dp)
            clip = false
        }
        .then(
            if (blurAmount > 0.5f) Modifier.blur(blurAmount.dp) else Modifier
        )
}
