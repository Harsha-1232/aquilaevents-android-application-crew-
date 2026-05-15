package com.example.promotr.ui.crew.jobapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.*

@Composable
fun JobApplicationStep3Screen(
    onGoToHome: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        // Close Button
        IconButton(
            onClick = onGoToHome,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
        ) {
            Icon(Icons.Default.Close, contentDescription = "Close", tint = LightGrey)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Success Circle
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(0xFFFEF3E7), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(BrandOrange, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = White, modifier = Modifier.size(32.dp))
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Headline
            Text(
                text = "Successfully Applied",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkGrey,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Your job application has been submitted successfully.",
                fontSize = 16.sp,
                color = MediumGrey,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Status Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(White, RoundedCornerShape(24.dp))
                    .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                    .padding(24.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Text("\u231b", fontSize = 24.sp) // Hourglass emoji
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Waiting for organizer confirmation", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                            Text("The organizer usually responds within 24-48 hours.", fontSize = 13.sp, color = MediumGrey)
                        }
                    }
                    
                    HorizontalDivider(color = Color(0xFFF3F4F6))
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFF3F4F6))
                        ) {
                            // Placeholder for job image
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("APPLIED FOR", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                            Text("Summer Music Festival Crew", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(64.dp))

            // Go to Home Button
            Button(
                onClick = onGoToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .shadow(8.dp, RoundedCornerShape(28.dp)),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Text(
                    text = "Go to Home",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
            }
        }
    }
}
