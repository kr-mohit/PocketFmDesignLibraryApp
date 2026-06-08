package com.example.customdesign.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class CustomComponentsTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun buttonClickTest() {
        var clicked = false
        composeTestRule.setContent {
            CustomButton(
                text = "Test Button",
                onClick = { clicked = true },
                style = CustomButtonStyle.Filled()
            )
        }

        composeTestRule.onNodeWithText("Test Button").performClick()
        assert(clicked)
    }

    @Test
    fun checkBoxToggleTest() {
        var checkedState = false
        composeTestRule.setContent {
            var checked by remember { mutableStateOf(false) }
            CustomCheckBox(
                checked = checked,
                onCheckedChange = { 
                    checked = it
                    checkedState = it
                },
                label = "Test CheckBox",
                style = CustomCheckBoxStyle.Standard()
            )
        }

        composeTestRule.onNodeWithText("Test CheckBox").performClick()
        assert(checkedState)
    }
}
