package com.example.promotr.ui.crew.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.crew.home.BottomNavItem
import com.example.promotr.ui.crew.home.BottomNavigation
import com.example.promotr.ui.theme.*

@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onSettingsClick: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToMyJobs: () -> Unit,
    onNavigateToScan: () -> Unit,
    onNavigateToEarnings: () -> Unit
) {
    var isAvailable by remember { mutableStateOf(true) }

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
                    text = "My Profile",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center)
                )
                IconButton(onClick = onSettingsClick, modifier = Modifier.align(Alignment.CenterEnd)) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = DarkGrey)
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Profile Header
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(contentAlignment = Alignment.BottomEnd) {
                            Box(
                                modifier = Modifier
                                    .size(110.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFFECCC))
                                    .border(4.dp, White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = BrandOrange,
                                    modifier = Modifier.size(70.dp)
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(BrandOrange, CircleShape)
                                    .border(2.dp, White, CircleShape)
                                    .clickable { /* Edit */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null, tint = White, modifier = Modifier.size(16.dp))
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text("John Doe", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                        Text("Promoter", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = LightGrey, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Unavailable", fontSize = 14.sp, color = MediumGrey)
                        }
                    }
                }

                // Profile Completion
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(White, RoundedCornerShape(20.dp))
                            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(20.dp))
                            .padding(20.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Profile Completion", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                                Text("80%", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
                            }
                            LinearProgressIndicator(
                                progress = { 0.8f },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                                color = BrandOrange,
                                trackColor = Color(0xFFF3F4F6)
                            )
                            Text("Complete your bio to stand out to event managers", fontSize = 13.sp, color = MediumGrey)
                        }
                    }
                }

                // Payout & Availability
                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(White, RoundedCornerShape(20.dp))
                                .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(20.dp))
                                .padding(16.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("PAYOUT STATUS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF22C55E), modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Verified", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF22C55E))
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Button(
                                    onClick = { /* Details */ },
                                    modifier = Modifier.fillMaxWidth().height(36.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF7ED)),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text("Details", color = BrandOrange, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(White, RoundedCornerShape(20.dp))
                                .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(20.dp))
                                .padding(16.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("AVAILABILITY", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                                Text("Currently Active", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                                Spacer(modifier = Modifier.height(4.dp))
                                Switch(
                                    checked = isAvailable,
                                    onCheckedChange = { isAvailable = it },
                                    colors = SwitchDefaults.colors(checkedThumbColor = White, checkedTrackColor = BrandOrange)
                                )
                            }
                        }
                    }
                }

                // Stats Section
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("ACTIVITY STATS", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            StatCard(value = "24", label = "Jobs Completed", modifier = Modifier.weight(1f))
                            StatCard(value = "2", label = "Active Jobs", modifier = Modifier.weight(1f))
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            StatCard(value = "$1.2k", label = "Total Earnings", modifier = Modifier.weight(1f))
                            StatCard(value = "4.9 \u2605", label = "Avg. Rating", modifier = Modifier.weight(1f))
                        }
                    }
                }

                // Account Management
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("ACCOUNT MANAGEMENT", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(White, RoundedCornerShape(24.dp))
                                .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                        ) {
                            ManagementItem(Icons.Outlined.Psychology, "Skills & Experience")
                            HorizontalDivider(color = Color(0xFFF3F4F6), modifier = Modifier.padding(horizontal = 20.dp))
                            ManagementItem(Icons.Outlined.CalendarToday, "Availability Preferences")
                            HorizontalDivider(color = Color(0xFFF3F4F6), modifier = Modifier.padding(horizontal = 20.dp))
                            ManagementItem(Icons.Outlined.Payments, "Payments & Earnings")
                            HorizontalDivider(color = Color(0xFFF3F4F6), modifier = Modifier.padding(horizontal = 20.dp))
                            ManagementItem(Icons.Outlined.HelpOutline, "Help & Support")
                        }
                    }
                }

                // Logout
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFEF2F2), RoundedCornerShape(20.dp))
                            .border(1.dp, Color(0xFFFEE2E2), RoundedCornerShape(20.dp))
                            .clickable { /* Logout */ }
                            .padding(20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(Color(0xFFFFE4E6), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Logout, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Text("Log Out", color = Color(0xFFEF4444), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Bottom Navigation
        BottomNavigation(
            currentItem = BottomNavItem.PROFILE,
            onItemClick = { 
                when(it) {
                    BottomNavItem.HOME -> onNavigateToHome()
                    BottomNavItem.MY_JOBS -> onNavigateToMyJobs()
                    BottomNavItem.WALLET -> onNavigateToEarnings() // Fixed: Wallet maps to Earnings
                    BottomNavItem.SCAN -> onNavigateToScan()
                    else -> {}
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier) {
    Box(
        modifier = modifier
            .background(White, RoundedCornerShape(20.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(20.dp))
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = BrandOrange)
            Text(label, fontSize = 12.sp, color = MediumGrey, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun ManagementItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Action */ }
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFFFFF7ED), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, modifier = Modifier.weight(1f), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = LightGrey)
    }
}
