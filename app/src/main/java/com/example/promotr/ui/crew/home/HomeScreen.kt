package com.example.promotr.ui.crew.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.components.ProgressBar
import com.example.promotr.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToEarnings: () -> Unit = {},
    onNavigateToMyJobs: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToJobApplication: (String) -> Unit = {},
    onFinishSetup: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onNavigateToScan: () -> Unit = {}
) {
    var selectedCategory by remember { mutableStateOf("For You") }
    var currentNavItem by remember { mutableStateOf(BottomNavItem.HOME) }

    val categories = listOf("For You", "Events", "Promotions", "Hospitality")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .statusBarsPadding()
    ) {

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 170.dp)
        ) {
            // Header Section
            item {
                HomeHeader(
                    userLocation = "Mumbai",
                    onNotificationsClick = onNotificationsClick
                )
            }


            // Search Bar
            item {
                SearchBar()
            }

            // Profile Completion Banner
            item {
                ProfileCompletionBanner(onFinishSetup = onFinishSetup)
            }

            // Earnings Card
            item {
                EarningsCard(onViewEarnings = onNavigateToEarnings)
            }

            // Premium Gigs Banner
            item {
                PremiumGigsBanner()
            }

            // Suggested Jobs Section
            item {
                SuggestedJobsHeader()
            }

            // Category Tabs
            item {
                CategoryTabs(categories, selectedCategory) { selectedCategory = it }
            }

            // Job Listings
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    JobCard(
                        title = "VIP Lounge Host",
                        company = "Tech Summit 2024",
                        location = "BKC, Mumbai",
                        time = "2 Days (8 hrs/day)",
                        pay = "\u20b91,500",
                        payType = "PER DAY",
                        imageUrl = "", // Placeholder
                        onClick = { onNavigateToJobApplication("1") }
                    )
                    JobCard(
                        title = "Ticketing Assistant",
                        company = "IPL Match Day",
                        location = "Wankhede Stadium",
                        time = "Tonight (6 hrs)",
                        pay = "\u20b9800",
                        payType = "PER SHIFT",
                        imageUrl = "", // Placeholder
                        onClick = { onNavigateToJobApplication("2") }
                    )
                }
            }
        }

        // Bottom Navigation
        BottomNavigation(
            currentItem = currentNavItem,
            onItemClick = { 
                currentNavItem = it
                when(it) {
                    BottomNavItem.MY_JOBS -> {
                        // Navigate to My Jobs route
                        onNavigateToMyJobs()
                    }
                    BottomNavItem.WALLET -> onNavigateToEarnings()
                    BottomNavItem.PROFILE -> onNavigateToProfile()
                    BottomNavItem.SCAN -> onNavigateToScan()
                    else -> {}
                }
            },
            showScanAction = true,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}


@Composable
private fun HomeHeader(userLocation: String, onNotificationsClick: () -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFFFFECCC), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "JD",
                    color = BrandOrange,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Hi Mohit", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(SuccessGreen, CircleShape)
                    )
                }
                Text("$userLocation • Available Today", fontSize = 12.sp, color = BrandOrange, fontWeight = FontWeight.Bold)

            }
        }
        
        Box(
            modifier = Modifier
                .size(48.dp)
                .shadow(
                    elevation = 6.dp,
                    shape = CircleShape,
                    spotColor = Color.Black.copy(alpha = 0.08f),
                    ambientColor = Color.Black.copy(alpha = 0.04f)
                )
                .background(White, CircleShape)
                .border(1.dp, Color(0xFFEFF2F7), CircleShape)
                .clickable(onClick = onNotificationsClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.NotificationsNone,
                contentDescription = "Notifications",
                tint = Color(0xFF0B1327),
                modifier = Modifier.size(25.dp)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 9.dp, end = 10.dp)
                    .size(5.dp)
                    .background(BrandOrange, CircleShape)
            )
        }
    }
}

@Composable
private fun SearchBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(54.dp)
            .background(White, RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, contentDescription = null, tint = LightGrey, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text("Search for jobs...", color = LightGrey, fontSize = 15.sp)
        }
    }
}

@Composable
private fun ProfileCompletionBanner(onFinishSetup: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .background(White, RoundedCornerShape(24.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Complete your profile", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                    Text("in 3 minutes", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Unlock access to 100+ premium jobs", fontSize = 12.sp, color = MediumGrey)
                }
                Button(
                    onClick = onFinishSetup,
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text("Finish Setup", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }
            
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("PROFILE STRENGTH", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                    Text("55%", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = LightGrey)
                }
                ProgressBar(progress = 0.55f, progressColor = BrandOrange, height = 6.dp)
            }
        }
    }
}

@Composable
private fun EarningsCard(onViewEarnings: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(170.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1A1A1A), Color(0xFF2D241B))
                )
            )
            .clickable { onViewEarnings() }
            .padding(20.dp)
    ) {
        Column {
            Text("This Week's Earnings", color = MediumGrey, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("\u20b94,200", color = White, fontSize = 36.sp, fontWeight = FontWeight.ExtraBold)
            
            Spacer(modifier = Modifier.weight(1f))
            
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .background(White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Jobs: 3", color = White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                
                Box(modifier = Modifier.width(1.dp).height(24.dp).background(White.copy(alpha = 0.2f)))
                
                Row(
                    modifier = Modifier
                        .background(White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Rating: 4.6", color = White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun PremiumGigsBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .background(Color(0xFFFFF7ED), RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFFFFEDD5), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.WorkspacePremium,
                    contentDescription = null,
                    tint = BrandOrange,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("You're eligible for Premium Gigs", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                Text("Earn up to 2x more per shift", fontSize = 12.sp, color = MediumGrey)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = BrandOrange)
        }
    }
}

@Composable
private fun SuggestedJobsHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Suggested Jobs", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
        Text("See all", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
    }
}

@Composable
private fun CategoryTabs(categories: List<String>, selected: String, onSelect: (String) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.padding(bottom = 20.dp)
    ) {
        items(categories) { category ->
            val isSelected = category == selected
            Box(
                modifier = Modifier
                    .background(if (isSelected) BrandOrange else White, RoundedCornerShape(24.dp))
                    .border(1.dp, if (isSelected) BrandOrange else Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                    .clickable { onSelect(category) }
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = category,
                    color = if (isSelected) White else MediumGrey,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun JobCard(
    title: String,
    company: String,
    location: String,
    time: String,
    pay: String,
    payType: String,
    imageUrl: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(24.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
            .padding(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                // Job Image
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFFFF3E4)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Business,
                        contentDescription = null,
                        tint = BrandOrange,
                        modifier = Modifier.size(42.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                            Text(company, fontSize = 13.sp, color = MediumGrey)
                        }
                        // Pay Badge
                        Column(
                            modifier = Modifier
                                .background(Color(0xFFFFF7ED), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(pay, color = BrandOrange, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                            Text(payType, color = BrandOrange, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // Tags
                    @OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
                    androidx.compose.foundation.layout.FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TagChip(Icons.Outlined.LocationOn, location)
                        TagChip(Icons.Outlined.AccessTime, time)
                    }
                }
            }
            
            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Text("Quick Apply", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun TagChip(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(
        modifier = Modifier
            .background(Color(0xFFF9FAFB), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = LightGrey, modifier = Modifier.size(14.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, fontSize = 11.sp, color = MediumGrey, fontWeight = FontWeight.Medium)
    }
}
