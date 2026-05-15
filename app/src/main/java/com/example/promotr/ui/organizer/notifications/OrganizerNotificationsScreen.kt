package com.example.promotr.ui.organizer.notifications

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.models.Notification
import com.example.promotr.ui.models.NotificationSection
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun OrganizerNotificationsScreen(
    onMarkAllAsRead: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToEarnings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    // Mock notifications
    val todayNotifications = listOf(
        Notification(
            id = "1",
            title = "New Application",
            description = "John Doe applied for 'Stage Hand - Summer Fest'",
            timeAgo = "2m",
            iconName = "person",
            isRead = false,
            section = NotificationSection.TODAY
        ),
        Notification(
            id = "2",
            title = "Job Completed",
            description = "The task 'Rigging Setup' has been marked as finished",
            timeAgo = "1h",
            iconName = "check_circle",
            isRead = false,
            section = NotificationSection.TODAY
        )
    )

    val earlierNotifications = listOf(
        Notification(
            id = "3",
            title = "Payment Successful",
            description = "Payment of $450.00 processed for 'Tech Crew'",
            timeAgo = "3h",
            iconName = "account_balance_wallet",
            isRead = true,
            section = NotificationSection.EARLIER
        ),
        Notification(
            id = "4",
            title = "New Application",
            description = "Sarah Smith applied for 'Lighting Assistant'",
            timeAgo = "5h",
            iconName = "person",
            isRead = true,
            section = NotificationSection.EARLIER
        ),
        Notification(
            id = "5",
            title = "Roster Update",
            description = "All shifts for 'Main Stage' are now fully staffed.",
            timeAgo = "Yesterday",
            iconName = "assignment",
            isRead = true,
            section = NotificationSection.EARLIER
        )
    )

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
                        color = HomeBackgroundLight.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Notifications",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B140D)
                    )
                    Text(
                        text = "Mark all as read",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = HomePrimary,
                        modifier = Modifier.clickable(onClick = onMarkAllAsRead)
                    )
                }
            }

            // Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 16.dp,
                    top = 16.dp,
                    end = 16.dp,
                    bottom = 100.dp
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Today Section
                item {
                    SectionHeader("Today")
                }
                items(todayNotifications) { notification ->
                    NotificationCard(notification = notification)
                }

                // Earlier Section
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    SectionHeader("Earlier")
                }
                items(earlierNotifications) { notification ->
                    NotificationCard(notification = notification)
                }
            }
        }

        // Bottom Navigation
        OrganizerNotificationsBottomNav(
            currentTab = OrganizerNotificationsTab.NOTIFICATIONS,
            onTabSelected = { tab ->
                when (tab) {
                    OrganizerNotificationsTab.HOME -> onNavigateToHome()
                    OrganizerNotificationsTab.EARNINGS -> onNavigateToEarnings()
                    OrganizerNotificationsTab.PROFILE -> onNavigateToProfile()
                    OrganizerNotificationsTab.NOTIFICATIONS -> { /* Already on notifications */ }
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text = text,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF6B7280),
        letterSpacing = 1.2.sp,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 12.dp)
    )
}

@Composable
private fun NotificationCard(
    notification: Notification
) {
    val iconMap = mapOf(
        "person" to Icons.Default.Person,
        "check_circle" to Icons.Default.CheckCircle,
        "account_balance_wallet" to Icons.Default.AccountBalanceWallet,
        "assignment" to Icons.Default.Assignment
    )

    val icon = iconMap[notification.iconName] ?: Icons.Default.Person
    val backgroundColor = if (notification.isRead) White else HomePrimary.copy(alpha = 0.05f)
    val borderColor = if (notification.isRead) Color.Transparent else HomePrimary.copy(alpha = 0.1f)
    val iconBackgroundColor = if (notification.isRead) Color(0xFFF1F5F9) else White
    val iconTint = if (notification.isRead) Color(0xFF64748B) else Color(0xFF475569)
    val titleColor = if (notification.isRead) Color(0xFF475569) else Color(0xFF1B140D)
    val titleWeight = if (notification.isRead) FontWeight.SemiBold else FontWeight.Bold
    val descriptionColor = if (notification.isRead) Color(0xFF64748B) else Color(0xFF475569)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (notification.isRead) 0.dp else 1.dp,
                shape = RoundedCornerShape(12.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .then(
                if (!notification.isRead) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = RoundedCornerShape(12.dp)
                    )
                } else {
                    Modifier
                }
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = iconBackgroundColor,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .shadow(
                        elevation = if (notification.isRead) 0.dp else 1.dp,
                        shape = RoundedCornerShape(12.dp),
                        spotColor = Color.Black.copy(alpha = 0.05f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = notification.title,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = if (notification.isRead) 0.dp else 24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = notification.title,
                        fontSize = 16.sp,
                        fontWeight = titleWeight,
                        color = titleColor
                    )
                    Text(
                        text = notification.timeAgo,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF64748B)
                    )
                }
                Text(
                    text = notification.description,
                    fontSize = 14.sp,
                    color = descriptionColor,
                    lineHeight = 20.sp
                )
            }
        }

        // Unread Indicator (positioned absolutely)
        if (!notification.isRead) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 16.dp)
                    .size(8.dp)
                    .background(
                        color = HomePrimary,
                        shape = CircleShape
                    )
            )
        }
    }
}

enum class OrganizerNotificationsTab {
    HOME, EARNINGS, PROFILE, NOTIFICATIONS
}

@Composable
fun OrganizerNotificationsBottomNav(
    currentTab: OrganizerNotificationsTab,
    onTabSelected: (OrganizerNotificationsTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(0.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = White.copy(alpha = 0.9f),
                shape = RoundedCornerShape(0.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFE5E7EB).copy(alpha = 0.5f),
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OrganizerNotificationsNavButton(
                icon = Icons.Default.Home,
                label = "Home",
                isSelected = currentTab == OrganizerNotificationsTab.HOME,
                onClick = { onTabSelected(OrganizerNotificationsTab.HOME) }
            )
            OrganizerNotificationsNavButton(
                icon = Icons.Default.Payments,
                label = "Earnings",
                isSelected = currentTab == OrganizerNotificationsTab.EARNINGS,
                onClick = { onTabSelected(OrganizerNotificationsTab.EARNINGS) }
            )
            OrganizerNotificationsNavButton(
                icon = Icons.Default.AccountCircle,
                label = "Profile",
                isSelected = currentTab == OrganizerNotificationsTab.PROFILE,
                onClick = { onTabSelected(OrganizerNotificationsTab.PROFILE) }
            )
        }
    }
}

@Composable
private fun OrganizerNotificationsNavButton(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) HomePrimary else Color(0xFF6B7280),
            modifier = Modifier.size(26.dp)
        )
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
            color = if (isSelected) HomePrimary else Color(0xFF6B7280),
            letterSpacing = 0.5.sp
        )
    }
}
