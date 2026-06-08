package com.example.customdesign.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.customdesign.theme.CustomDesignTheme

sealed interface CustomButtonStyle {
    data class Filled(val color: Color = Color(0xFF6366F1)) : CustomButtonStyle
    data class Outlined(val color: Color = Color(0xFF6366F1)) : CustomButtonStyle
    data class Gradient(val brush: Brush? = null) : CustomButtonStyle
    data class Glow(val color: Color = Color(0xFF8B5CF6), val glowColor: Color = Color(0xFF8B5CF6)) : CustomButtonStyle
    data class Glassmorphic(val color: Color = Color(0xFF6366F1)) : CustomButtonStyle
}

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    style: CustomButtonStyle,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(targetValue = if (isPressed) 0.95f else 1.0f)

    val contentModifier = Modifier
        .clip(RoundedCornerShape(12.dp))
        .clickable(
            interactionSource = interactionSource,
            indication = androidx.compose.foundation.LocalIndication.current,
            enabled = enabled,
            onClick = onClick
        )
        .padding(horizontal = 24.dp, vertical = 14.dp)

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .width(IntrinsicSize.Max),
        contentAlignment = Alignment.Center
    ) {
        when (style) {
            is CustomButtonStyle.Filled -> {
                val bg = if (enabled) style.color else Color(0xFFE2E8F0)
                val textColor = if (enabled) Color.White else Color(0xFF94A3B8)
                Box(
                    modifier = Modifier
                        .background(bg, RoundedCornerShape(12.dp))
                        .then(contentModifier)
                ) {
                    ButtonContent(text = text, textColor = textColor, icon = icon)
                }
            }
            is CustomButtonStyle.Outlined -> {
                val borderColor = if (enabled) style.color else Color(0xFFCBD5E1)
                val textColor = if (enabled) style.color else Color(0xFF94A3B8)
                Box(
                    modifier = Modifier
                        .border(2.dp, borderColor, RoundedCornerShape(12.dp))
                        .background(Color.Transparent, RoundedCornerShape(12.dp))
                        .then(contentModifier)
                ) {
                    ButtonContent(text = text, textColor = textColor, icon = icon)
                }
            }
            is CustomButtonStyle.Gradient -> {
                val gradient = if (enabled) {
                    style.brush ?: CustomDesignTheme.gradients.primary
                } else {
                    Brush.linearGradient(listOf(Color(0xFFE2E8F0), Color(0xFFCBD5E1)))
                }
                val textColor = if (enabled) Color.White else Color(0xFF94A3B8)
                Box(
                    modifier = Modifier
                        .background(gradient, RoundedCornerShape(12.dp))
                        .then(contentModifier)
                ) {
                    ButtonContent(text = text, textColor = textColor, icon = icon)
                }
            }
            is CustomButtonStyle.Glow -> {
                val bg = if (enabled) style.color else Color(0xFF8B5CF6)
                val textColor = if (enabled) Color.White else Color(0xFF94A3B8)
                val shadowColor = if (enabled) style.glowColor else Color.Transparent

                Box(
                    modifier = Modifier
                        .drawBehind {
                            if (enabled) {
                                val paint = Paint().apply {
                                    color = shadowColor
                                    asFrameworkPaint().apply {
                                        setShadowLayer(
                                            24f, // Blur radius
                                            0f, // Offset X
                                            4f, // Offset Y
                                            shadowColor.toArgb()
                                        )
                                    }
                                }
                                drawIntoCanvas { canvas ->
                                    canvas.drawRoundRect(
                                        left = 0f,
                                        top = 0f,
                                        right = size.width,
                                        bottom = size.height,
                                        radiusX = 12.dp.toPx(),
                                        radiusY = 12.dp.toPx(),
                                        paint = paint
                                    )
                                }
                            }
                        }
                        .background(bg, RoundedCornerShape(12.dp))
                        .then(contentModifier)
                ) {
                    ButtonContent(text = text, textColor = textColor, icon = icon)
                }
            }
            is CustomButtonStyle.Glassmorphic -> {
                val tintColor = if (enabled) style.color else Color(0xFF94A3B8)
                Box(
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                        .then(contentModifier)
                ) {
                    ButtonContent(text = text, textColor = tintColor, icon = icon)
                }
            }
        }
    }
}

@Composable
private fun ButtonContent(
    text: String,
    textColor: Color,
    icon: ImageVector?
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            color = textColor,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}
