package com.example.promotr.ui.auth

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.components.LoginTextField
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.DarkGrey
import com.example.promotr.ui.theme.InputBackground
import com.example.promotr.ui.theme.LightGrey
import com.example.promotr.ui.theme.LoginBackgroundLight
import com.example.promotr.ui.theme.MediumGrey
import com.example.promotr.ui.theme.White

@Composable
fun LoginScreen(
    onNavigateToMain: () -> Unit,
    defaultToPhone: Boolean = false
) {
    var isLoginSelected by remember { mutableStateOf(true) }
    var phoneOrEmail by remember { mutableStateOf("") }
    var isButtonPressed by remember { mutableStateOf(false) }

    val buttonScale by animateFloatAsState(
        targetValue = if (isButtonPressed) 0.98f else 1f,
        animationSpec = tween(durationMillis = 100),
        label = "auth_button_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LoginBackgroundLight)
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(72.dp))

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFFFFF3E4), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.EventAvailable,
                    contentDescription = null,
                    tint = BrandOrange,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = if (isLoginSelected) "Log In" else "Sign In",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkGrey,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Let's get started by setting up your profile and exploring your dashboard.",
                fontSize = 14.sp,
                color = MediumGrey,
                lineHeight = 20.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
                    .background(InputBackground, RoundedCornerShape(10.dp))
                    .padding(3.dp)
            ) {
                AuthModeTab(
                    label = "Login",
                    selected = isLoginSelected,
                    modifier = Modifier.weight(1f),
                    onClick = { isLoginSelected = true }
                )
                AuthModeTab(
                    label = "Sign In",
                    selected = !isLoginSelected,
                    modifier = Modifier.weight(1f),
                    onClick = { isLoginSelected = false }
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Phone Number / Email",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGrey
                )
                LoginTextField(
                    value = phoneOrEmail,
                    onValueChange = { phoneOrEmail = it },
                    label = "",
                    placeholder = "Enter your phone or email",
                    leadingIcon = Icons.Default.PersonOutline,
                    keyboardType = if (defaultToPhone) KeyboardType.Phone else KeyboardType.Email,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    isButtonPressed = true
                    onNavigateToMain()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrandOrange,
                    contentColor = White
                )
            ) {
                Text(
                    text = if (isLoginSelected) "Login" else "Sign In",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun AuthModeTab(
    label: String,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(if (selected) White else Color.Transparent, RoundedCornerShape(8.dp))
            .border(
                width = if (selected) 1.dp else 0.dp,
                color = if (selected) Color(0xFFECEFF3) else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) BrandOrange else LightGrey
        )
    }
}
