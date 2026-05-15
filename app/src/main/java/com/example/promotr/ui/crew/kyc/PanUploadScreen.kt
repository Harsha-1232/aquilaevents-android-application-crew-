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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.promotr.ui.components.FileUploadCard
import com.example.promotr.ui.components.ProgressBar
import com.example.promotr.ui.theme.*

@Composable
fun PanUploadScreen(
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var frontImageUri by remember { mutableStateOf<Uri?>(null) }
    var backImageUri by remember { mutableStateOf<Uri?>(null) }
    var isButtonPressed by remember { mutableStateOf(false) }

    val frontImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> uri?.let { frontImageUri = it } }

    val backImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> uri?.let { backImageUri = it } }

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

                // Headline
                Text(
                    text = "KYC",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey
                )
                Text(
                    text = "Step 2 \u2013 PAN Upload",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MediumGrey
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Progress Bar
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("KYC is 50% complete", fontSize = 14.sp, color = MediumGrey)
                        Text("2/4", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BrandOrange)
                    }
                    ProgressBar(progress = 0.5f, progressColor = BrandOrange, height = 8.dp)
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Please upload clear photos of your PAN card.",
                    fontSize = 16.sp,
                    color = Color(0xFF9C7349),
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Upload Cards inside a white container as seen in Photo 4
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White, RoundedCornerShape(24.dp))
                        .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(24.dp))
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                        KycUploadSection(
                            title = "PAN Card Front",
                            subtitle = "Supports JPG, PNG",
                            icon = Icons.Default.AddAPhoto,
                            imageUri = frontImageUri,
                            onClick = { frontImageLauncher.launch("image/*") }
                        )
                        
                        KycUploadSection(
                            title = "PAN Card Back",
                            subtitle = "Supports JPG, PNG",
                            icon = Icons.Default.AddAPhoto,
                            imageUri = backImageUri,
                            onClick = { backImageLauncher.launch("image/*") }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Info Box
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF0F7FF), RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = Color(0xFF3B82F6),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Ensure your name and PAN number are clearly visible. Blurry images may lead to rejection.",
                        fontSize = 13.sp,
                        color = Color(0xFF1E40AF),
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
                onClick = { isButtonPressed = true; onNext() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(buttonScale),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Next", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
private fun KycUploadSection(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    imageUri: Uri?,
    onClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGrey)
        if (imageUri == null) {
            FileUploadCard(
                title = "Tap to upload side",
                subtitle = subtitle,
                icon = icon,
                onClick = onClick,
                aspectRatio = 1.6f
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.6f)
                    .clip(RoundedCornerShape(18.dp))
                    .background(White)
                    .border(2.dp, BrandOrange, RoundedCornerShape(18.dp))
                    .clickable(onClick = onClick)
            ) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .background(SuccessGreen, RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Uploaded", color = White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
