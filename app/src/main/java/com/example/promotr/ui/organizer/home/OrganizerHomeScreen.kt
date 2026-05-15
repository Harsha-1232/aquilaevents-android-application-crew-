package com.example.promotr.ui.organizer.home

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.models.JobPostStatus
import com.example.promotr.ui.models.OrganizerJobPost
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.HomeSurfaceDark
import com.example.promotr.ui.theme.White

@Composable
fun OrganizerHomeScreen(
    onNavigateToEarnings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onPostNewJob: () -> Unit = {},
    onViewAllJobs: () -> Unit = {},
    onReviewApplicants: (String) -> Unit = {},
    onManageCrew: (String) -> Unit = {},
    onEditDraft: (String) -> Unit = {},
    onPublishNow: (String) -> Unit = {},
    onNotificationsClick: () -> Unit = {}
) {
    var currentNavItem by remember { mutableStateOf(OrganizerBottomNavItem.HOME) }

    // Mock job posts data
    val jobPosts = remember {
        listOf(
            OrganizerJobPost(
                id = "1",
                title = "Event Promoter",
                status = JobPostStatus.ACTIVE,
                postedTime = "2h ago",
                location = "Convention Center, Downtown",
                date = "Sat, Oct 24",
                time = "9:00 AM - 5:00 PM",
                applicantsCount = 8,
                requiredCount = 14,
                isQuotaReached = false
            ),
            OrganizerJobPost(
                id = "2",
                title = "Stage Technician Asst.",
                status = JobPostStatus.ACTIVE,
                postedTime = "1d ago",
                location = "Grand Music Hall",
                date = "Fri, Oct 23",
                time = "4:00 PM - 11:00 PM",
                applicantsCount = 12,
                requiredCount = 5,
                isQuotaReached = true
            ),
            OrganizerJobPost(
                id = "3",
                title = "Registration Staff",
                status = JobPostStatus.DRAFT,
                postedTime = "3h ago",
                location = "City Expo Center",
                date = "Oct 26 - Oct 28",
                time = "Various Shifts",
                applicantsCount = 0,
                requiredCount = 0,
                isQuotaReached = false
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(HomeBackgroundLight)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // Sticky Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = HomeBackgroundLight.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .shadow(
                        elevation = 2.dp,
                        shape = RoundedCornerShape(0.dp),
                        spotColor = Color.Black.copy(alpha = 0.05f)
                    )
                    .border(
                        width = 1.dp,
                        color = Color(0xFFF3F4F6).copy(alpha = 0.5f),
                        shape = RoundedCornerShape(0.dp)
                    )
            ) {
                Column {
                    // Top bar with logo and notification
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 24.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Logo
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(
                                        color = HomePrimary,
                                        shape = RoundedCornerShape(8.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "⚡",
                                    fontSize = 20.sp
                                )
                            }
                            Text(
                                text = "Promotr",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF181511)
                            )
                        }

                        // Notification button
                        Box {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = White,
                                        shape = CircleShape
                                    )
                                    .shadow(
                                        elevation = 1.dp,
                                        shape = CircleShape,
                                        spotColor = Color.Black.copy(alpha = 0.05f)
                                    )
                                    .clickable(onClick = onNotificationsClick),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = "Notifications",
                                    tint = Color(0xFF374151),
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            // Notification indicator
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(8.dp)
                                    .background(
                                        color = Color(0xFFEF4444),
                                        shape = CircleShape
                                    )
                                    .border(
                                        width = 1.5.dp,
                                        color = White,
                                        shape = CircleShape
                                    )
                            )
                        }
                    }

                    // Greeting
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Hello, Organizer 👋",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF111827)
                        )
                        Text(
                            text = "Here's what's happening with your events.",
                            fontSize = 14.sp,
                            color = Color(0xFF6B7280),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }

            // Main Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 16.dp,
                    top = 24.dp,
                    end = 16.dp,
                    bottom = 100.dp // Add bottom padding to avoid bottom nav overlap
                ),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // "Need more staff?" Card
                item {
                    NeedMoreStaffCard(
                        onPostNewJob = onPostNewJob
                    )
                }

                // Active Job Posts Section
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Active Job Posts",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF111827)
                        )
                        Text(
                            text = "View All",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = HomePrimary,
                            modifier = Modifier.clickable(onClick = onViewAllJobs)
                        )
                    }
                }

                // Job Post Cards
                items(jobPosts) { jobPost ->
                    OrganizerJobPostCard(
                        jobPost = jobPost,
                        onReviewApplicants = { onReviewApplicants(jobPost.id) },
                        onManageCrew = { onManageCrew(jobPost.id) },
                        onEditDraft = { onEditDraft(jobPost.id) },
                        onPublishNow = { onPublishNow(jobPost.id) },
                        onMoreOptions = { /* Handle more options */ }
                    )
                }
            }
        }

        // Bottom Navigation
        OrganizerBottomNavigation(
            currentItem = currentNavItem,
            onItemClick = { item ->
                currentNavItem = item
                when (item) {
                    OrganizerBottomNavItem.EARNINGS -> onNavigateToEarnings()
                    OrganizerBottomNavItem.PROFILE -> onNavigateToProfile()
                    OrganizerBottomNavItem.HOME -> { /* Already on home */ }
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun NeedMoreStaffCard(
    onPostNewJob: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = White,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFF3F4F6).copy(alpha = 0.5f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = HomePrimary.copy(alpha = 0.1f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AddCircle,
                    contentDescription = "Add staff",
                    tint = HomePrimary,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Text
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Need more staff?",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111827)
                )
                Text(
                    text = "Create a new job posting to find the best crew.",
                    fontSize = 14.sp,
                    color = Color(0xFF6B7280),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Post New Job Button
            Button(
                onClick = onPostNewJob,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HomePrimary,
                    contentColor = White
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 4.dp
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PostAdd,
                        contentDescription = "Post new job",
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "Post New Job",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
