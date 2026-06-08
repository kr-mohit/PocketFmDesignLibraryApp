package com.example.customdesign.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Basic Brand Colors
val LightPrimary = Color(0xFF6366F1) // Indigo 500
val LightSecondary = Color(0xFFEC4899) // Pink 500
val LightBackground = Color(0xFFF8FAFC) // Slate 50
val LightSurface = Color(0xFFFFFFFF)

val DarkPrimary = Color(0xFF818CF8) // Indigo 400
val DarkSecondary = Color(0xFFF472B6) // Pink 400
val DarkBackground = Color(0xFF0F172A) // Slate 900
val DarkSurface = Color(0xFF1E293B) // Slate 800

// Neon & Glow Colors
val NeonGreen = Color(0xFF10B981) // Emerald 500
val NeonGreenGlow = Color(0x6610B981)
val NeonBlue = Color(0xFF06B6D4) // Cyan 500
val NeonBlueGlow = Color(0x6606B6D4)
val NeonPurple = Color(0xFF8B5CF6) // Violet 500
val NeonPurpleGlow = Color(0x668B5CF6)
val NeonPink = Color(0xFFEC4899)
val NeonPinkGlow = Color(0x66EC4899)

// Beautiful Gradients
val PrimaryGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF6366F1), Color(0xFFEC4899))
)

val NeonGlowGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF06B6D4), Color(0xFF8B5CF6))
)

val SunsetGradient = Brush.linearGradient(
    colors = listOf(Color(0xFFF59E0B), Color(0xFFEF4444))
)

val OceanGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF3B82F6), Color(0xFF06B6D4))
)

val ForestGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF10B981), Color(0xFF3B82F6))
)

val MutedGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF64748B), Color(0xFF94A3B8))
)
