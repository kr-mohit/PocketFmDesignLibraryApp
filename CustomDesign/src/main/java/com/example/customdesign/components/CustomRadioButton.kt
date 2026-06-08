package com.example.customdesign.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

sealed interface CustomRadioButtonStyle {
    data class Standard(val color: Color = Color(0xFF6366F1)) : CustomRadioButtonStyle
    data class Card(val selectedColor: Color = Color(0xFF6366F1)) : CustomRadioButtonStyle
    data class ToggleChip(val selectedColor: Color = Color(0xFF6366F1)) : CustomRadioButtonStyle
    data class Segmented(val position: SegmentPosition) : CustomRadioButtonStyle
    data class Glow(val glowColor: Color = Color(0xFF10B981)) : CustomRadioButtonStyle
}

enum class SegmentPosition {
    START, MIDDLE, END
}

@Composable
fun CustomRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    style: CustomRadioButtonStyle,
    modifier: Modifier = Modifier
) {
    when (style) {
        is CustomRadioButtonStyle.Standard -> {
            Row(
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onClick() }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StandardIndicator(selected = selected, color = style.color)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = label, style = MaterialTheme.typography.bodyLarge)
            }
        }
        is CustomRadioButtonStyle.Card -> {
            val borderColor by animateColorAsState(
                targetValue = if (selected) style.selectedColor else Color(0xFFE2E8F0)
            )
            val backgroundColor by animateColorAsState(
                targetValue = if (selected) style.selectedColor.copy(alpha = 0.08f) else Color.Transparent
            )
            val strokeWidth by animateDpAsState(
                targetValue = if (selected) 2.dp else 1.dp
            )

            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .background(backgroundColor, RoundedCornerShape(12.dp))
                    .border(strokeWidth, borderColor, RoundedCornerShape(12.dp))
                    .clickable { onClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StandardIndicator(selected = selected, color = style.selectedColor)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                    )
                )
            }
        }
        is CustomRadioButtonStyle.ToggleChip -> {
            val chipBg by animateColorAsState(
                targetValue = if (selected) style.selectedColor else Color(0xFFF1F5F9)
            )
            val chipContentColor by animateColorAsState(
                targetValue = if (selected) Color.White else Color(0xFF475569)
            )

            Box(
                modifier = modifier
                    .height(38.dp)
                    .clip(RoundedCornerShape(50))
                    .background(chipBg)
                    .clickable { onClick() }
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    color = chipContentColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        is CustomRadioButtonStyle.Segmented -> {
            val shape = when (style.position) {
                SegmentPosition.START -> RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp)
                SegmentPosition.MIDDLE -> RoundedCornerShape(0.dp)
                SegmentPosition.END -> RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp)
            }
            val bg by animateColorAsState(
                targetValue = if (selected) Color(0xFF6366F1) else Color.Transparent
            )
            val textColor by animateColorAsState(
                targetValue = if (selected) Color.White else Color(0xFF475569)
            )

            Box(
                modifier = modifier
                    .background(bg, shape)
                    .border(1.dp, Color(0xFFCBD5E1), shape)
                    .clickable { onClick() }
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    color = textColor,
                    fontSize = 14.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                )
            }
        }
        is CustomRadioButtonStyle.Glow -> {
            val animGlowAlpha by animateFloatAsState(targetValue = if (selected) 0.4f else 0f)
            val indicatorColor by animateColorAsState(targetValue = if (selected) style.glowColor else Color(0xFF94A3B8))

            Row(
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onClick() }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .drawBehind {
                            if (selected) {
                                drawCircle(
                                    color = style.glowColor.copy(alpha = animGlowAlpha),
                                    radius = size.minDimension / 1.5f
                                )
                            }
                            drawCircle(
                                color = indicatorColor,
                                radius = size.minDimension / 2f - 2.dp.toPx(),
                                style = Stroke(width = 2.dp.toPx())
                            )
                            if (selected) {
                                drawCircle(
                                    color = style.glowColor,
                                    radius = size.minDimension / 4f
                                )
                            }
                        }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        shadow = if (selected) androidx.compose.ui.graphics.Shadow(
                            color = style.glowColor.copy(alpha = 0.8f),
                            blurRadius = 12f
                        ) else null
                    )
                )
            }
        }
    }
}

@Composable
private fun StandardIndicator(selected: Boolean, color: Color) {
    Box(
        modifier = Modifier
            .size(20.dp)
            .border(2.dp, if (selected) color else Color(0xFF94A3B8), RoundedCornerShape(50)),
        contentAlignment = Alignment.Center
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(color, RoundedCornerShape(50))
            )
        }
    }
}
