package com.example.promotr.ui.crew.jobapplication

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobApplicationStep2Screen(
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var emailId by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    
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
                    text = "Application Details",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center)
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

                // Position & Event
                Column {
                    Text("POSITION", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
                    Text("Promoter", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                    Text("Event: Summer Music Festival 2024", fontSize = 14.sp, color = MediumGrey)
                }

                Spacer(modifier = Modifier.height(32.dp))
                HorizontalDivider(color = Color(0xFFF3F4F6))
                Spacer(modifier = Modifier.height(32.dp))

                // Form Headline
                Text("Apply for Job", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                Text("Please fill in your details below.", fontSize = 14.sp, color = MediumGrey)

                Spacer(modifier = Modifier.height(24.dp))

                // Form Fields
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    AppInputField(label = "Full Name", value = fullName, onValueChange = { fullName = it }, placeholder = "e.g. John Doe")
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Box(modifier = Modifier.weight(2f)) {
                            AppInputField(label = "Phone Number", value = phoneNumber, onValueChange = { phoneNumber = it }, placeholder = "+1 (555) 000-0000")
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            AppInputField(label = "Age", value = age, onValueChange = { age = it }, placeholder = "24")
                        }
                    }
                    
                    AppInputField(label = "Email ID", value = emailId, onValueChange = { emailId = it }, placeholder = "name@example.com")
                    
                    AppInputField(
                        label = "City", 
                        value = city, 
                        onValueChange = { city = it }, 
                        placeholder = "New York",
                        trailingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = LightGrey) }
                    )
                    
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Message to Organizer", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                            Text("OPTIONAL", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                        }
                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it },
                            modifier = Modifier.fillMaxWidth().height(120.dp),
                            placeholder = { Text("Briefly describe your relevant experience...", color = LightGrey) },
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = White,
                                unfocusedContainerColor = White,
                                unfocusedBorderColor = Color(0xFFF3F4F6),
                                focusedBorderColor = BrandOrange
                            )
                        )
                    }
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
                onClick = { isButtonPressed = true; onNext() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Submit Application", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = LightGrey) },
            trailingIcon = trailingIcon,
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
