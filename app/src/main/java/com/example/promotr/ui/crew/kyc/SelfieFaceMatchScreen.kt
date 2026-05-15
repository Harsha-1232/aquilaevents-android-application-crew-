package com.example.promotr.ui.crew.kyc

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.promotr.ui.components.ProgressBar
import com.example.promotr.ui.theme.*

@Composable
fun SelfieFaceMatchScreen(
    onBack: () -> Unit,
    onFinish: () -> Unit
) {
    var isConfirmed by remember { mutableStateOf(false) }
    var isButtonPressed by remember { mutableStateOf(false) }
    var selfieUri by remember { mutableStateOf<Uri?>(null) }
    var tempCameraUri by remember { mutableStateOf<Uri?>(null) }
    val context = androidx.compose.ui.platform.LocalContext.current

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            selfieUri = tempCameraUri
            isConfirmed = true
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            val uri = com.example.promotr.util.FileUtil.createImageUri(context)
            tempCameraUri = uri
            cameraLauncher.launch(uri)
        }
    }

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
                    tint = DarkGrey,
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

                // Progress Bar
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("KYC verification complete", fontSize = 14.sp, color = DarkGrey)
                        Text("100%", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
                    }
                    ProgressBar(progress = 1f, progressColor = BrandOrange, height = 8.dp)
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Headline
                Text(
                    text = "KYC",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Text(
                    text = "Step 4 \u2013 Selfie Face Match",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGrey
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = "Please position your face within the frame and take a photo to verify your identity.",
                    fontSize = 16.sp,
                    color = MediumGrey,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Camera Preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.85f)
                        .clip(RoundedCornerShape(32.dp))
                        .background(Color(0xFFE5E7EB)),
                    contentAlignment = Alignment.Center
                ) {
                    if (selfieUri == null) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFFBFC3C8))
                        )
                    } else {
                        AsyncImage(
                            model = selfieUri,
                            contentDescription = "Face match selfie preview",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    
                    // Outer radial glow
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.2f)),
                                    radius = 800f
                                )
                            )
                    )
                    
                    // Face Oval Frame
                    Box(
                        modifier = Modifier
                            .size(240.dp, 300.dp)
                            .border(2.dp, Color.White, CircleShape)
                            .padding(4.dp)
                            .border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Face,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = if (selfieUri == null) 0.55f else 0.0f),
                            modifier = Modifier.size(80.dp)
                        )
                    }
                    
                    // "Align face here" badge
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .offset(y = (-110).dp)
                            .background(Color.Black.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            if (selfieUri == null) "Align face here" else "Face captured",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    
                    // Shutter Button
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 24.dp)
                            .size(72.dp)
                            .border(4.dp, Color.White, CircleShape)
                            .padding(4.dp)
                            .background(Color.White, CircleShape)
                            .clickable {
                                permissionLauncher.launch(android.Manifest.permission.CAMERA)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(28.dp))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                AssistChip(
                    onClick = { permissionLauncher.launch(android.Manifest.permission.CAMERA) },
                    label = { Text("Open camera") },
                    leadingIcon = { Icon(Icons.Default.PhotoCamera, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    colors = AssistChipDefaults.assistChipColors(
                        labelColor = BrandOrange,
                        leadingIconContentColor = BrandOrange,
                        containerColor = Color(0xFFFFF7ED)
                    ),
                    border = AssistChipDefaults.assistChipBorder(
                        enabled = true,
                        borderColor = Color(0xFFFFD6A8)
                    ),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                if (selfieUri != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFE8F8EF), RoundedCornerShape(14.dp))
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Face preview ready for verification.", color = Color(0xFF087B31), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }


                Spacer(modifier = Modifier.height(32.dp))

                // Confirmation Checkbox
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White, RoundedCornerShape(16.dp))
                        .border(1.dp, if (isConfirmed) BrandOrange else Color(0xFFF3F4F6), RoundedCornerShape(16.dp))
                        .clickable { isConfirmed = !isConfirmed }
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isConfirmed,
                        onCheckedChange = { isConfirmed = it },
                        colors = CheckboxDefaults.colors(checkedColor = BrandOrange)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "I confirm that this photo is clear, accurate, and represents my true identity.",
                        fontSize = 13.sp,
                        color = DarkGrey,
                        lineHeight = 18.sp
                    )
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
                onClick = { isButtonPressed = true; onFinish() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                enabled = isConfirmed
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Finish Verification", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}
