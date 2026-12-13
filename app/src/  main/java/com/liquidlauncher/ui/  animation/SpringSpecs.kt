package com.liquidlauncher.ui.animation

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring

object SpringSpecs {

    /** iOS-style snappy — dock, general UI */
    val snappy = spring<Float>(
        dampingRatio = 0.75f,
        stiffness = Spring.StiffnessMediumLow
    )

    /** Icon press — quick bounce */
    val iconPress = spring<Float>(
        dampingRatio = 0.55f,
        stiffness = 1200f
    )

    /** App drawer open — heavy smooth */
    val drawer = spring<Float>(
        dampingRatio = 0.85f,
        stiffness = Spring.StiffnessLow
    )

    /** ColorOS easing curve */
    val colorOsEasing = CubicBezierEasing(0.25f, 0.1f, 0.25f, 1f)
}
