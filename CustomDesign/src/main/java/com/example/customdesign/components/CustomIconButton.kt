package com.example.customdesign.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

sealed interface CustomIconButtonStyle {
    data class Standard(val color: Color = Color(0xFF6366F1)) : CustomIconButtonStyle
    data class Outlined(val color: Color = Color(0xFF6366F1)) : CustomIconButtonStyle
    data class Glow(val color: Color = Color(0xFF8B5CF6), val glowColor: Color = Color(0xFF8B5CF6)) : CustomIconButtonStyle
    data class Glassmorphic(val color: Color = Color(0xFF6366F1)) : CustomIconButtonStyle
    data class Stateful(
        val checked: Boolean,
        val checkedIcon: ImageVector? = null,
        val activeColor: Color = Color(0xFFEF4444),
        val inactiveColor: Color = Color(0xFF94A3B8)
    ) : CustomIconButtonStyle
}

@Composable
fun CustomIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    style: CustomIconButtonStyle,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentDescription: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(targetValue = if (isPressed) 0.9f else 1.0f)

    val contentModifier = Modifier
        .size(44.dp)
        .clip(CircleShape)
        .clickable(
            interactionSource = interactionSource,
            indication = androidx.compose.foundation.LocalIndication.current,
            enabled = enabled,
            onClick = onClick
        )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        contentAlignment = Alignment.Center
    ) {
        when (style) {
            is CustomIconButtonStyle.Standard -> {
                val bg = if (enabled) style.color.copy(alpha = 0.1f) else Color(0xFFF1F5F9)
                val iconTint = if (enabled) style.color else Color(0xFF94A3B8)

                Box(
                    modifier = Modifier
                        .background(bg, CircleShape)
                        .then(contentModifier),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = contentDescription,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            is CustomIconButtonStyle.Outlined -> {
                val borderColor = if (enabled) style.color else Color(0xFFCBD5E1)
                val iconTint = if (enabled) style.color else Color(0xFF94A3B8)

                Box(
                    modifier = Modifier
                        .border(1.5.dp, borderColor, CircleShape)
                        .background(Color.Transparent, CircleShape)
                        .then(contentModifier),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = contentDescription,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            is CustomIconButtonStyle.Glow -> {
                val bg = if (enabled) style.color else Color(0xFFE2E8F0)
                val iconTint = if (enabled) Color.White else Color(0xFF94A3B8)
                val shadowColor = if (enabled) style.glowColor else Color.Transparent

                Box(
                    modifier = Modifier
                        .drawBehind {
                            if (enabled) {
                                val paint = Paint().apply {
                                    color = shadowColor
                                    asFrameworkPaint().apply {
                                        setShadowLayer(
                                            20f,
                                            0f,
                                            4f,
                                            shadowColor.toArgb()
                                        )
                                    }
                                }
                                drawIntoCanvas { canvas ->
                                    canvas.drawCircle(
                                        center = center,
                                        radius = size.minDimension / 2f,
                                        paint = paint
                                    )
                                }
                            }
                        }
                        .background(bg, CircleShape)
                        .then(contentModifier),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = contentDescription,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            is CustomIconButtonStyle.Glassmorphic -> {
                val tintColor = if (enabled) style.color else Color(0xFF94A3B8)

                Box(
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.08f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.15f), CircleShape)
                        .then(contentModifier),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = contentDescription,
                        tint = tintColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            is CustomIconButtonStyle.Stateful -> {
                val rotationAngle by animateFloatAsState(targetValue = if (style.checked) 45f else 0f)
                val iconTint by animateColorAsState(targetValue = if (style.checked) style.activeColor else style.inactiveColor)
                val bg by animateColorAsState(
                    targetValue = if (style.checked) style.activeColor.copy(alpha = 0.1f) else style.inactiveColor.copy(alpha = 0.05f)
                )

                Box(
                    modifier = Modifier
                        .background(bg, CircleShape)
                        .then(contentModifier),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (style.checked && style.checkedIcon != null) style.checkedIcon else icon,
                        contentDescription = contentDescription,
                        tint = iconTint,
                        modifier = Modifier
                            .size(20.dp)
                            .graphicsLayer {
                                rotationZ = rotationAngle
                            }
                    )
                }
            }
        }
    }
}
