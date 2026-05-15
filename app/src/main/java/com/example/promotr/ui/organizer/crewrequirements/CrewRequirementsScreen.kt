package com.example.promotr.ui.organizer.crewrequirements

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.promotr.ui.models.CrewType
import com.example.promotr.ui.models.displayName
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun CrewRequirementsScreen(
    onBack: () -> Unit = {},
    onNext: () -> Unit = {}
) {
    var selectedCrewTypes by remember { mutableStateOf(setOf(CrewType.EVENT_STAFF)) }
    var totalCrewRequired by remember { mutableIntStateOf(5) }
    var maleCrewCount by remember { mutableIntStateOf(2) }
    var femaleCrewCount by remember { mutableIntStateOf(3) }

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
                    .padding(horizontal = 8.dp, vertical = 12.dp)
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
                            tint = HomePrimary,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = "Organizer",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Medium,
                            color = HomePrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(80.dp)) // Spacer for centering
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                // Title and Description
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Crew Requirements",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C140D)
                    )
                    Text(
                        text = "Define the staffing needs for your event.",
                        fontSize = 15.sp,
                        color = Color(0xFF6B7280)
                    )
                }

                // Select Crew Type Section
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "SELECT CREW TYPE",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF6B7280),
                        letterSpacing = 0.5.sp
                    )
                    CrewTypeGrid(
                        selectedTypes = selectedCrewTypes,
                        onTypeSelected = { type ->
                            selectedCrewTypes = if (selectedCrewTypes.contains(type)) {
                                selectedCrewTypes - type
                            } else {
                                selectedCrewTypes + type
                            }
                        }
                    )
                }

                // Quantity Section
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "QUANTITY",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF6B7280),
                        letterSpacing = 0.5.sp
                    )
                    QuantityCard(
                        title = "Total crew required",
                        subtitle = "Total headcount for selected roles",
                        value = totalCrewRequired,
                        onValueChange = { totalCrewRequired = it }
                    )
                }

                // Demographics Section
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "DEMOGRAPHICS",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF6B7280),
                            letterSpacing = 0.5.sp
                        )
                        Box(
                            modifier = Modifier
                                .background(
                                    color = HomePrimary,
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "OPTIONAL",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = White,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                    QuantityCard(
                        title = "Male Crew",
                        subtitle = null,
                        value = maleCrewCount,
                        onValueChange = { 
                            val newValue = it.coerceIn(0, totalCrewRequired)
                            if (newValue + femaleCrewCount <= totalCrewRequired) {
                                maleCrewCount = newValue
                            }
                        }
                    )
                    QuantityCard(
                        title = "Female Crew",
                        subtitle = null,
                        value = femaleCrewCount,
                        onValueChange = { 
                            val newValue = it.coerceIn(0, totalCrewRequired)
                            if (newValue + maleCrewCount <= totalCrewRequired) {
                                femaleCrewCount = newValue
                            }
                        }
                    )
                    Text(
                        text = "You can customize gender requirement based on event needs. Total must match required count.",
                        fontSize = 12.sp,
                        color = Color(0xFF9CA3AF),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                // Bottom spacing
                Spacer(modifier = Modifier.height(100.dp))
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
                onClick = onNext,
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
                Text(
                    text = "Next",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun CrewTypeGrid(
    selectedTypes: Set<CrewType>,
    onTypeSelected: (CrewType) -> Unit
) {
    val crewTypes = listOf(
        CrewType.EVENT_STAFF,
        CrewType.DJ,
        CrewType.PROMOTER,
        CrewType.VOLUNTEER,
        CrewType.SECURITY
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // First row: Event Staff, DJ, Promoter
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            crewTypes.take(3).forEach { type ->
                CrewTypeButton(
                    type = type,
                    isSelected = selectedTypes.contains(type),
                    onClick = { onTypeSelected(type) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
        // Second row: Volunteer, Security
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            crewTypes.drop(3).forEach { type ->
                CrewTypeButton(
                    type = type,
                    isSelected = selectedTypes.contains(type),
                    onClick = { onTypeSelected(type) },
                    modifier = Modifier.weight(1f)
                )
            }
            // Empty space for alignment
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun CrewTypeButton(
    type: CrewType,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .background(
                color = if (isSelected) HomePrimary else White,
                shape = RoundedCornerShape(24.dp)
            )
            .then(
                if (!isSelected) {
                    Modifier.border(
                        width = 1.dp,
                        color = Color(0xFFE5E7EB),
                        shape = RoundedCornerShape(24.dp)
                    )
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = White,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = type.displayName(),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = if (isSelected) White else Color(0xFF374151)
            )
        }
    }
}

@Composable
private fun QuantityCard(
    title: String,
    subtitle: String?,
    value: Int,
    onValueChange: (Int) -> Unit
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
                color = Color.Black.copy(alpha = 0.05f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C140D)
                )
                subtitle?.let {
                    Text(
                        text = it,
                        fontSize = 13.sp,
                        color = Color(0xFF6B7280)
                    )
                }
            }
            // Stepper
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .background(
                        color = Color(0xFFF3F4F6),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            color = White,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable { if (value > 0) onValueChange(value - 1) }
                        .border(
                            width = 1.dp,
                            color = Color(0xFFE5E7EB),
                            shape = RoundedCornerShape(6.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Decrease",
                        tint = Color(0xFF1C140D),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = "$value",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1C140D),
                    modifier = Modifier.width(20.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            color = White,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable { onValueChange(value + 1) }
                        .border(
                            width = 1.dp,
                            color = Color(0xFFE5E7EB),
                            shape = RoundedCornerShape(6.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Increase",
                        tint = Color(0xFF1C140D),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
