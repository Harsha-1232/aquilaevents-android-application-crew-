package com.example.promotr.ui.crew.kyc

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Pin
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.components.ProgressBar
import com.example.promotr.ui.theme.*

@Composable
fun BankVerificationScreen(
    onBack: () -> Unit,
    onVerify: () -> Unit
) {
    var accountNumber by remember { mutableStateOf("") }
    var ifscCode by remember { mutableStateOf("") }
    var upiId by remember { mutableStateOf("") }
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
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ChevronLeft,
                    contentDescription = "Back",
                    tint = DarkGrey,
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

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Headline
                Text(
                    text = "KYC",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Text(
                    text = "Step 3 \u2013 Bank Verification",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MediumGrey
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Progress Bar
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProgressBar(progress = 0.75f, progressColor = BrandOrange, height = 8.dp)
                    Text("Almost done", fontSize = 14.sp, color = Color(0xFF9C7349), fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Form Fields
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    BankInputField(
                        label = "Account Number",
                        value = accountNumber,
                        onValueChange = { accountNumber = it },
                        placeholder = "Enter Account Number",
                        icon = Icons.Default.AccountBalance
                    )
                    
                    BankInputField(
                        label = "IFSC Code",
                        value = ifscCode,
                        onValueChange = { ifscCode = it },
                        placeholder = "ABCD0123456",
                        icon = Icons.Default.Pin // Representing digits/code
                    )
                    
                    BankInputField(
                        label = "UPI ID",
                        value = upiId,
                        onValueChange = { upiId = it },
                        placeholder = "user@bank",
                        icon = Icons.Default.QrCodeScanner
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Security Message
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = LightGrey, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Your bank details are encrypted and secure", fontSize = 12.sp, color = LightGrey)
                }

                Spacer(modifier = Modifier.height(140.dp))
            }
        }

        // Bottom Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Button(
                onClick = { isButtonPressed = true; onVerify() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Text("Verification", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun BankInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = LightGrey) },
            trailingIcon = { Icon(icon, contentDescription = null, tint = LightGrey) },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = White,
                unfocusedContainerColor = White,
                unfocusedBorderColor = Color(0xFFF3F4F6),
                focusedBorderColor = BrandOrange
            ),
            singleLine = true
        )
    }
}
