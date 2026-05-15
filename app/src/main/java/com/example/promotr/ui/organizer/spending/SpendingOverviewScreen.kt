package com.example.promotr.ui.organizer.spending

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Festival
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.TrendingUp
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
import com.example.promotr.ui.models.PaymentStatus
import com.example.promotr.ui.models.PaymentTransaction
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun SpendingOverviewScreen(
    totalSpent: String = "$12,450.00",
    monthlyChange: String = "4.2% from last month",
    thisMonth: String = "$3,200.00",
    pending: String = "$850.00",
    onBack: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    onManageBankAccount: () -> Unit = {},
    onSeeAllPayments: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToSpending: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    // Mock transactions
    val transactions = listOf(
        PaymentTransaction(
            id = "1",
            title = "Music Festival Staffing",
            iconName = "festival",
            iconColor = "#ec7f13",
            amount = "-$1,200.00",
            crewCount = 12,
            date = "Oct 12",
            status = PaymentStatus.PAID
        ),
        PaymentTransaction(
            id = "2",
            title = "Tech Conference 2024",
            iconName = "terminal",
            iconColor = "#3B82F6",
            amount = "-$850.00",
            crewCount = 8,
            date = "Oct 15",
            status = PaymentStatus.PENDING
        ),
        PaymentTransaction(
            id = "3",
            title = "Summer Gala Night",
            iconName = "celebration",
            iconColor = "#A855F7",
            amount = "-$2,400.00",
            crewCount = 15,
            date = "Oct 08",
            status = PaymentStatus.PAID
        ),
        PaymentTransaction(
            id = "4",
            title = "City Marathon Logistics",
            iconName = "sports_soccer",
            iconColor = "#F59E0B",
            amount = "-$5,000.00",
            crewCount = 40,
            date = "Sep 30",
            status = PaymentStatus.PAID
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
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIos,
                            contentDescription = "Back",
                            tint = Color(0xFF1B140D),
                            modifier = Modifier
                                .size(20.dp)
                                .clickable(onClick = onBack)
                        )
                        Text(
                            text = "Spending Overview",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B140D)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Menu",
                        tint = Color(0xFF1B140D),
                        modifier = Modifier
                            .size(24.dp)
                            .clickable(onClick = onMenuClick)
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Summary Cards
                item {
                    SpendingSummarySection(
                        totalSpent = totalSpent,
                        monthlyChange = monthlyChange,
                        thisMonth = thisMonth,
                        pending = pending
                    )
                }

                // Bank Account Status
                item {
                    BankAccountCard(
                        onManage = onManageBankAccount
                    )
                }

                // Payment History Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Payment History",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B140D)
                        )
                        Text(
                            text = "See All",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = HomePrimary,
                            modifier = Modifier.clickable(onClick = onSeeAllPayments)
                        )
                    }
                }

                // Transactions
                items(transactions) { transaction ->
                    TransactionCard(transaction = transaction)
                }
            }
        }

        // Bottom Navigation
        OrganizerSpendingBottomNav(
            currentTab = OrganizerSpendingTab.SPENDING,
            onTabSelected = { tab ->
                when (tab) {
                    OrganizerSpendingTab.HOME -> onNavigateToHome()
                    OrganizerSpendingTab.SPENDING -> onNavigateToSpending()
                    OrganizerSpendingTab.PROFILE -> onNavigateToProfile()
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun SpendingSummarySection(
    totalSpent: String,
    monthlyChange: String,
    thisMonth: String,
    pending: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Total Spent Card (Full Width)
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
                    color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(24.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "TOTAL SPENT",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF9A734C),
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = totalSpent,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B140D),
                    letterSpacing = (-0.5).sp
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.TrendingUp,
                        contentDescription = "Trending up",
                        tint = Color(0xFF10B981),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = monthlyChange,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF10B981)
                    )
                }
            }
        }

        // This Month and Pending Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SummaryCard(
                title = "THIS MONTH",
                amount = thisMonth,
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                title = "PENDING",
                amount = pending,
                amountColor = HomePrimary,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun SummaryCard(
    title: String,
    amount: String,
    amountColor: Color = Color(0xFF1B140D),
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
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
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF9A734C),
                letterSpacing = 0.5.sp
            )
            Text(
                text = amount,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = amountColor
            )
        }
    }
}

