package com.example.promotr.ui.crew.registration

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.components.ProgressBar
import com.example.promotr.ui.theme.BackgroundLight
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.DarkGrey
import com.example.promotr.ui.theme.MediumGrey
import com.example.promotr.ui.theme.White
import com.example.promotr.ui.theme.BorderColor
import com.example.promotr.ui.theme.LightGrey

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExperienceScreen(
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var selectedRoles by remember { mutableStateOf(listOf("Promoter", "Event Management")) }
    var selectedExperience by remember { mutableStateOf<String?>(null) }
    var selectedSkills by remember { mutableStateOf(setOf("Brand Ambassador", "Sales")) }
    var isButtonPressed by remember { mutableStateOf(false) }

    val buttonScale by animateFloatAsState(
        targetValue = if (isButtonPressed) 0.98f else 1f,
        animationSpec = tween(100),
        label = "button_scale"
    )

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
                Icon(
                    imageVector = Icons.Default.ChevronLeft,
                    contentDescription = "Back",
                    tint = BrandOrange,
                    modifier = Modifier
                        .size(32.dp)
                        .align(Alignment.CenterStart)
                        .clickable(onClick = onBack)
                )
                Text(
                    text = "Promoter",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center),
                    textAlign = TextAlign.Center
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Progress Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "STEP 2 OF 3",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MediumGrey,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Almost done!",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandOrange
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                ProgressBar(progress = 0.66f, progressColor = BrandOrange, height = 8.dp)

                Spacer(modifier = Modifier.height(32.dp))

                // Title Section
                Text(
                    text = "Experience & Skills",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Tell us about your background so we can match you with the right events.",
                    fontSize = 16.sp,
                    color = MediumGrey,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Job Roles
                RegistrationFormField(label = "Preferred Job Roles") {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
                            .background(White, RoundedCornerShape(16.dp))
                            .padding(12.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                selectedRoles.forEach { role ->
                                    RoleChip(role) { selectedRoles = selectedRoles - role }
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Search, contentDescription = null, tint = LightGrey, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Search or add custom role...", color = LightGrey, fontSize = 14.sp)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Suggestions
                Text("SUGGESTIONS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MediumGrey)
                Spacer(modifier = Modifier.height(12.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("DJ", "Volunteer", "Hospitality", "Host & Hostess", "Stagecoach").forEach { role ->
                        SuggestionChip(role) { if (!selectedRoles.contains(role)) selectedRoles = selectedRoles + role }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Experience Dropdown
                RegistrationFormField(label = "Years of Experience") {
                    var expanded by remember { mutableStateOf(false) }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
                            .background(White, RoundedCornerShape(16.dp))
                            .clickable { expanded = true }
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(selectedExperience ?: "Select experience level", color = if (selectedExperience == null) LightGrey else DarkGrey)
                            Icon(Icons.Default.ExpandMore, contentDescription = null, tint = MediumGrey)
                        }
                        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            listOf("0 - 1 years", "1 - 3 years", "3 - 5 years", "5+ years").forEach { exp ->
                                DropdownMenuItem(text = { Text(exp) }, onClick = { selectedExperience = exp; expanded = false })
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Top Skills
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Top Skills", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                    Text("See all", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BrandOrange, modifier = Modifier.clickable { })
                }
                Spacer(modifier = Modifier.height(16.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    listOf("Brand Ambassador", "Sales", "Event Logistics", "Ticket Scanning").forEach { skill ->
                        SkillSelectionChip(skill, selectedSkills.contains(skill)) {
                            selectedSkills = if (selectedSkills.contains(skill)) selectedSkills - skill else selectedSkills + skill
                        }
                    }
                }

                Spacer(modifier = Modifier.height(140.dp))
            }
        }

        // Bottom Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Button(
                onClick = { isButtonPressed = true; onNext() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Next Step", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
private fun RegistrationFormField(label: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        content()
    }
}

@Composable
private fun RoleChip(text: String, onRemove: () -> Unit) {
    Row(
        modifier = Modifier
            .background(BrandOrange, RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = text, color = White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.width(4.dp))
        Icon(Icons.Default.Close, contentDescription = null, tint = White, modifier = Modifier.size(16.dp).clickable { onRemove() })
    }
}

@Composable
private fun SuggestionChip(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .border(1.dp, BorderColor, RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text = text, color = MediumGrey, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SkillSelectionChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val bgColor = if (isSelected) BrandOrange.copy(alpha = 0.1f) else White
    val borderCol = if (isSelected) BrandOrange else BorderColor
    val textCol = if (isSelected) BrandOrange else DarkGrey

    Row(
        modifier = Modifier
            .background(bgColor, RoundedCornerShape(20.dp))
            .border(1.dp, borderCol, RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isSelected) {
            Text(text = text, color = textCol, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.width(6.dp))
            Icon(Icons.Default.Close, contentDescription = null, tint = textCol, modifier = Modifier.size(14.dp))
        } else {
            Icon(Icons.Default.Add, contentDescription = null, tint = LightGrey, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = text, color = textCol, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}
