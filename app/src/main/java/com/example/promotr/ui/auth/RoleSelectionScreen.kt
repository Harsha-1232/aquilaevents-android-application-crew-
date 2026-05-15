package com.example.promotr.ui.auth

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Groups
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.R
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.DarkGrey
import com.example.promotr.ui.theme.MediumGrey
import com.example.promotr.ui.theme.RoleBackgroundLight
import com.example.promotr.ui.theme.White

enum class UserRole {
    ORGANIZER,
    CREW,
    HOST
}

@Composable
fun RoleSelectionScreen(
    onContinue: (UserRole) -> Unit,
    onLogin: () -> Unit
) {
    var selectedRole by remember { mutableStateOf(UserRole.ORGANIZER) }
    var isButtonPressed by remember { mutableStateOf(false) }

    val buttonScale by animateFloatAsState(
        targetValue = if (isButtonPressed) 0.98f else 1f,
        animationSpec = tween(durationMillis = 100),
        label = "role_continue_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RoleBackgroundLight)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(34.dp))

            Text(
                text = "Choose your role",
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF070E22),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Select how you want to use the platform.",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF66748D),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(36.dp))

            RoleCard(
                title = "Event Organizer",
                description = "I manage events, coordinate schedules, and oversee staff operations.",
                imageRes = R.drawable.role_organizer,
                icon = Icons.Default.BusinessCenter,
                iconTint = BrandOrange,
                selected = selectedRole == UserRole.ORGANIZER,
                onClick = { selectedRole = UserRole.ORGANIZER }
            )

            Spacer(modifier = Modifier.height(20.dp))

            RoleCard(
                title = "Event Crew",
                description = "I work at events, need to check my shifts, and communicate with the team.",
                imageRes = R.drawable.role_crew,
                icon = Icons.Default.Badge,
                iconTint = Color(0xFF556179),
                selected = selectedRole == UserRole.CREW,
                onClick = { selectedRole = UserRole.CREW }
            )

            Spacer(modifier = Modifier.height(20.dp))

            RoleCard(
                title = "Host an Event",
                description = "I want to hire verified crew members to manage my upcoming event.",
                imageRes = R.drawable.role_host,
                icon = Icons.Default.Groups,
                iconTint = Color(0xFF556179),
                selected = selectedRole == UserRole.HOST,
                onClick = { selectedRole = UserRole.HOST }
            )

            Spacer(modifier = Modifier.height(120.dp))
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(RoleBackgroundLight.copy(alpha = 0.97f))
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Button(
                onClick = {
                    isButtonPressed = true
                    onContinue(selectedRole)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .scale(buttonScale)
                    .shadow(10.dp, RoundedCornerShape(16.dp), spotColor = BrandOrange.copy(alpha = 0.22f)),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrandOrange,
                    contentColor = White
                ),
                contentPadding = PaddingValues(horizontal = 18.dp)
            ) {
                Text(
                    text = "Continue",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(12.dp))
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
private fun RoleCard(
    title: String,
    description: String,
    imageRes: Int,
    icon: ImageVector,
    iconTint: Color,
    selected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (selected) BrandOrange else Color(0xFFE3E7EE)
    val borderWidth = if (selected) 2.dp else 1.dp

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.06f))
            .clip(RoundedCornerShape(24.dp))
            .background(White)
            .border(borderWidth, borderColor, RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(138.dp)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.06f)
                            )
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(14.dp)
                    .size(36.dp)
                    .background(
                        if (selected) BrandOrange else Color.Black.copy(alpha = 0.16f),
                        CircleShape
                    )
                    .border(
                        width = 2.dp,
                        color = if (selected) BrandOrange else White.copy(alpha = 0.82f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (selected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = White,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 22.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(if (selected) Color(0xFFFFEDD6) else Color(0xFFEFF3F8), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Text(
                    text = description,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = MediumGrey,
                    lineHeight = 21.sp
                )
            }
        }
    }
}
