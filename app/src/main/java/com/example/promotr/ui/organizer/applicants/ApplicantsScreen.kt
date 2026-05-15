package com.example.promotr.ui.organizer.applicants

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.models.Applicant
import com.example.promotr.ui.models.ApplicantFilter
import com.example.promotr.ui.models.ApplicantStatus
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun ApplicantsScreen(
    jobTitle: String = "Brand Ambassador - Tech Expo",
    jobDate: String = "Oct 24, 2023 • 09:00 AM",
    jobLocation: String = "Convention Center, Hall B",
    jobId: String = "#84920",
    applicantsCount: Int = 12,
    onBack: () -> Unit = {},
    onFilterClick: () -> Unit = {},
    onViewJobDetails: () -> Unit = {},
    onAcceptApplicant: (String) -> Unit = {},
    onRejectApplicant: (String) -> Unit = {},
    onConfirmSelectedCrew: () -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf(ApplicantFilter.ALL) }

    // Mock applicants data
    val applicants = remember {
        listOf(
            Applicant(
                id = "1",
                name = "Sarah Jenkins",
                profileImageUrl = "https://i.pravatar.cc/150?img=1",
                rating = 4.9,
                jobsCompleted = 24,
                distance = "2.4 km",
                isKycVerified = true,
                hasWorkedWithYou = true,
                completionRate = 98,
                status = ApplicantStatus.VERIFIED
            ),
            Applicant(
                id = "2",
                name = "Michael Chen",
                profileImageUrl = "https://i.pravatar.cc/150?img=2",
                rating = 4.5,
                jobsCompleted = 10,
                distance = "5.1 km",
                isKycVerified = true,
                hasWorkedWithYou = false,
                completionRate = 100,
                status = ApplicantStatus.VERIFIED,
                isSelected = true
            ),
            Applicant(
                id = "3",
                name = "Jessica Lee",
                profileImageUrl = "https://i.pravatar.cc/150?img=3",
                rating = 0.0,
                jobsCompleted = 0,
                distance = "8.0 km",
                isKycVerified = false,
                hasWorkedWithYou = false,
                completionRate = 0,
                status = ApplicantStatus.PENDING_KYC,
                isProfileComplete = false
            ),
            Applicant(
                id = "4",
                name = "David Kim",
                profileImageUrl = "https://i.pravatar.cc/150?img=4",
                rating = 5.0,
                jobsCompleted = 42,
                distance = "1.1 km",
                isKycVerified = true,
                hasWorkedWithYou = true,
                completionRate = 100,
                status = ApplicantStatus.VERIFIED
            )
        )
    }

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
                        color = HomeBackgroundLight.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 48.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Applicants",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C140D)
                    )
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = Color.Black.copy(alpha = 0.05f),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable(onClick = onFilterClick),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Filter",
                            tint = Color(0xFF1C140D),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            // Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp,
                    bottom = 100.dp
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Job Summary Card
                item {
                    JobSummaryCard(
                        jobTitle = jobTitle,
                        jobDate = jobDate,
                        jobLocation = jobLocation,
                        jobId = jobId,
                        applicantsCount = applicantsCount,
                        onViewJobDetails = onViewJobDetails
                    )
                }

                // Filter Tabs
                item {
                    FilterTabs(
                        selectedFilter = selectedFilter,
                        onFilterSelected = { selectedFilter = it }
                    )
                }

                // Applicant Cards
                items(applicants) { applicant ->
                    ApplicantCard(
                        applicant = applicant,
                        onAccept = { onAcceptApplicant(applicant.id) },
                        onReject = { onRejectApplicant(applicant.id) }
                    )
                }
            }
        }

        // Fixed Bottom Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    color = HomeBackgroundLight.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(0.dp)
                )
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Button(
                onClick = onConfirmSelectedCrew,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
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
                    Text(
                        text = "Confirm Selected Crew",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .background(
                                color = White.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        val selectedCount = applicants.count { it.isSelected }
                        val requiredCount = 5
                        Text(
                            text = "$selectedCount/$requiredCount",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun JobSummaryCard(
    jobTitle: String,
    jobDate: String,
    jobLocation: String,
    jobId: String,
    applicantsCount: Int,
    onViewJobDetails: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = Color.Black.copy(alpha = 0.04f)
            )
            .background(
                color = White,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = Color.Black.copy(alpha = 0.05f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = jobTitle,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF111827)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = "Date",
                            tint = Color(0xFF6B7280),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = jobDate,
                            fontSize = 14.sp,
                            color = Color(0xFF6B7280)
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = Color(0xFF6B7280),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = jobLocation,
                            fontSize = 14.sp,
                            color = Color(0xFF6B7280)
                        )
                    }
                }
                // Applicants Count Badge
                Box(
                    modifier = Modifier
                        .background(
                            color = HomePrimary.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "$applicantsCount",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = HomePrimary
                        )
                        Text(
                            text = "APPLICANTS",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = HomePrimary.copy(alpha = 0.8f),
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }

            // Divider
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color(0xFFF3F4F6))
            )

            // Job ID and View Details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Job ID: $jobId",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF9CA3AF)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.clickable(onClick = onViewJobDetails)
                ) {
                    Text(
                        text = "View Job Details",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = HomePrimary
                    )
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "View details",
                        tint = HomePrimary,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FilterTabs(
    selectedFilter: ApplicantFilter,
    onFilterSelected: (ApplicantFilter) -> Unit
) {
    val filters = listOf(
        ApplicantFilter.ALL to "All",
        ApplicantFilter.VERIFIED_ONLY to "Verified only",
        ApplicantFilter.HIGH_RATING to "High rating",
        ApplicantFilter.WORKED_WITH_ME to "Worked with me"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        filters.forEach { (filter, label) ->
            FilterTab(
                text = label,
                isSelected = selectedFilter == filter,
                onClick = { onFilterSelected(filter) }
            )
        }
    }
}

@Composable
private fun FilterTab(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                color = if (isSelected) Color(0xFF1C140D) else White,
                shape = RoundedCornerShape(18.dp)
            )
            .then(
                if (!isSelected) {
                    Modifier.border(
                        width = 1.dp,
                        color = Color.Black.copy(alpha = 0.05f),
                        shape = RoundedCornerShape(18.dp)
                    )
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) White else Color(0xFF374151)
        )
    }
}
