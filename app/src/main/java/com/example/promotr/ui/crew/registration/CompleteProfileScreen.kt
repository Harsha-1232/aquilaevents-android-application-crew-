package com.example.promotr.ui.crew.registration

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.BackgroundLight
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.DarkGrey
import com.example.promotr.ui.theme.MediumGrey
import com.example.promotr.ui.theme.White

@Composable
fun CompleteProfileScreen(
    onClose: () -> Unit,
    onStart: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        // Close Button
        IconButton(
            onClick = onClose,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
                .background(Color(0xFFF3F4F6), CircleShape)
                .size(36.dp)
        ) {
            Icon(Icons.Default.Close, contentDescription = "Close", tint = MediumGrey, modifier = Modifier.size(18.dp))
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Graphic Area
            Box(
                modifier = Modifier
                    .size(240.dp)
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                // Illustration Card
                Box(
                    modifier = Modifier
                        .size(160.dp, 200.dp)
                        .shadow(16.dp, RoundedCornerShape(32.dp), spotColor = Color.Black.copy(alpha = 0.05f), ambientColor = Color.Black.copy(alpha = 0.05f))
                        .background(Color.White, RoundedCornerShape(32.dp))
                        .padding(24.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Profile Avatar
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(Color(0xFFF3F4F6), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = Color(0xFFD1D5DB),
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        
                        // Lines
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(modifier = Modifier.size(90.dp, 6.dp).background(Color(0xFFF3F4F6), RoundedCornerShape(3.dp)))
                            Box(modifier = Modifier.size(70.dp, 6.dp).background(Color(0xFFF3F4F6), RoundedCornerShape(3.dp)))
                        }
                        
                        // Checkbox line
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
                            Box(modifier = Modifier.size(12.dp).background(Color(0xFFFFF7ED), CircleShape), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Check, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(8.dp))
                            }
                            Box(modifier = Modifier.size(50.dp, 6.dp).background(Color(0xFFFFF7ED), RoundedCornerShape(3.dp)))
                        }
                        // Another line below
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(modifier = Modifier.size(12.dp).background(Color(0xFFF3F4F6), CircleShape))
                            Box(modifier = Modifier.size(50.dp, 6.dp).background(Color(0xFFF3F4F6), RoundedCornerShape(3.dp)))
                        }
                    }
                }
                
                // Floating Action Badge
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-8).dp, y = (-8).dp)
                        .size(80.dp)
                        .shadow(16.dp, CircleShape, spotColor = BrandOrange.copy(alpha = 0.4f), ambientColor = BrandOrange.copy(alpha = 0.2f))
                        .background(BrandOrange, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AssignmentTurnedIn,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Text content
            Text(
                text = "Complete your profile",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkGrey,
                textAlign = TextAlign.Center,
                lineHeight = 38.sp
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "To start applying for jobs and unlock all features, you need to complete your basic information.",
                fontSize = 16.sp,
                color = MediumGrey,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(64.dp))

            // Let's Start Button
            Button(
                onClick = onStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .shadow(8.dp, RoundedCornerShape(32.dp)),
                shape = RoundedCornerShape(32.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Text(
                    text = "Let's Start",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
            }
        }
    }
}
