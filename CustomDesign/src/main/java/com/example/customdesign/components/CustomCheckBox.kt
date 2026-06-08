package com.example.customdesign.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

sealed interface CustomCheckBoxStyle {
    data class Standard(val color: Color = Color(0xFF6366F1)) : CustomCheckBoxStyle
    data class Circular(val color: Color = Color(0xFFEC4899)) : CustomCheckBoxStyle
    data class Card(val checkedColor: Color = Color(0xFF6366F1)) : CustomCheckBoxStyle
    data class SwitchStyle(val checkedColor: Color = Color(0xFF10B981)) : CustomCheckBoxStyle
    data class Iconic(
        val checkedIcon: ImageVector = Icons.Default.Favorite,
        val uncheckedIcon: ImageVector = Icons.Default.FavoriteBorder,
        val color: Color = Color(0xFFEF4444)
    ) : CustomCheckBoxStyle
}

@Composable
fun CustomCheckBox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    style: CustomCheckBoxStyle,
    modifier: Modifier = Modifier
) {
    when (style) {
        is CustomCheckBoxStyle.Standard -> {
            Row(
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onCheckedChange(!checked) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StandardBox(checked = checked, color = style.color, circle = false)
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = label, style = MaterialTheme.typography.bodyLarge)
            }
        }
        is CustomCheckBoxStyle.Circular -> {
            Row(
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onCheckedChange(!checked) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StandardBox(checked = checked, color = style.color, circle = true)
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = label, style = MaterialTheme.typography.bodyLarge)
            }
        }
        is CustomCheckBoxStyle.Card -> {
            val borderColor by animateColorAsState(
                targetValue = if (checked) style.checkedColor else Color(0xFFE2E8F0)
            )
            val bg by animateColorAsState(
                targetValue = if (checked) style.checkedColor.copy(alpha = 0.05f) else Color.Transparent
            )
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .background(bg, RoundedCornerShape(12.dp))
                    .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                    .clickable { onCheckedChange(!checked) }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StandardBox(checked = checked, color = style.checkedColor, circle = false)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = if (checked) FontWeight.SemiBold else FontWeight.Normal
                    )
                )
            }
        }
        is CustomCheckBoxStyle.SwitchStyle -> {
            Row(
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onCheckedChange(!checked) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val thumbOffset by animateDpAsState(targetValue = if (checked) 16.dp else 0.dp)
                val trackBg by animateColorAsState(targetValue = if (checked) style.checkedColor else Color(0xFFCBD5E1))

                Box(
                    modifier = Modifier
                        .size(width = 36.dp, height = 20.dp)
                        .background(trackBg, RoundedCornerShape(50))
                        .padding(2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .offset(x = thumbOffset)
                            .size(16.dp)
                            .background(Color.White, RoundedCornerShape(50))
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = label, style = MaterialTheme.typography.bodyLarge)
            }
        }
        is CustomCheckBoxStyle.Iconic -> {
            Row(
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onCheckedChange(!checked) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val scale by animateFloatAsState(targetValue = if (checked) 1.2f else 1.0f)
                val iconColor by animateColorAsState(targetValue = if (checked) style.color else Color(0xFF94A3B8))

                Icon(
                    imageVector = if (checked) style.checkedIcon else style.uncheckedIcon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier
                        .size(24.dp)
                        .scale(scale)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = if (checked) FontWeight.Bold else FontWeight.Normal
                    )
                )
            }
        }
    }
}

@Composable
private fun StandardBox(checked: Boolean, color: Color, circle: Boolean) {
    val scale by animateFloatAsState(targetValue = if (checked) 1f else 0f)
    val bg by animateColorAsState(targetValue = if (checked) color else Color.Transparent)
    val shape = if (circle) CircleShape else RoundedCornerShape(4.dp)

    Box(
        modifier = Modifier
            .size(20.dp)
            .border(2.dp, if (checked) color else Color(0xFF94A3B8), shape)
            .background(bg, shape),
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Text(
                text = "✓",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.scale(scale)
            )
        }
    }
}