@Composable
private fun BankAccountCard(
    onManage: () -> Unit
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
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = Color(0xFFD1FAE5),
                            shape = RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Verified",
                        tint = Color(0xFF10B981),
                        modifier = Modifier.size(24.dp)
                    )
                }
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Bank Account Verified",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B140D)
                    )
                    Text(
                        text = "Your payouts are active",
                        fontSize = 12.sp,
                        color = Color(0xFF9A734C)
                    )
                }
            }
            Text(
                text = "Manage",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = HomePrimary,
                modifier = Modifier.clickable(onClick = onManage)
            )
        }
    }
}

@Composable
private fun TransactionCard(
    transaction: PaymentTransaction
) {
    val iconMap = mapOf(
        "festival" to Icons.Default.Festival,
        "terminal" to Icons.Default.Terminal,
        "celebration" to Icons.Default.Celebration,
        "sports_soccer" to Icons.Default.SportsSoccer
    )

    val iconColor = Color(android.graphics.Color.parseColor(transaction.iconColor))
    val backgroundColor = iconColor.copy(alpha = 0.1f)
    val icon = iconMap[transaction.iconName] ?: Icons.Default.Festival

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = HomeBackgroundLight,
                shape = RoundedCornerShape(0.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFF3EDE7).copy(alpha = 0.5f),
                shape = RoundedCornerShape(0.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = backgroundColor,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = transaction.title,
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Content
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = transaction.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1B140D)
                    )
                    Text(
                        text = transaction.amount,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B140D)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${transaction.crewCount} Crew members • ${transaction.date}",
                        fontSize = 12.sp,
                        color = Color(0xFF9A734C)
                    )
                    StatusBadge(status = transaction.status)
                }
            }
        }
    }
}

@Composable
private fun StatusBadge(status: PaymentStatus) {
    val statusData = when (status) {
        PaymentStatus.PAID -> {
            Triple("PAID", Color(0xFFD1FAE5), Color(0xFF059669))
        }
        PaymentStatus.PENDING -> {
            Triple("PENDING", Color(0xFFFFE2C6), HomePrimary)
        }
    }
    val (text, backgroundColor, textColor) = statusData

    Box(
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            letterSpacing = 0.3.sp
        )
    }
}

enum class OrganizerSpendingTab {
    HOME, SPENDING, PROFILE
}

@Composable
fun OrganizerSpendingBottomNav(
    currentTab: OrganizerSpendingTab,
    onTabSelected: (OrganizerSpendingTab) -> Unit,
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
                color = White.copy(alpha = 0.95f),
                shape = RoundedCornerShape(0.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 32.dp, vertical = 12.dp)
            .padding(bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OrganizerSpendingNavButton(
                icon = Icons.Default.Home,
                label = "Home",
                isSelected = currentTab == OrganizerSpendingTab.HOME,
                onClick = { onTabSelected(OrganizerSpendingTab.HOME) }
            )
            OrganizerSpendingNavButton(
                icon = Icons.Default.Payments,
                label = "Spending",
                isSelected = currentTab == OrganizerSpendingTab.SPENDING,
                onClick = { onTabSelected(OrganizerSpendingTab.SPENDING) }
            )
            OrganizerSpendingNavButton(
                icon = Icons.Default.AccountCircle,
                label = "Profile",
                isSelected = currentTab == OrganizerSpendingTab.PROFILE,
                onClick = { onTabSelected(OrganizerSpendingTab.PROFILE) }
            )
        }
    }
}

@Composable
private fun OrganizerSpendingNavButton(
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
            tint = if (isSelected) HomePrimary else Color(0xFF9A734C),
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) HomePrimary else Color(0xFF9A734C)
        )
    }
}
