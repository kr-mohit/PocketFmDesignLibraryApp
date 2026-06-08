package com.example.customdesign.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

sealed interface CustomSwitchStyle {
    data class Standard(val checkedColor: Color = Color(0xFF6366F1)) : CustomSwitchStyle
    data class iOS(val checkedColor: Color = Color(0xFF34C759)) : CustomSwitchStyle
    data class Iconic(val checkedColor: Color = Color(0xFFF59E0B)) : CustomSwitchStyle
    data class Fluid(val checkedColor: Color = Color(0xFFEC4899)) : CustomSwitchStyle
    data class Neon(val glowColor: Color = Color(0xFF06B6D4)) : CustomSwitchStyle
}

@Composable
fun CustomSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    style: CustomSwitchStyle,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }

    when (style) {
        is CustomSwitchStyle.Standard -> {
            val trackColor by animateColorAsState(
                targetValue = if (checked) style.checkedColor else Color(0xFFE2E8F0)
            )
            val thumbColor by animateColorAsState(
                targetValue = if (checked) Color.White else Color(0xFF94A3B8)
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 20.dp else 0.dp
            )

            Box(
                modifier = modifier
                    .size(width = 48.dp, height = 28.dp)
                    .clip(RoundedCornerShape(50))
                    .background(trackColor)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        enabled = enabled,
                        onClick = { onCheckedChange(!checked) }
                    )
                    .padding(4.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(20.dp)
                        .background(thumbColor, CircleShape)
                )
            }
        }
        is CustomSwitchStyle.iOS -> {
            val trackColor by animateColorAsState(
                targetValue = if (checked) style.checkedColor else Color(0xFFE2E8F0)
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 22.dp else 0.dp,
                animationSpec = spring(stiffness = 300f, dampingRatio = 0.8f)
            )

            Box(
                modifier = modifier
                    .size(width = 52.dp, height = 30.dp)
                    .clip(RoundedCornerShape(50))
                    .background(trackColor)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        enabled = enabled,
                        onClick = { onCheckedChange(!checked) }
                    )
                    .padding(2.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(26.dp)
                        .shadow(2.dp, CircleShape)
                        .background(Color.White, CircleShape)
                )
            }
        }
        is CustomSwitchStyle.Iconic -> {
            val trackColor by animateColorAsState(
                targetValue = if (checked) style.checkedColor else Color(0xFF64748B)
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 24.dp else 0.dp
            )

            Box(
                modifier = modifier
                    .size(width = 56.dp, height = 32.dp)
                    .clip(RoundedCornerShape(50))
                    .background(trackColor)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        enabled = enabled,
                        onClick = { onCheckedChange(!checked) }
                    )
                    .padding(4.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(24.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (checked) Icons.Default.Check else Icons.Default.Close,
                        contentDescription = null,
                        tint = trackColor,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
        is CustomSwitchStyle.Fluid -> {
            val trackColor by animateColorAsState(
                targetValue = if (checked) style.checkedColor else Color(0xFFE2E8F0)
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 24.dp else 0.dp,
                animationSpec = spring(stiffness = 200f, dampingRatio = 0.6f)
            )
            // Stretches thumb size depending on movement state
            // For simple implementation, we can make the thumb slightly wider
            val thumbWidth by animateDpAsState(
                targetValue = 24.dp,
                animationSpec = spring(stiffness = 200f, dampingRatio = 0.6f)
            )

            Box(
                modifier = modifier
                    .size(width = 56.dp, height = 32.dp)
                    .clip(RoundedCornerShape(50))
                    .background(trackColor)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        enabled = enabled,
                        onClick = { onCheckedChange(!checked) }
                    )
                    .padding(4.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(width = thumbWidth, height = 24.dp)
                        .background(Color.White, RoundedCornerShape(50))
                )
            }
        }
        is CustomSwitchStyle.Neon -> {
            val trackBorderColor by animateColorAsState(
                targetValue = if (checked) style.glowColor else Color(0xFF475569)
            )
            val thumbColor by animateColorAsState(
                targetValue = if (checked) style.glowColor else Color(0xFF475569)
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 20.dp else 0.dp
            )
            val glowAlpha by animateFloatAsState(
                targetValue = if (checked) 0.3f else 0f
            )

            Box(
                modifier = modifier
                    .size(width = 48.dp, height = 28.dp)
                    .drawBehind {
                        if (checked) {
                            drawCircle(
                                color = style.glowColor.copy(alpha = glowAlpha),
                                radius = size.minDimension * 0.9f
                            )
                        }
                    }
                    .border(2.dp, trackBorderColor, RoundedCornerShape(50))
                    .background(Color.Transparent, RoundedCornerShape(50))
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        enabled = enabled,
                        onClick = { onCheckedChange(!checked) }
                    )
                    .padding(4.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(16.dp)
                        .background(thumbColor, CircleShape)
                )
            }
        }
    }
}
