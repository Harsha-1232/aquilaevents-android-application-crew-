package com.example.promotr.ui.organizer.eventday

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
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.models.CrewCheckInStatus
import com.example.promotr.ui.models.EventDayCrew
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun EventDayAttendanceScreen(
    eventTitle: String = "Main Stage Security",
    eventDate: String = "Saturday, Oct 14",
    eventLocation: String = "Central Park • Gate A",
    eventTime: String = "12:00 PM - 8:00 PM",
    checkedInCount: Int = 12,
    totalCrewCount: Int = 15,
    onBack: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    onMarkEventStarted: () -> Unit = {},
    onCloseAttendance: () -> Unit = {},
    onCheckInCrew: (String) -> Unit = {},
    onCallCrew: (String) -> Unit = {},
    onReplaceCrew: (String) -> Unit = {},
    onApproveSelfie: (String) -> Unit = {}
) {
    // Mock crew data
    val crewMembers = listOf(
        EventDayCrew(
            id = "1",
            name = "Sarah Jenkins",
            profileImageUrl = "https://i.pravatar.cc/150?img=1",
            checkInTime = "11:45 AM",
            status = CrewCheckInStatus.VERIFIED,
            isVerified = true,
            isCheckedIn = true
        ),
        EventDayCrew(
            id = "2",
            name = "Michael Chen",
            profileImageUrl = "https://i.pravatar.cc/150?img=2",
            checkInTime = "11:50 AM",
            status = CrewCheckInStatus.VERIFIED,
            isVerified = true,
            isCheckedIn = true
        ),
        EventDayCrew(
            id = "3",
            name = "Jessica Davis",
            profileImageUrl = "https://i.pravatar.cc/150?img=3",
            checkInTime = null,
            status = CrewCheckInStatus.PENDING,
            isVerified = false,
            isCheckedIn = false,
            isLate = true
        ),
        EventDayCrew(
            id = "4",
            name = "Alex Johnson",
            profileImageUrl = "https://i.pravatar.cc/150?img=4",
            checkInTime = null,
            status = CrewCheckInStatus.APPROVE_SELFIE,
            isVerified = false,
            isCheckedIn = false,
            requiresSelfieApproval = true
        ),
        EventDayCrew(
            id = "5",
            name = "David Kim",
            profileImageUrl = null,
            checkInTime = null,
            status = CrewCheckInStatus.NOT_CHECKED_IN,
            isVerified = false,
            isCheckedIn = false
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
                        color = HomeBackgroundLight.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = Color(0xFFE5E7EB).copy(alpha = 0.5f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable(onClick = onBack)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ChevronLeft,
                                contentDescription = "Back",
                                tint = Color(0xFF1C140D),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clickable(onClick = onMenuClick),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Menu",
                                tint = Color(0xFF1C140D),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                    Text(
                        text = "Event Day",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C140D)
                    )
                    Text(
                        text = eventDate,
                        fontSize = 15.sp,
                        color = Color(0xFF92400E)
                    )
                }
            }

            // Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 20.dp,
                    top = 20.dp,
                    end = 20.dp,
                    bottom = 120.dp
                ),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Live Now Card
                item {
                    LiveNowCard(
                        eventTitle = eventTitle,
                        eventLocation = eventLocation,
                        eventTime = eventTime
                    )
                }

                // Attendance Section
                item {
                    AttendanceSection(
                        checkedInCount = checkedInCount,
                        totalCrewCount = totalCrewCount
                    )
                }

                // Crew Checklist Section
                item {
                    Text(
                        text = "Crew Checklist",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C140D)
                    )
                }

                // Crew Members
                items(crewMembers) { crew ->
                    EventDayCrewCard(
                        crew = crew,
                        onCheckIn = { onCheckInCrew(crew.id) },
                        onCall = { onCallCrew(crew.id) },
                        onReplace = { onReplaceCrew(crew.id) },
                        onApproveSelfie = { onApproveSelfie(crew.id) },
                        onMoreOptions = { /* Handle more options */ }
                    )
                }
            }
        }

        // Fixed Bottom Buttons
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
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onMarkEventStarted,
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
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Start",
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Mark Event Started",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text(
                    text = "Close Attendance",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1C140D),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onCloseAttendance)
                        .padding(vertical = 8.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun LiveNowCard(
    eventTitle: String,
    eventLocation: String,
    eventTime: String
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
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Live Now Badge
                Box(
                    modifier = Modifier
                        .background(
                            color = HomePrimary,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Live Now",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = White,
                        letterSpacing = 0.3.sp
                    )
                }
                Text(
                    text = eventTitle,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C140D)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        tint = Color(0xFF92400E),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = eventLocation,
                        fontSize = 14.sp,
                        color = Color(0xFF92400E)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Time",
                        tint = Color(0xFF92400E),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = eventTime,
                        fontSize = 14.sp,
                        color = Color(0xFF92400E)
                    )
                }
            }
            // Map Thumbnail
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        color = Color(0xFF10B981).copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    )
            ) {
                // Map placeholder
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Map",
                    tint = Color(0xFF10B981),
                    modifier = Modifier
                        .size(40.dp)
                        .align(Alignment.Center)
                )
            }
        }
    }
}

@Composable
private fun AttendanceSection(
    checkedInCount: Int,
    totalCrewCount: Int
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Attendance",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1C140D)
            )
            Text(
                text = "$checkedInCount/$totalCrewCount Checked In",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = HomePrimary
            )
        }
        val progress = checkedInCount.toFloat() / totalCrewCount.toFloat()
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = HomePrimary,
            trackColor = Color(0xFFE5E7EB)
        )
    }
}
