package com.example.promotr.ui.crew.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.crew.home.BottomNavItem
import com.example.promotr.ui.crew.home.BottomNavigation
import com.example.promotr.ui.theme.*

@Composable
fun NotificationsScreen(
    onBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToMyJobs: () -> Unit,
    onNavigateToEarnings: () -> Unit,
    onNavigateToScan: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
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
                    text = "Notifications",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                TextButton(onClick = { /* Clear All */ }) {
                    Text("Clear All", color = BrandOrange, fontWeight = FontWeight.Bold)
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 100.dp)
            ) {
                item {
                    SectionHeader("RECENT")
                    Spacer(modifier = Modifier.height(16.dp))
                    NotificationCard(
                        title = "New Job Request",
                        message = "Gig: Summer Festival Stage Crew. Location: Downtown...",
                        time = "2h ago",
                        icon = Icons.Default.Work,
                        iconBg = Color(0xFFFFF7ED),
                        iconTint = BrandOrange,
                        isUnread = true
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                item {
                    SectionHeader("EARLIER")
                    Spacer(modifier = Modifier.height(16.dp))
                }

                items(listOf(
                    NotificationItem(
                        "Job Confirmed",
                        "Your gig for the Annual Gala is confirmed. Check arrival details.",
                        "5h ago",
                        Icons.Default.CheckCircle,
                        Color(0xFFE8F5E9),
                        Color(0xFF22C55E)
                    ),
                    NotificationItem(
                        "Payment Released",
                        "The payment for 'Corporate Expo' has been sent to your wallet.",
                        "1d ago",
                        Icons.Default.AccountBalanceWallet,
                        Color(0xFFEFF6FF),
                        Color(0xFF3B82F6)
                    ),
                    NotificationItem(
                        "Reminder",
                        "Don't forget to check in for your shift in 30 minutes.",
                        "2d ago",
                        Icons.Default.Notifications,
                        Color(0xFFFFF7ED),
                        BrandOrange
                    ),
                    NotificationItem(
                        "Past Job Feedback",
                        "How was your experience at the Tech Expo? Rate the organizer now.",
                        "3d ago",
                        Icons.Default.Message,
                        Color(0xFFF5F3FF),
                        Color(0xFF8B5CF6)
                    )
                )) { item ->
                    NotificationRow(item)
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }

        // Bottom Navigation
        BottomNavigation(
            currentItem = BottomNavItem.HOME, // Not really on home, but it's a top-level overlay usually
            onItemClick = { 
                when(it) {
                    BottomNavItem.HOME -> onNavigateToHome()
                    BottomNavItem.MY_JOBS -> onNavigateToMyJobs()
                    BottomNavItem.WALLET -> onNavigateToEarnings()
                    BottomNavItem.SCAN -> onNavigateToScan()
                    BottomNavItem.PROFILE -> onNavigateToProfile()
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = LightGrey,
        letterSpacing = 1.sp
    )
}

@Composable
private fun NotificationCard(
    title: String,
    message: String,
    time: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    iconTint: Color,
    isUnread: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isUnread) Color(0xFFFFF7ED).copy(alpha = 0.5f) else White, RoundedCornerShape(24.dp))
            .border(1.dp, if (isUnread) Color(0xFFFFF7ED) else Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(iconBg, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(title, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                    if (isUnread) {
                        Box(modifier = Modifier.size(10.dp).background(BrandOrange, CircleShape))
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(message, fontSize = 14.sp, color = MediumGrey, lineHeight = 20.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(time, fontSize = 12.sp, color = LightGrey)
            }
        }
    }
}

data class NotificationItem(
    val title: String,
    val message: String,
    val time: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val iconBg: Color,
    val iconTint: Color
)

@Composable
private fun NotificationRow(item: NotificationItem) {
    Row(verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(item.iconBg, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(item.icon, contentDescription = null, tint = item.iconTint, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
            Spacer(modifier = Modifier.height(4.dp))
            Text(item.message, fontSize = 14.sp, color = MediumGrey, lineHeight = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(item.time, fontSize = 12.sp, color = LightGrey)
        }
    }
}
