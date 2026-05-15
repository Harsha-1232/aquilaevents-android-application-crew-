package com.example.promotr.ui.crew.jobapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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

@Composable
fun JobConfirmedScreen(
    onBack: () -> Unit,
    onViewJobDetails: () -> Unit,
    onChatWithBot: () -> Unit
) {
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
                    Icon(Icons.Default.ChevronLeft, contentDescription = "Back", tint = DarkGrey, modifier = Modifier.size(32.dp))
                }
                Text(
                    text = "Promoter",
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
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Success Circle
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color(0xFF2E7D32), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = White, modifier = Modifier.size(32.dp))
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Job Confirmed",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Text(
                    text = "You're all set for your next gig!",
                    fontSize = 16.sp,
                    color = MediumGrey
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Job Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White, RoundedCornerShape(24.dp))
                        .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                        .padding(20.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFFFFF7ED), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text("Upcoming", color = Color(0xFFEA580C), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Brand Ambassador - Tech Summit",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = DarkGrey,
                                lineHeight = 24.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, contentDescription = null, tint = LightGrey, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Convention Center, Hall B", fontSize = 14.sp, color = MediumGrey)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("\u2600\ufe0f", fontSize = 16.sp) // Sun icon
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("22\u00b0C \u2022 Mostly Sunny", fontSize = 14.sp, color = MediumGrey)
                            }
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            Divider(color = Color(0xFFF3F4F6))
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .background(Color(0xFFFFF7ED), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.CalendarToday, contentDescription = null, tint = Color(0xFFEA580C), modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text("Sat, Nov 12, 2023", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                                    Text("09:00 AM - 05:00 PM", fontSize = 13.sp, color = MediumGrey)
                                }
                            }
                        }
                        
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFFF3F4F6))
                        ) {
                            // Job Image placeholder
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Info Box
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF0F7FF), RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = Color(0xFF3B82F6), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Important:", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E40AF))
                        Text(
                            text = "Please reach on time and follow instructions given by the organizer upon arrival.",
                            fontSize = 14.sp,
                            color = Color(0xFF1E40AF),
                            lineHeight = 20.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(120.dp))
            }
        }

        // Bottom Buttons
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onViewJobDetails,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Text("View Job Details", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
            
            OutlinedButton(
                onClick = onChatWithBot,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF3F4F6)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkGrey)
            ) {
                Text("Chat with Bot", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
