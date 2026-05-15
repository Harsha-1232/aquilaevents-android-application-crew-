package com.example.promotr.ui.organizer.payment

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

enum class PaymentType {
    PER_DAY,
    PER_HOUR
}

@Composable
fun SetPaymentScreen(
    onBack: () -> Unit = {},
    onNext: () -> Unit = {}
) {
    var pricePerCrew by remember { mutableStateOf("") }
    var paymentType by remember { mutableStateOf(PaymentType.PER_DAY) }
    var bonusAmount by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(HomeBackgroundLight)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = HomeBackgroundLight.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = Color(0xFFE5E7EB).copy(alpha = 0.5f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable(onClick = onBack)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronLeft,
                            contentDescription = "Back",
                            tint = HomePrimary,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Text(
                        text = "Organizer",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1C140D),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                    Spacer(modifier = Modifier.size(36.dp)) // Spacer for centering
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Title
                Text(
                    text = "Set Payment",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C140D)
                )

                // Price Input Card
                PaymentInputCard(
                    title = "Price per crew member",
                    value = pricePerCrew,
                    onValueChange = { pricePerCrew = it },
                    placeholder = "0",
                    currencySymbol = "₹",
                    isLarge = true,
                    paymentTypeSection = {
                        PaymentTypeSelector(
                            selectedType = paymentType,
                            onTypeSelected = { paymentType = it }
                        )
                    }
                )

                // Bonus Input Card
                PaymentInputCard(
                    title = "Bonus / Incentive (Optional)",
                    value = bonusAmount,
                    onValueChange = { bonusAmount = it },
                    placeholder = "0",
                    currencySymbol = "₹",
                    isLarge = false
                )

                // Info Card
                InfoCard(
                    message = "This amount will be shown to crew members while applying. Make sure it's accurate to attract the right talent."
                )

                // Bottom spacing
                Spacer(modifier = Modifier.height(100.dp))
            }
        }

        // Fixed Bottom Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    color = HomeBackgroundLight.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(0.dp)
                )
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Button(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HomePrimary,
                    contentColor = White
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 4.dp
                )
            ) {
                Text(
                    text = "Next",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun PaymentInputCard(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    currencySymbol: String,
    isLarge: Boolean,
    paymentTypeSection: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 1.dp,
                shape = RoundedCornerShape(12.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = White,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFF3F4F6).copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Column {
            // Price Input Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .then(
                        if (paymentTypeSection != null) {
                            Modifier.border(
                                width = 1.dp,
                                color = Color(0xFFF3F4F6).copy(alpha = 0.5f),
                                shape = RoundedCornerShape(0.dp)
                            )
                        } else {
                            Modifier
                        }
                    )
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF6B7280)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = currencySymbol,
                            fontSize = if (isLarge) 24.sp else 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1C140D)
                        )
                        TextField(
                            value = value,
                            onValueChange = onValueChange,
                            placeholder = {
                                Text(
                                    text = placeholder,
                                    fontSize = if (isLarge) 24.sp else 18.sp,
                                    color = Color(0xFFD1D5DB)
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent
                            ),
                            textStyle = androidx.compose.ui.text.TextStyle(
                                fontSize = if (isLarge) 24.sp else 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF1C140D)
                            ),
                            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                                keyboardType = KeyboardType.Decimal
                            ),
                            singleLine = true
                        )
                    }
                }
            }

            // Payment Type Section
            paymentTypeSection?.invoke()
        }
    }
}

@Composable
private fun PaymentTypeSelector(
    selectedType: PaymentType,
    onTypeSelected: (PaymentType) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Payment type",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF6B7280)
            )
            // Segmented Control
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = HomeBackgroundLight,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    PaymentTypeButton(
                        text = "Per day",
                        isSelected = selectedType == PaymentType.PER_DAY,
                        onClick = { onTypeSelected(PaymentType.PER_DAY) },
                        modifier = Modifier.weight(1f)
                    )
                    PaymentTypeButton(
                        text = "Per hour",
                        isSelected = selectedType == PaymentType.PER_HOUR,
                        onClick = { onTypeSelected(PaymentType.PER_HOUR) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun PaymentTypeButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(36.dp)
            .background(
                color = if (isSelected) White else Color.Transparent,
                shape = RoundedCornerShape(7.dp)
            )
            .then(
                if (isSelected) {
                    Modifier.shadow(
                        elevation = 1.dp,
                        shape = RoundedCornerShape(7.dp),
                        spotColor = Color.Black.copy(alpha = 0.05f)
                    )
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) Color(0xFF1C140D) else Color(0xFF6B7280)
        )
    }
}

@Composable
private fun InfoCard(
    message: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = "Info",
            tint = Color(0xFF9CA3AF),
            modifier = Modifier
                .size(20.dp)
                .padding(top = 2.dp)
        )
        Text(
            text = message,
            fontSize = 14.sp,
            color = Color(0xFF6B7280),
            lineHeight = 20.sp
        )
    }
}
