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
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.promotr.ui.models.JobListing
import com.example.promotr.ui.theme.*

@Composable
fun JobApplicationStep1Screen(
    job: JobListing,
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var isAgreed by remember { mutableStateOf(false) }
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
                    modifier = Modifier.align(Alignment.Center)
                )
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share",
                    tint = BrandOrange,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.CenterEnd)
                        .clickable { /* Share */ }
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

                // Job Title
                Text(
                    text = "Tree Plantation Volunteer",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = LightGrey, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Central Park, NY", fontSize = 14.sp, color = MediumGrey)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Map Placeholder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xFFE5E7EB)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(48.dp))
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Pay & Duration
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White, RoundedCornerShape(20.dp))
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("PAY RATE", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("\u20b9500", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = BrandOrange)
                            Text("/hr", fontSize = 14.sp, color = MediumGrey)
                        }
                    }
                    Box(modifier = Modifier.width(1.dp).height(40.dp).background(Color(0xFFF3F4F6)))
                    Column(horizontalAlignment = Alignment.End) {
                        Text("DURATION", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                        Text("5 Hours", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Job Information Section
                JobInfoCard(
                    title = "Job Information",
                    icon = Icons.Default.Info,
                    content = {
                        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                            InfoRow(icon = Icons.Default.CalendarToday, title = "Date & Time", value = "Sat, Oct 24 \u2022 09:00 AM - 02:00 PM")
                            InfoRow(icon = Icons.Default.Checkroom, title = "Dress Code", value = "Black T-shirt, Jeans, Closed Shoes")
                            InfoRow(icon = Icons.Default.PersonOutline, title = "Age Requirement", value = "18+ Years Old")
                        }
                    }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Work Requirements Section
                JobInfoCard(
                    title = "Work Requirements",
                    icon = Icons.Default.Description,
                    content = {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text(
                                text = "Assist in planting saplings in the designated area. You will be working in a team of 4. Please bring your own water bottle and gloves if possible. This is an outdoor activity, so please dress according to the weather.",
                                fontSize = 15.sp,
                                color = MediumGrey,
                                lineHeight = 22.sp
                            )
                            
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFF9FAFB), RoundedCornerShape(16.dp))
                                    .padding(16.dp)
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("ARRIVAL INSTRUCTIONS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                                    Text(
                                        text = "Please arrive 15 minutes early at the North Gate entrance. Look for the team lead...",
                                        fontSize = 14.sp,
                                        color = DarkGrey
                                    )
                                }
                            }
                        }
                    }
                )

                Spacer(modifier = Modifier.height(140.dp))
            }
        }

        // Bottom Application Bar
        Surface(
            modifier = Modifier.align(Alignment.BottomCenter),
            shadowElevation = 16.dp,
            color = White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = isAgreed,
                        onCheckedChange = { isAgreed = it },
                        colors = CheckboxDefaults.colors(checkedColor = BrandOrange)
                    )
                    Text("I agree to the requirements and want to apply for this job.", fontSize = 13.sp, color = DarkGrey)
                }
                
                Button(
                    onClick = { isButtonPressed = true; onNext() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .scale(buttonScale),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                    enabled = isAgreed
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Apply Now", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun JobInfoCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(24.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
            }
            content()
        }
    }
}

@Composable
private fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFFF0F7FF), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF3B82F6), modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontSize = 12.sp, color = LightGrey)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        }
    }
}
