package com.example.promotr.ui.crew.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.TrendingUp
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
fun ExclusiveOpportunitiesScreen(
    onBack: () -> Unit,
    onAccept: () -> Unit,
    onDecline: () -> Unit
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
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = DarkGrey)
                }
                Text(
                    text = "Exclusive",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Exclusive Opportunities",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey,
                    lineHeight = 38.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "You received these because of your professional rating",
                        fontSize = 15.sp,
                        color = MediumGrey,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "(4.8\u2605)",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandOrange
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Premium Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(16.dp, RoundedCornerShape(32.dp), spotColor = BrandOrange.copy(alpha = 0.1f))
                        .background(White, RoundedCornerShape(32.dp))
                        .border(1.dp, BrandOrange.copy(alpha = 0.1f), RoundedCornerShape(32.dp))
                ) {
                    Column {
                        // Card Header (Timer)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFF7ED), RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                                .padding(horizontal = 20.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Expires in: 04:59", color = BrandOrange, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(6.dp).background(BrandOrange, CircleShape))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("HIGH DEMAND", color = BrandOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        // Card Content
                        Column(modifier = Modifier.padding(20.dp)) {
                            // Image Placeholder
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(Color(0xFFE5E7EB)),
                                contentAlignment = Alignment.BottomStart
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(12.dp)
                                        .background(White.copy(alpha = 0.9f), RoundedCornerShape(8.dp))
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text("PREMIUM LISTING", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                                }
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            // Badges
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                BadgeChip(Icons.Default.Verified, "VERIFIED ONLY", Color(0xFFEFF6FF), Color(0xFF3B82F6))
                                BadgeChip(Icons.Default.Payments, "PREMIUM PAY", Color(0xFFFFF7ED), BrandOrange)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            BadgeChip(Icons.Default.TrendingUp, "REP BOOST", Color(0xFFF5F3FF), Color(0xFF8B5CF6))

                            Spacer(modifier = Modifier.height(20.dp))

                            Text("Tech Summit Lead", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, contentDescription = null, tint = LightGrey, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("New Delhi, India \u2022 09:00 AM - 06:00 PM", fontSize = 15.sp, color = MediumGrey)
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier.size(32.dp).background(BrandOrange, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.Stars, contentDescription = null, tint = White, modifier = Modifier.size(18.dp))
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text("Premium Rate:", fontSize = 14.sp, color = BrandOrange, fontWeight = FontWeight.Bold)
                                        Text("\u20b92,200", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFFFFF7ED), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text("+ 2x Review Bonus", color = BrandOrange, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            Spacer(modifier = Modifier.height(32.dp))

                            Button(
                                onClick = onAccept,
                                modifier = Modifier.fillMaxWidth().height(60.dp),
                                shape = RoundedCornerShape(30.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
                            ) {
                                Text("Accept Opportunity \u2192", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }

                            TextButton(
                                onClick = onDecline,
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                            ) {
                                Text("Decline this offer", color = MediumGrey, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Info Box
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF9FAFB), RoundedCornerShape(24.dp))
                        .padding(20.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "These jobs are exclusively offered to crew members with high performance scores. Accepting this job and completing it successfully will boost your ranking by 15 points.",
                        fontSize = 14.sp,
                        color = MediumGrey,
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun BadgeChip(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, bg: Color, tint: Color) {
    Row(
        modifier = Modifier
            .background(bg, RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(14.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(text, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = tint)
    }
}
