package com.example.promotr.ui.crew.attendance

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.components.camera.CameraPreview
import com.example.promotr.ui.theme.BackgroundLight
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.DarkGrey
import com.example.promotr.ui.theme.MediumGrey
import com.example.promotr.ui.theme.White

@Composable
fun AttendanceSelfieScreen(
    onBack: () -> Unit,
    onTakeSelfie: () -> Unit
) {
    var hasCameraPermission by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            AttendanceSelfieHeader(onBack = onBack)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Spacer(modifier = Modifier.height(34.dp))

                Text(
                    text = "Verification Arrived",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey,
                    lineHeight = 42.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Click a selfie to confirm you are at the job location.",
                    fontSize = 18.sp,
                    color = MediumGrey,
                    lineHeight = 28.sp
                )

                Spacer(modifier = Modifier.height(26.dp))
                SelfieLocationPill()
                Spacer(modifier = Modifier.height(30.dp))

                CameraPlaceholder(
                    modifier = Modifier.fillMaxWidth(),
                    hasCameraPermission = hasCameraPermission,
                    onActivateCamera = { permissionLauncher.launch(android.Manifest.permission.CAMERA) }
                )

                Spacer(modifier = Modifier.height(30.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFF2E5), RoundedCornerShape(16.dp))
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.WbSunny, contentDescription = null, tint = BrandOrange, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Ensure your face is clearly visible.",
                        color = BrandOrange,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(112.dp))
            }
        }

        Button(
            onClick = {
                if (hasCameraPermission) {
                    onTakeSelfie()
                } else {
                    permissionLauncher.launch(android.Manifest.permission.CAMERA)
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .height(64.dp),
            shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
        ) {
            Icon(Icons.Default.AddAPhoto, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(14.dp))
            Text("Take Selfie", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun AttendanceSelfieHeader(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .background(White)
            .padding(horizontal = 16.dp)
    ) {
        IconButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart)) {
            Icon(Icons.Default.ChevronLeft, contentDescription = "Back", tint = DarkGrey, modifier = Modifier.size(38.dp))
        }
        Text(
            text = "Promoter",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = DarkGrey,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun SelfieLocationPill() {
    Row(
        modifier = Modifier
            .background(Color(0xFFDDFBE7), RoundedCornerShape(24.dp))
            .padding(horizontal = 18.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF16A34A), modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Downtown Convention Center",
            color = Color(0xFF087B31),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun CameraPlaceholder(
    modifier: Modifier = Modifier,
    hasCameraPermission: Boolean,
    onActivateCamera: () -> Unit
) {
    Box(
        modifier = modifier
            .aspectRatio(0.78f)
            .clip(RoundedCornerShape(34.dp))
            .background(Color(0xFFE9E9E9))
            .border(1.dp, Color(0xFFD9D9D9), RoundedCornerShape(34.dp)),
        contentAlignment = Alignment.Center
    ) {
        if (hasCameraPermission) {
            CameraPreview(
                modifier = Modifier.fillMaxSize(),
                cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.12f))
            )
        }

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRoundRect(
                color = Color(0xFFCFCFCF),
                size = size,
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12.dp.toPx(), 8.dp.toPx()))
                )
            )

            val inset = size.width * 0.1f
            val arcSize = size.width * 0.17f
            val stroke = 5.dp.toPx()
            val grey = Color(0xFF888888)
            val corners = listOf(
                Offset(inset, inset),
                Offset(size.width - inset - arcSize, inset),
                Offset(inset, size.height - inset - arcSize),
                Offset(size.width - inset - arcSize, size.height - inset - arcSize)
            )
            corners.forEachIndexed { index, p ->
                val left = index == 0 || index == 2
                val top = index == 0 || index == 1
                drawArc(
                    color = grey,
                    startAngle = when {
                        left && top -> 180f
                        !left && top -> 270f
                        left -> 90f
                        else -> 0f
                    },
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = p,
                    size = Size(arcSize, arcSize),
                    style = Stroke(stroke, cap = StrokeCap.Square)
                )
            }
        }

        if (!hasCameraPermission) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(104.dp)
                        .background(White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF9CA3AF),
                        modifier = Modifier.size(56.dp)
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Tap to activate camera",
                    color = MediumGrey,
                    fontSize = 18.sp,
                    modifier = Modifier.clickable(onClick = onActivateCamera)
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 22.dp)
                    .background(Color.Black.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
                    .padding(horizontal = 18.dp, vertical = 8.dp)
            ) {
                Text("Keep your face inside the frame", color = White, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}
