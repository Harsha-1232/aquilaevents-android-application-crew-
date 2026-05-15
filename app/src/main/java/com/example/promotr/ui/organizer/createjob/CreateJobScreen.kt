package com.example.promotr.ui.organizer.createjob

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun CreateJobScreen(
    onBack: () -> Unit = {},
    onPublishJob: () -> Unit = {}
) {
    var jobTitle by remember { mutableStateOf("") }
    var jobCategory by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("Aug 24, 9:00 AM") }
    var endTime by remember { mutableStateOf("Aug 24, 5:00 PM") }
    var duration by remember { mutableStateOf("8 hours") }
    var payment by remember { mutableStateOf("") }
    var maxCrew by remember { mutableIntStateOf(5) }
    var dressCode by remember { mutableStateOf("") }
    var additionalInfo by remember { mutableStateOf("") }
    var selectedSkills by remember { mutableStateOf(listOf("Hospitality", "English")) }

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
                    Text(
                        text = "Create Job",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C140D),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                    Spacer(modifier = Modifier.width(80.dp)) // Spacer for centering
                }
            }

            // Form Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Basic Info Section
                FormSection(
                    title = "BASIC INFO"
                ) {
                    FormField(
                        label = "Job Title",
                        value = jobTitle,
                        onValueChange = { jobTitle = it },
                        placeholder = "e.g. VIP Usher"
                    )
                    CategoryField(
                        label = "Job Category",
                        value = jobCategory,
                        onValueChange = { jobCategory = it },
                        placeholder = "Select"
                    )
                }

                // Location & Time Section
                FormSection(
                    title = "LOCATION & TIME"
                ) {
                    // Map Preview
                    MapPreview(
                        onSetLocation = { /* Handle set location */ }
                    )
                    FormField(
                        label = "Address",
                        value = address,
                        onValueChange = { address = it },
                        placeholder = "Venue or Street Address"
                    )
                    TimeField(
                        label = "Starts",
                        value = startTime,
                        isSelected = true,
                        onClick = { /* Handle time picker */ }
                    )
                    TimeField(
                        label = "Ends",
                        value = endTime,
                        isSelected = false,
                        onClick = { /* Handle time picker */ }
                    )
                    ReadOnlyField(
                        label = "Duration",
                        value = duration
                    )
                }

                // Staffing Details Section
                FormSection(
                    title = "STAFFING DETAILS"
                ) {
                    PaymentField(
                        value = payment,
                        onValueChange = { payment = it },
                        placeholder = "0.00"
                    )
                    CrewStepper(
                        label = "Max Crew Needed",
                        value = maxCrew,
                        onValueChange = { maxCrew = it }
                    )
                }

                // Requirements Section
                FormSection(
                    title = "REQUIREMENTS"
                ) {
                    FormField(
                        label = "Dress Code",
                        value = dressCode,
                        onValueChange = { dressCode = it },
                        placeholder = "e.g. All Black"
                    )
                    SkillsField(
                        selectedSkills = selectedSkills,
                        onRemoveSkill = { skill ->
                            selectedSkills = selectedSkills.filter { it != skill }
                        },
                        onAddSkill = { /* Handle add skill dialog */ }
                    )
                }

                // Additional Info Section
                FormSection(
                    title = "ADDITIONAL INFO"
                ) {
                    AdditionalInfoField(
                        value = additionalInfo,
                        onValueChange = { additionalInfo = it },
                        placeholder = "Add specific instructions, meeting points, or notes for the crew..."
                    )
                }

                // Bottom spacing for fixed button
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
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Button(
                onClick = onPublishJob,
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
                        text = "Publish Job",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Publish",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            // Safe area padding
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun FormSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF6B7280),
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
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
        ) {
            Column {
                content()
            }
        }
    }
}

@Composable
private fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 17.sp,
                color = Color(0xFF1C140D),
                modifier = Modifier.width(100.dp)
            )
            TextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = {
                    Text(
                        text = placeholder,
                        fontSize = 17.sp,
                        color = Color(0xFF9CA3AF)
                    )
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                ),
                textStyle = androidx.compose.ui.text.TextStyle(
                    fontSize = 17.sp,
                    color = Color(0xFF1C140D),
                    textAlign = androidx.compose.ui.text.style.TextAlign.End
                ),
                singleLine = true
            )
        }
    }
}

