package com.example.promotr.ui.crew.jobs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Festival
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.crew.home.BottomNavItem
import com.example.promotr.ui.crew.home.BottomNavigation
import com.example.promotr.ui.theme.*

@Composable
fun MyJobsScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToEarnings: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToScan: () -> Unit,
    onViewJobDetails: (String) -> Unit
) {
    var selectedTab by remember { mutableStateOf("Current") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "My Jobs",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                IconButton(
                    onClick = { /* Calendar */ },
                    modifier = Modifier.background(White, CircleShape).size(44.dp)
                ) {
                    Icon(Icons.Default.CalendarMonth, contentDescription = "Calendar", tint = DarkGrey)
                }
            }

            // Tab Switcher
            Row(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(Color(0xFFF3F4F6), RoundedCornerShape(28.dp))
                    .padding(4.dp)
            ) {
                TabItem(
                    label = "Current",
                    isSelected = selectedTab == "Current",
                    modifier = Modifier.weight(1f),
                    onClick = { selectedTab = "Current" }
                )
                TabItem(
                    label = "Past",
                    isSelected = selectedTab == "Past",
                    modifier = Modifier.weight(1f),
                    onClick = { selectedTab = "Past" }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Job List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (selectedTab == "Current") {
                    item {
                        MyJobCard(
                            status = "IN PROGRESS",
                            statusColor = Color(0xFFFFF7ED),
                            statusTextColor = Color(0xFFEA580C),
                            title = "Summer Festival Stage Crew",
                            location = "Central Park, Main Stage Area",
                            time = "Now - 10:00 PM",
                            icon = Icons.Default.Festival,
                            iconBg = Color(0xFFFFF7ED),
                            iconTint = Color(0xFFEA580C),
                            showAvatars = true,
                            onViewDetails = { onViewJobDetails("1") }
                        )
                    }
                    item {
                        MyJobCard(
                            status = "UPCOMING",
                            statusColor = Color(0xFFEFF6FF),
                            statusTextColor = Color(0xFF3B82F6),
                            title = "Tech Expo Registration",
                            location = "Convention Center, Hall B",
                            time = "Tomorrow, 08:30 AM - 05:00 PM",
                            icon = Icons.Default.Computer,
                            iconBg = Color(0xFFEFF6FF),
                            iconTint = Color(0xFF3B82F6),
                            showFooter = true,
                            footerText = "Shift confirmed 2h ago",
                            onViewDetails = { onViewJobDetails("2") }
                        )
                    }
                    item {
                        MyJobCard(
                            status = "UPCOMING",
                            statusColor = Color(0xFFEFF6FF),
                            statusTextColor = Color(0xFF3B82F6),
                            title = "Gala Dinner VIP Server",
                            location = "Grand Hyatt Hotel",
                            time = "Friday, Jun 14 \u2022 18:00",
                            icon = Icons.Default.Restaurant,
                            iconBg = Color(0xFFF5F3FF),
                            iconTint = Color(0xFF8B5CF6),
                            showFooter = true,
                            footerText = "Waitlist: Position #2",
                            onViewDetails = { onViewJobDetails("3") }
                        )
                    }
                }
            }
        }

        // Bottom Navigation
        BottomNavigation(
            currentItem = BottomNavItem.MY_JOBS,
            onItemClick = { 
                when(it) {
                    BottomNavItem.HOME -> onNavigateToHome()
                    BottomNavItem.WALLET -> onNavigateToEarnings() // Fixed: Wallet maps to Earnings
                    BottomNavItem.PROFILE -> onNavigateToProfile()
                    BottomNavItem.SCAN -> onNavigateToScan()
                    else -> {}
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun TabItem(label: String, isSelected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(24.dp))
            .background(if (isSelected) White else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) DarkGrey else MediumGrey
        )
    }
}

@Composable
private fun MyJobCard(
    status: String,
    statusColor: Color,
    statusTextColor: Color,
    title: String,
    location: String,
    time: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    iconTint: Color,
    showAvatars: Boolean = false,
    showFooter: Boolean = false,
    footerText: String = "",
    onViewDetails: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(24.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Box(
                        modifier = Modifier
                            .background(statusColor, RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(status, color = statusTextColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(title, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(iconBg, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
                }
            }
            
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = LightGrey, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(location, fontSize = 14.sp, color = MediumGrey)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = if (status == "IN PROGRESS") BrandOrange else LightGrey, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(time, fontSize = 14.sp, color = if (status == "IN PROGRESS") BrandOrange else MediumGrey, fontWeight = if (status == "IN PROGRESS") FontWeight.Bold else FontWeight.Normal)
                }
            }
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (showAvatars) {
                    Row(horizontalArrangement = Arrangement.spacedBy((-8).dp)) {
                        repeat(3) {
                            Box(modifier = Modifier.size(28.dp).background(Color(0xFFE5E7EB), CircleShape).border(2.dp, White, CircleShape))
                        }
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(Color(0xFFF3F4F6), CircleShape)
                                .border(2.dp, White, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("+4", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MediumGrey)
                        }
                    }
                } else if (showFooter) {
                    Text(footerText, fontSize = 13.sp, color = LightGrey)
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }
                
                Button(
                    onClick = onViewDetails,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if (status == "IN PROGRESS") BrandOrange else Color(0xFFF3F4F6)),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        "View Details", 
                        fontSize = 14.sp, 
                        fontWeight = FontWeight.Bold, 
                        color = if (status == "IN PROGRESS") White else DarkGrey
                    )
                }
            }
        }
    }
}
