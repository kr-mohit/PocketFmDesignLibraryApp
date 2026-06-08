package com.example.customdesign.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.customdesign.theme.CustomDesignTheme

enum class BodyTextSize(val sp: Int) {
    FOOD_NAME(18),
    FOOD_CATEGORY(16),
    FOOD_PRICE(15),
    FOOD_OFFER(14),
    FOOD_DESCRIPTION(12)
}

sealed interface CustomTextStyle {
    data class Body(val size: BodyTextSize, val color: Color = Color.Unspecified) : CustomTextStyle
    data class Gradient(val gradient: Brush? = null) : CustomTextStyle
    data class Glow(val glowColor: Color = Color(0xFF818CF8)) : CustomTextStyle
    data class Highlighted(val highlightColor: Color = Color(0x66F59E0B)) : CustomTextStyle
    data class Badge(val backgroundColor: Color = Color(0xFFE2E8F0), val textColor: Color = Color(0xFF475569)) : CustomTextStyle
}

@Composable
fun CustomText(
    text: String,
    style: CustomTextStyle,
    modifier: Modifier = Modifier,
    textAlign: TextAlign? = null,
    fontWeight: FontWeight? = null
) {
    when (style) {
        is CustomTextStyle.Body -> {
            Text(
                text = text,
                modifier = modifier,
                color = style.color,
                textAlign = textAlign,
                fontWeight = fontWeight,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = style.size.sp.sp
                )
            )
        }
        is CustomTextStyle.Gradient -> {
            val brush = style.gradient ?: CustomDesignTheme.gradients.primary
            Text(
                text = text,
                modifier = modifier,
                textAlign = textAlign,
                fontWeight = fontWeight ?: FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge.copy(
                    brush = brush
                )
            )
        }
        is CustomTextStyle.Glow -> {
            Text(
                text = text,
                modifier = modifier,
                textAlign = textAlign,
                fontWeight = fontWeight ?: FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyLarge.copy(
                    shadow = Shadow(
                        color = style.glowColor,
                        offset = Offset(0f, 0f),
                        blurRadius = 16f
                    )
                )
            )
        }
        is CustomTextStyle.Highlighted -> {
            Text(
                text = text,
                modifier = modifier.drawBehind {
                    val height = size.height
                    drawRect(
                        color = style.highlightColor,
                        topLeft = Offset(0f, height * 0.5f),
                        size = size.copy(height = height * 0.45f)
                    )
                },
                textAlign = textAlign,
                fontWeight = fontWeight ?: FontWeight.Medium,
                style = MaterialTheme.typography.bodyLarge
            )
        }
        is CustomTextStyle.Badge -> {
            Box(
                modifier = modifier
                    .background(style.backgroundColor, RoundedCornerShape(50))
                    .border(1.dp, style.textColor.copy(alpha = 0.2f), RoundedCornerShape(50))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = text,
                    color = style.textColor,
                    textAlign = textAlign ?: TextAlign.Center,
                    fontWeight = fontWeight ?: FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            }
        }
    }
}
