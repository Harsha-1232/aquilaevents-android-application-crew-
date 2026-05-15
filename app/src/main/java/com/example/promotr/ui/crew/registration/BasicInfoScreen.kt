package com.example.promotr.ui.crew.registration

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.imePadding

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.components.LoginTextField
import com.example.promotr.ui.components.ProgressBar
import com.example.promotr.ui.theme.BackgroundLight
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.DarkGrey
import com.example.promotr.ui.theme.MediumGrey
import com.example.promotr.ui.theme.White
import com.example.promotr.ui.theme.BorderColor
import com.example.promotr.ui.theme.InputBackground

enum class Gender {
    MALE, FEMALE, OTHER
}

@Composable
fun BasicInfoScreen(
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf<Gender?>(null) }
    var termsAccepted by remember { mutableStateOf(false) }
    var isButtonPressed by remember { mutableStateOf(false) }

    val buttonScale by animateFloatAsState(
        targetValue = if (isButtonPressed) 0.98f else 1f,
        animationSpec = tween(100),
        label = "button_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {

        // 1. Scrollable Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(72.dp)) // Space for fixed header

            // Step Title & Progress
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Step 1 \u2013 Basic Info",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DarkGrey
                    )

                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Text(
                                text = "Profile setup is 50% complete",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = MediumGrey
                            )
                            Text(
                                text = "50%",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandOrange
                            )
                        }
                        ProgressBar(
                            progress = 0.5f,
                            progressColor = BrandOrange,
                            height = 8.dp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Form Fields
                Column(
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // Name
                    FormField(label = "Name") {
                        CustomTextField(
                            value = name,
                            onValueChange = { name = it },
                            placeholder = "Enter your full name",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Email
                    FormField(label = "Email ID") {
                        CustomTextField(
                            value = email,
                            onValueChange = { email = it },
                            placeholder = "example@mail.com",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Date of Birth
                    FormField(label = "Date of Birth") {
                        CustomTextField(
                            value = dob,
                            onValueChange = { dob = it },
                            placeholder = "DD/MM/YYYY",
                            modifier = Modifier.fillMaxWidth(),
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.CalendarMonth,
                                    contentDescription = "Calendar",
                                    tint = BrandOrange,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )
                    }

                    // Address
                    FormField(label = "Address & City") {
                        CustomTextField(
                            value = address,
                            onValueChange = { address = it },
                            placeholder = "Street, City",
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            singleLine = false
                        )
                    }

                    // Gender
                    FormField(label = "Gender") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            GenderButton("Male", selectedGender == Gender.MALE, { selectedGender = Gender.MALE }, Modifier.weight(1f))
                            GenderButton("Female", selectedGender == Gender.FEMALE, { selectedGender = Gender.FEMALE }, Modifier.weight(1f))
                            GenderButton("Other", selectedGender == Gender.OTHER, { selectedGender = Gender.OTHER }, Modifier.weight(1f))
                        }
                    }

                    // Terms
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = termsAccepted,
                            onCheckedChange = { termsAccepted = it },
                            colors = CheckboxDefaults.colors(checkedColor = BrandOrange)
                        )
                        Text(
                            text = androidx.compose.ui.text.buildAnnotatedString {
                                append("I agree to the ")
                                withStyle(style = androidx.compose.ui.text.SpanStyle(color = BrandOrange)) {
                                    append("Terms of Service")
                                }
                                append(" & ")
                                withStyle(style = androidx.compose.ui.text.SpanStyle(color = BrandOrange)) {
                                    append("Privacy Policy.")
                                }
                            },
                            fontSize = 14.sp,
                            color = MediumGrey,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(100.dp)) // Space for floating button
                }
        }

        // 2. Fixed Header (Top)
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .background(BackgroundLight)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ChevronLeft,
                contentDescription = "Back",
                tint = BrandOrange,
                modifier = Modifier
                    .size(32.dp)
                    .align(Alignment.CenterStart)
                    .clickable(onClick = onBack)
            )
            Text(
                text = "Promoter",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGrey,
                modifier = Modifier.align(Alignment.Center),
                textAlign = TextAlign.Center
            )
        }

        // 3. Floating Bottom Button (Bottom)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            BackgroundLight.copy(alpha = 0.8f),
                            BackgroundLight,
                            BackgroundLight
                        )
                    )
                )
                .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 24.dp)
        ) {
            Button(
                onClick = {
                    isButtonPressed = true
                    onNext()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text("Next", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun FormField(label: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        content()
    }
}

@Composable
private fun GenderButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val bgColor = White
    val borderCol = if (isSelected) BrandOrange else BorderColor
    val textCol = if (isSelected) DarkGrey else DarkGrey

    Box(
        modifier = modifier
            .background(bgColor, RoundedCornerShape(12.dp))
            .border(1.dp, borderCol, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textCol,
            fontSize = 15.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            modifier = Modifier.padding(vertical = 14.dp)
        )
    }
}

@Composable
private fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true
) {
    androidx.compose.foundation.layout.Row(
        modifier = modifier
            .background(White, RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = if (singleLine) Alignment.CenterVertically else Alignment.Top
    ) {
        Box(modifier = Modifier.weight(1f)) {
            if (value.isEmpty()) {
                Text(placeholder, color = Color(0xFF9CA3AF), fontSize = 15.sp)
            }
            androidx.compose.foundation.text.BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 15.sp, color = DarkGrey),
                singleLine = singleLine
            )
        }
        if (trailingIcon != null) {
            Spacer(modifier = Modifier.width(8.dp))
            trailingIcon()
        }
    }
}
