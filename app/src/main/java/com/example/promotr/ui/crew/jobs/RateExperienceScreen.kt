package com.example.promotr.ui.crew.jobs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RateExperienceScreen(
    onBack: () -> Unit,
    onSubmit: () -> Unit,
    onSkip: () -> Unit
) {
    var rating by remember { mutableStateOf(4) }
    var additionalFeedback by remember { mutableStateOf("") }
    val selectedChips = remember { mutableStateListOf("On time", "Professional") }
    
    val chips = listOf("On time", "Professional", "Good communication", "Helpful", "Needs improvement")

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
                IconButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart)) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = DarkGrey)
                }
                Text(
                    text = "Rate Experience",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // User Profile Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White, RoundedCornerShape(24.dp))
                        .shadow(4.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                        .padding(24.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("TECH SUMMIT 2024", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Amit Kumar", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                            Text("Senior Promoter", fontSize = 16.sp, color = MediumGrey)
                        }
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE5E7EB))
                        )
                    }
                }

                Spacer(modifier = Modifier.height(48.dp))

                Text("How was your experience with Amit?", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkGrey, textAlign = TextAlign.Center)
                
                Spacer(modifier = Modifier.height(32.dp))

                // Star Rating
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    repeat(5) { index ->
                        val isSelected = index < rating
                        Icon(
                            imageVector = if (isSelected) Icons.Default.Star else Icons.Outlined.StarOutline,
                            contentDescription = null,
                            tint = if (isSelected) BrandOrange else Color(0xFFE5E7EB),
                            modifier = Modifier
                                .size(48.dp)
                                .clickable { rating = index + 1 }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(48.dp))

                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("WHAT WENT WELL?", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = LightGrey, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Chips Flow (Simplified as rows)
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ChipItem(text = "On time", isSelected = selectedChips.contains("On time")) { if (selectedChips.contains("On time")) selectedChips.remove("On time") else selectedChips.add("On time") }
                        ChipItem(text = "Professional", isSelected = selectedChips.contains("Professional")) { if (selectedChips.contains("Professional")) selectedChips.remove("Professional") else selectedChips.add("Professional") }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ChipItem(text = "Good communication", isSelected = selectedChips.contains("Good communication")) { if (selectedChips.contains("Good communication")) selectedChips.remove("Good communication") else selectedChips.add("Good communication") }
                        ChipItem(text = "Helpful", isSelected = selectedChips.contains("Helpful")) { if (selectedChips.contains("Helpful")) selectedChips.remove("Helpful") else selectedChips.add("Helpful") }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    ChipItem(text = "Needs improvement", isSelected = selectedChips.contains("Needs improvement")) { if (selectedChips.contains("Needs improvement")) selectedChips.remove("Needs improvement") else selectedChips.add("Needs improvement") }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("ADDITIONAL FEEDBACK", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = LightGrey, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = additionalFeedback,
                        onValueChange = { additionalFeedback = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        placeholder = { Text("Write a short review about Amit...", color = LightGrey) },
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BrandOrange,
                            unfocusedBorderColor = Color.Transparent,
                            focusedContainerColor = Color(0xFFF3F4F6).copy(alpha = 0.5f),
                            unfocusedContainerColor = Color(0xFFF3F4F6).copy(alpha = 0.5f)
                        )
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = onSubmit,
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(30.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
                ) {
                    Text("Submit Review", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }

                TextButton(onClick = onSkip, modifier = Modifier.padding(bottom = 24.dp)) {
                    Text("Skip", color = MediumGrey, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
private fun ChipItem(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) BrandOrange else Color(0xFFF3F4F6))
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Text(
            text = text,
            color = if (isSelected) White else DarkGrey,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
