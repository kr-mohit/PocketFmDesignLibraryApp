package com.example.designlibraryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.customdesign.components.*
import com.example.customdesign.theme.CustomDesignTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkTheme by remember { mutableStateOf(false) }

            CustomDesignTheme(darkTheme = darkTheme) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        Column {
                            Spacer(modifier = Modifier.height(30.dp))
                            HeaderSection(
                                darkTheme = darkTheme,
                                onThemeToggle = { darkTheme = !darkTheme }
                            )
                        }
                    }
                ) { innerPadding ->
                    ShowcaseCatalog(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderSection(
    darkTheme: Boolean,
    onThemeToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            CustomText(
                text = "CustomDesign Library",
                style = CustomTextStyle.Gradient()
            )
            Text(
                text = "Interactive Component Catalog",
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                fontSize = 14.sp
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = if (darkTheme) "Dark Mode" else "Light Mode",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(8.dp))
            CustomSwitch(
                checked = darkTheme,
                onCheckedChange = { onThemeToggle() },
                style = CustomSwitchStyle.iOS()
            )
        }
    }
}

@Composable
fun ShowcaseCatalog(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .verticalScroll(scrollState)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // 1. TEXTS SECTION
        CatalogSection(title = "1. Texts (5 Body Sizes & Custom Styles)") {
            CustomText(text = "Food Name: Butter Chicken Extraordinaire (18sp)", style = CustomTextStyle.Body(BodyTextSize.FOOD_NAME))
            CustomText(text = "Category: Indian / Mughlai (16sp)", style = CustomTextStyle.Body(BodyTextSize.FOOD_CATEGORY))
            CustomText(text = "Price: $14.50 (15sp)", style = CustomTextStyle.Body(BodyTextSize.FOOD_PRICE))
            CustomText(text = "Offer: Save 20% with code FEAST20 (14sp)", style = CustomTextStyle.Body(BodyTextSize.FOOD_OFFER, Color(0xFFEF4444)))
            CustomText(text = "Description: Rich, creamy chicken curry simmered in a spiced tomato, butter, and cream sauce. (12sp)", style = CustomTextStyle.Body(BodyTextSize.FOOD_DESCRIPTION))
            Divider()
            CustomText(text = "Beautiful dynamic gradient text.", style = CustomTextStyle.Gradient())
            Divider()
            CustomText(text = "Neon glowing style", style = CustomTextStyle.Glow())
            Divider()
            CustomText(text = "Highlighted text overlay style.", style = CustomTextStyle.Highlighted())
            Divider()
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CustomText(text = "Premium", style = CustomTextStyle.Badge(backgroundColor = Color(0xFFEEF2F6), textColor = Color(0xFF4F46E5)))
                CustomText(text = "New Release", style = CustomTextStyle.Badge(backgroundColor = Color(0xFFECFDF5), textColor = Color(0xFF059669)))
                CustomText(text = "Deprecated", style = CustomTextStyle.Badge(backgroundColor = Color(0xFFFEF2F2), textColor = Color(0xFFDC2626)))
            }
        }

        // 2. BUTTONS SECTION
        var buttonClicks by remember { mutableStateOf(0) }
        CatalogSection(title = "2. Buttons (5 Styles - Clicks: $buttonClicks)") {
            CustomButton(text = "Filled Button", onClick = { buttonClicks++ }, style = CustomButtonStyle.Filled())
            CustomButton(text = "Outlined Button", onClick = { buttonClicks++ }, style = CustomButtonStyle.Outlined())
            CustomButton(text = "Gradient Accent Button", onClick = { buttonClicks++ }, style = CustomButtonStyle.Gradient())
            CustomButton(text = "Neon Glowing Button", onClick = { buttonClicks++ }, style = CustomButtonStyle.Glow())
            CustomButton(text = "Glassmorphic Button", onClick = { buttonClicks++ }, style = CustomButtonStyle.Glassmorphic())
        }

        // 3. SWITCHES SECTION
        var switchState1 by remember { mutableStateOf(false) }
        var switchState2 by remember { mutableStateOf(true) }
        var switchState3 by remember { mutableStateOf(false) }
        var switchState4 by remember { mutableStateOf(true) }
        var switchState5 by remember { mutableStateOf(false) }

        CatalogSection(title = "3. Switches (5 Styles)") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CustomSwitch(checked = switchState1, onCheckedChange = { switchState1 = it }, style = CustomSwitchStyle.Standard())
                Spacer(modifier = Modifier.width(16.dp))
                Text("Standard Style")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                CustomSwitch(checked = switchState2, onCheckedChange = { switchState2 = it }, style = CustomSwitchStyle.iOS())
                Spacer(modifier = Modifier.width(16.dp))
                Text("iOS Toggle Style")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                CustomSwitch(checked = switchState3, onCheckedChange = { switchState3 = it }, style = CustomSwitchStyle.Iconic())
                Spacer(modifier = Modifier.width(16.dp))
                Text("Iconic Style (Check / Close)")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                CustomSwitch(checked = switchState4, onCheckedChange = { switchState4 = it }, style = CustomSwitchStyle.Fluid())
                Spacer(modifier = Modifier.width(16.dp))
                Text("Fluid Elastic Style")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                CustomSwitch(checked = switchState5, onCheckedChange = { switchState5 = it }, style = CustomSwitchStyle.Neon())
                Spacer(modifier = Modifier.width(16.dp))
                Text("Neon Outline Glow Style")
            }
        }

        // 4. CHECKBOXES SECTION
        var checkState1 by remember { mutableStateOf(false) }
        var checkState2 by remember { mutableStateOf(true) }
        var checkState3 by remember { mutableStateOf(false) }
        var checkState4 by remember { mutableStateOf(true) }
        var checkState5 by remember { mutableStateOf(false) }

        CatalogSection(title = "4. CheckBoxes (5 Styles)") {
            CustomCheckBox(checked = checkState1, onCheckedChange = { checkState1 = it }, label = "Standard CheckBox", style = CustomCheckBoxStyle.Standard())
            CustomCheckBox(checked = checkState2, onCheckedChange = { checkState2 = it }, label = "Circular CheckBox", style = CustomCheckBoxStyle.Circular())
            CustomCheckBox(checked = checkState3, onCheckedChange = { checkState3 = it }, label = "Interactive Card Option", style = CustomCheckBoxStyle.Card())
            CustomCheckBox(checked = checkState4, onCheckedChange = { checkState4 = it }, label = "Switch Toggle CheckBox", style = CustomCheckBoxStyle.SwitchStyle())
            CustomCheckBox(checked = checkState5, onCheckedChange = { checkState5 = it }, label = "Favorite Iconic CheckBox", style = CustomCheckBoxStyle.Iconic(
                checkedIcon = Icons.Default.Favorite,
                uncheckedIcon = Icons.Default.FavoriteBorder,
                color = Color(0xFFEF4444)
            ))
        }

        // 5. RADIOBUTTONS SECTION
        var selectedRadioOption by remember { mutableStateOf("Option 1") }
        CatalogSection(title = "5. RadioButtons (5 Styles - Selected: $selectedRadioOption)") {
            CustomRadioButton(
                selected = selectedRadioOption == "Option 1",
                onClick = { selectedRadioOption = "Option 1" },
                label = "Standard Radio Option",
                style = CustomRadioButtonStyle.Standard()
            )
            CustomRadioButton(
                selected = selectedRadioOption == "Option 2",
                onClick = { selectedRadioOption = "Option 2" },
                label = "Vibrant Card Option",
                style = CustomRadioButtonStyle.Card()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CustomRadioButton(
                    selected = selectedRadioOption == "Chip A",
                    onClick = { selectedRadioOption = "Chip A" },
                    label = "Option A",
                    style = CustomRadioButtonStyle.ToggleChip()
                )
                CustomRadioButton(
                    selected = selectedRadioOption == "Chip B",
                    onClick = { selectedRadioOption = "Chip B" },
                    label = "Option B",
                    style = CustomRadioButtonStyle.ToggleChip()
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF1F5F9))
            ) {
                listOf("Tab 1", "Tab 2", "Tab 3").forEachIndexed { index, title ->
                    val pos = when (index) {
                        0 -> SegmentPosition.START
                        1 -> SegmentPosition.MIDDLE
                        else -> SegmentPosition.END
                    }
                    CustomRadioButton(
                        selected = selectedRadioOption == title,
                        onClick = { selectedRadioOption = title },
                        label = title,
                        style = CustomRadioButtonStyle.Segmented(pos),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            CustomRadioButton(
                selected = selectedRadioOption == "Glow Option",
                onClick = { selectedRadioOption = "Glow Option" },
                label = "Neon Glowing Option",
                style = CustomRadioButtonStyle.Glow()
            )
        }

        // 6. ICONBUTTONS SECTION
        var statefulIconChecked by remember { mutableStateOf(false) }
        CatalogSection(title = "6. IconButtons (5 Styles)") {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomIconButton(icon = Icons.Default.Settings, onClick = {}, style = CustomIconButtonStyle.Standard())
                CustomIconButton(icon = Icons.Default.Share, onClick = {}, style = CustomIconButtonStyle.Outlined())
                CustomIconButton(icon = Icons.Default.Add, onClick = {}, style = CustomIconButtonStyle.Glow())
                CustomIconButton(icon = Icons.Default.Info, onClick = {}, style = CustomIconButtonStyle.Glassmorphic())
                CustomIconButton(
                    icon = Icons.Default.Star,
                    onClick = { statefulIconChecked = !statefulIconChecked },
                    style = CustomIconButtonStyle.Stateful(
                        checked = statefulIconChecked,
                        checkedIcon = Icons.Default.Star,
                        activeColor = Color(0xFFF59E0B)
                    )
                )
            }
        }
    }
}

@Composable
fun CatalogSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            content()
        }
    }
}

@Composable
fun Divider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))
    )
}