package com.example.promotr.ui.crew.earnings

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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.crew.home.BottomNavItem
import com.example.promotr.ui.crew.home.BottomNavigation
import com.example.promotr.ui.theme.*

@Composable
fun EarningsScreen(
    onBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToMyJobs: () -> Unit,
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                IconButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart)) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = DarkGrey)
                }
                Text(
                    text = "Earnings",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Total Earnings Card
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(24.dp, RoundedCornerShape(32.dp), spotColor = BrandOrange.copy(alpha = 0.2f))
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(Color(0xFF1F2937), Color(0xFF111827))
                                ),
                                shape = RoundedCornerShape(32.dp)
                            )
                            .padding(32.dp)
                    ) {
                        Column {
                            Text("TOTAL EARNINGS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = White.copy(alpha = 0.6f))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("\u20b945,200", fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = White)
                            
                            Spacer(modifier = Modifier.height(32.dp))
                            
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text("This Month", fontSize = 12.sp, color = White.copy(alpha = 0.6f))
                                    Text("\u20b912,400", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = White)
                                }
                                Box(modifier = Modifier.width(1.dp).height(40.dp).background(White.copy(alpha = 0.1f)))
                                Column(horizontalAlignment = Alignment.End) {
                                    Text("Available Balance", fontSize = 12.sp, color = White.copy(alpha = 0.6f))
                                    Text("\u20b95,800", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4ADE80))
                                }
                            }
                        }
                    }
                }

                // Payout Method Card
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(White, RoundedCornerShape(24.dp))
                            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                            .padding(20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF22C55E), modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("UPI Method Verified", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Next payout scheduled for Oct 15, 2024",
                                    fontSize = 14.sp,
                                    color = MediumGrey
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Button(
                                    onClick = { /* Change Method */ },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF7ED)),
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                                ) {
                                    Text("Change Method", color = BrandOrange, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .background(Color(0xFFFFF7ED), RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(40.dp))
                            }
                        }
                    }
                }

                // History Header
                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Earnings History", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                        Icon(Icons.Default.FilterList, contentDescription = "Filter", tint = MediumGrey)
                    }
                }

                // History Items
                items(listOf(
                    Triple("Music Fest 2024", "Sept 12, 2024", "\u20b92,500"),
                    Triple("Tech Summit Expo", "Sept 18, 2024", "\u20b91,800"),
                    Triple("Club Launch Night", "Aug 28, 2024", "\u20b93,200")
                )) { (title, date, amount) ->
                    HistoryItem(title, date, amount, status = if (title.contains("Tech")) "PENDING" else "PAID")
                }
            }
        }

        // Bottom Navigation
        BottomNavigation(
            currentItem = BottomNavItem.WALLET,
            onItemClick = { 
                when(it) {
                    BottomNavItem.HOME -> onNavigateToHome()
                    BottomNavItem.MY_JOBS -> onNavigateToMyJobs()
                    BottomNavItem.SCAN -> onNavigateToScan()
                    BottomNavItem.PROFILE -> onNavigateToProfile()
                    else -> {}
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun HistoryItem(title: String, date: String, amount: String, status: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFFF9FAFB), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = when {
                    title.contains("Music") -> Icons.Default.Event
                    title.contains("Tech") -> Icons.Default.Computer
                    else -> Icons.Default.LocalBar
                },
                contentDescription = null,
                tint = BrandOrange,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
            Text(date, fontSize = 13.sp, color = MediumGrey)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(amount, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
            Box(
                modifier = Modifier
                    .background(if (status == "PAID") Color(0xFFE8F5E9) else Color(0xFFFFF7ED), RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = status,
                    color = if (status == "PAID") Color(0xFF2E7D32) else Color(0xFFEA580C),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
