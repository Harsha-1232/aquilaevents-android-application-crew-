package com.example.promotr.ui.crew.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionRequiredScreen(
    onBack: () -> Unit,
    onSubmitResponse: (String) -> Unit
) {
    var responseText by remember { mutableStateOf("") }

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
                    Icon(Icons.Default.PriorityHigh, contentDescription = "Alert", tint = BrandOrange, modifier = Modifier.size(24.dp))
                }
                Text(
                    text = "Action Required",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey,
                    modifier = Modifier.align(Alignment.Center)
                )
                IconButton(onClick = { /* More */ }, modifier = Modifier.align(Alignment.CenterEnd)) {
                    Icon(Icons.Default.MoreHoriz, contentDescription = "More", tint = DarkGrey)
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // Job Reference Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                        .background(White, RoundedCornerShape(24.dp))
                        .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                ) {
                    Column {
                        // Image
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                                .background(Color(0xFFE5E7EB))
                        )
                        
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text("REFERENCE JOB", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BrandOrange, letterSpacing = 0.5.sp)
                            Text("Summer Gala 2023", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = DarkGrey)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Outlined.CalendarToday, contentDescription = null, tint = LightGrey, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Oct 12, 2023 \u2022 Downtown Plaza", fontSize = 14.sp, color = MediumGrey)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text("Complaint Details", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                
                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFFEF2F2), RoundedCornerShape(12.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccessTime, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("LATE ARRIVAL", color = Color(0xFFEF4444), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFF3F4F6), RoundedCornerShape(12.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = DarkGrey, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("CLIENT REPORT", color = DarkGrey, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Complaint Quote
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White, RoundedCornerShape(24.dp))
                        .border(1.dp, BrandOrange.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
                ) {
                    Row {
                        Box(modifier = Modifier.width(4.dp).fillMaxHeight().background(BrandOrange, RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp)))
                        Text(
                            text = "\"The crew arrived 30 mins late and didn't check in with the floor manager. This delayed our setup timeline significantly.\"",
                            modifier = Modifier.padding(24.dp),
                            fontSize = 16.sp,
                            color = DarkGrey,
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            lineHeight = 24.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text("Your Response", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
                
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = responseText,
                    onValueChange = { responseText = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    placeholder = { Text("Provide a professional explanation or apology regarding this issue...", color = LightGrey) },
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrandOrange,
                        unfocusedBorderColor = Color(0xFFF3F4F6),
                        focusedContainerColor = White,
                        unfocusedContainerColor = White
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = LightGrey, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Responding honestly helps maintain your Verified Crew status and overall rating.",
                        fontSize = 13.sp,
                        color = MediumGrey,
                        lineHeight = 18.sp
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = { onSubmitResponse(responseText) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(30.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Submit Response", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(20.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
