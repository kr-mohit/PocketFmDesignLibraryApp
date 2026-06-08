package com.example.customdesign.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class CustomGradients(
    val primary: Brush,
    val neon: Brush,
    val sunset: Brush,
    val ocean: Brush,
    val forest: Brush,
    val muted: Brush
)

val LocalCustomGradients = staticCompositionLocalOf {
    CustomGradients(
        primary = PrimaryGradient,
        neon = NeonGlowGradient,
        sunset = SunsetGradient,
        ocean = OceanGradient,
        forest = ForestGradient,
        muted = MutedGradient
    )
}

private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    secondary = LightSecondary,
    background = LightBackground,
    surface = LightSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1E293B),
    onSurface = Color(0xFF1E293B)
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    secondary = DarkSecondary,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Color(0xFFF1F5F9),
    onSurface = Color(0xFFF1F5F9)
)

@Composable
fun CustomDesignTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val customGradients = CustomGradients(
        primary = PrimaryGradient,
        neon = NeonGlowGradient,
        sunset = SunsetGradient,
        ocean = OceanGradient,
        forest = ForestGradient,
        muted = MutedGradient
    )

    CompositionLocalProvider(
        LocalCustomGradients provides customGradients
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = CustomTypography,
            content = content
        )
    }
}

object CustomDesignTheme {
    val gradients: CustomGradients
        @Composable
        get() = LocalCustomGradients.current
}