@Composable
private fun CategoryField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(0.dp)
            )
            .clickable { /* Handle category selection */ }
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 17.sp,
                color = Color(0xFF1C140D)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (value.isEmpty()) placeholder else value,
                    fontSize = 17.sp,
                    color = if (value.isEmpty()) Color(0xFF9CA3AF) else Color(0xFF1C140D)
                )
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Select",
                    tint = Color(0xFF9CA3AF),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun MapPreview(
    onSetLocation: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(176.dp)
            .background(
                color = Color(0xFFF3F4F6),
                shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
            )
    ) {
        // Map placeholder - in real app, use Google Maps or similar
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE5E7EB)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Map",
                tint = HomePrimary,
                modifier = Modifier.size(48.dp)
            )
        }
        // Set Location Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .background(
                    color = White.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable(onClick = onSetLocation)
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = "Set Location",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1C140D)
            )
        }
    }
}

@Composable
private fun TimeField(
    label: String,
    value: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(0.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 17.sp,
                color = Color(0xFF1C140D)
            )
            Box(
                modifier = Modifier
                    .background(
                        color = if (isSelected) HomePrimary.copy(alpha = 0.1f) else Color.Transparent,
                        shape = RoundedCornerShape(6.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = value,
                    fontSize = 17.sp,
                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                    color = if (isSelected) HomePrimary else Color(0xFF1C140D)
                )
            }
        }
    }
}

@Composable
private fun ReadOnlyField(
    label: String,
    value: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 17.sp,
                color = Color(0xFF1C140D)
            )
            Text(
                text = value,
                fontSize = 17.sp,
                color = Color(0xFF6B7280)
            )
        }
    }
}

@Composable
private fun PaymentField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Payment / Incentive",
                fontSize = 17.sp,
                color = Color(0xFF1C140D),
                modifier = Modifier.weight(1f)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.width(160.dp)
            ) {
                Text(
                    text = "$",
                    fontSize = 17.sp,
                    color = Color(0xFF9CA3AF)
                )
                TextField(
                    value = value,
                    onValueChange = onValueChange,
                    placeholder = {
                        Text(
                            text = placeholder,
                            fontSize = 17.sp,
                            color = Color(0xFF9CA3AF)
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .width(80.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 17.sp,
                        color = Color(0xFF1C140D),
                        textAlign = androidx.compose.ui.text.style.TextAlign.End
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
                Text(
                    text = "/hr",
                    fontSize = 17.sp,
                    color = Color(0xFF9CA3AF)
                )
            }
        }
    }
}

@Composable
private fun CrewStepper(
    label: String,
    value: Int,
    onValueChange: (Int) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 17.sp,
                color = Color(0xFF1C140D)
            )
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
                        .clickable { if (value > 1) onValueChange(value - 1) }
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

@Composable
private fun SkillsField(
    selectedSkills: List<String>,
    onRemoveSkill: (String) -> Unit,
    onAddSkill: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Required Skills",
            fontSize = 17.sp,
            color = Color(0xFF1C140D)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            selectedSkills.forEach { skill ->
                SkillTag(
                    text = skill,
                    onRemove = { onRemoveSkill(skill) }
                )
            }
            Box(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = Color(0xFFD1D5DB),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .clickable(onClick = onAddSkill)
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add skill",
                        tint = Color(0xFF6B7280),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Add Skill",
                        fontSize = 15.sp,
                        color = Color(0xFF6B7280)
                    )
                }
            }
        }
    }
}

@Composable
private fun SkillTag(
    text: String,
    onRemove: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                color = HomePrimary,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .shadow(
                elevation = 1.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = HomePrimary.copy(alpha = 0.3f)
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = text,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = White
            )
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clickable(onClick = onRemove),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Remove",
                    tint = White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun AdditionalInfoField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    fontSize = 17.sp,
                    color = Color(0xFF9CA3AF)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 17.sp,
                color = Color(0xFF1C140D),
                lineHeight = 24.sp
            ),
            maxLines = 5
        )
    }
}
