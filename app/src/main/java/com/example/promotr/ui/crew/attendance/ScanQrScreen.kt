package com.example.promotr.ui.crew.attendance

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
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
fun ScanQrScreen(
    onBack: () -> Unit,
    onScan: () -> Unit
) {
    var hasCameraPermission by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(android.Manifest.permission.CAMERA)
    }

    val transition = rememberInfiniteTransition(label = "qr_scan_line")
    val scanOffset by transition.animateFloat(
        initialValue = 0.18f,
        targetValue = 0.82f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "qr_scan_offset"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            AttendanceHeader(onBack = onBack)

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
                    text = "Scan Venue QR",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkGrey,
                    lineHeight = 42.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Ask the organizer to show their QR code to verify your presence.",
                    fontSize = 18.sp,
                    color = MediumGrey,
                    lineHeight = 28.sp
                )

                Spacer(modifier = Modifier.height(26.dp))
                LocationPill()
                Spacer(modifier = Modifier.height(30.dp))

                QrScannerCard(
                    modifier = Modifier.fillMaxWidth(),
                    scanOffset = scanOffset,
                    hasCameraPermission = hasCameraPermission
                )

                Spacer(modifier = Modifier.height(30.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFF2E5), RoundedCornerShape(18.dp))
                        .padding(horizontal = 22.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = BrandOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Text(
                        text = "Make sure the lighting is adequate for scanning.",
                        fontSize = 17.sp,
                        color = BrandOrange,
                        lineHeight = 23.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(112.dp))
            }
        }

        Button(
            onClick = onScan,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .height(64.dp),
            shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)
        ) {
            Icon(Icons.Default.QrCode2, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(14.dp))
            Text("Scan Now", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun AttendanceHeader(onBack: () -> Unit) {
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
private fun LocationPill() {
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
private fun QrScannerCard(
    modifier: Modifier = Modifier,
    scanOffset: Float,
    hasCameraPermission: Boolean
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(34.dp))
            .background(Color(0xFF111111)),
        contentAlignment = Alignment.Center
    ) {
        if (hasCameraPermission) {
            CameraPreview(
                modifier = Modifier.fillMaxSize(),
                cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.36f))
            )
        }

        Canvas(modifier = Modifier.fillMaxSize()) {
            val gridColor = Color.White.copy(alpha = if (hasCameraPermission) 0.08f else 0.04f)
            val step = size.width / 12f
            for (i in 1..11) {
                drawLine(gridColor, Offset(i * step, 0f), Offset(i * step, size.height), strokeWidth = 1.dp.toPx())
                drawLine(gridColor, Offset(0f, i * step), Offset(size.width, i * step), strokeWidth = 1.dp.toPx())
            }

            val inset = size.width * 0.14f
            val corner = size.width * 0.14f
            val stroke = 6.dp.toPx()
            val orange = Color(0xFFFF8500)
            val glow = Color(0xFFFF8500).copy(alpha = 0.18f)
            val corners = listOf(
                Offset(inset, inset),
                Offset(size.width - inset - corner, inset),
                Offset(inset, size.height - inset - corner),
                Offset(size.width - inset - corner, size.height - inset - corner)
            )
            corners.forEachIndexed { index, p ->
                val startLeft = index == 0 || index == 2
                val startTop = index == 0 || index == 1
                drawRoundRect(glow, p - Offset(12.dp.toPx(), 12.dp.toPx()), Size(corner + 24.dp.toPx(), corner + 24.dp.toPx()), CornerRadius(24.dp.toPx()))
                drawArc(
                    color = orange,
                    startAngle = when {
                        startLeft && startTop -> 180f
                        !startLeft && startTop -> 270f
                        startLeft -> 90f
                        else -> 0f
                    },
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = p,
                    size = Size(corner, corner),
                    style = Stroke(stroke, cap = StrokeCap.Square)
                )
            }

            val y = size.height * scanOffset
            drawLine(
                color = orange.copy(alpha = 0.22f),
                start = Offset(inset + corner * 0.3f, y - 10.dp.toPx()),
                end = Offset(size.width - inset - corner * 0.3f, y - 10.dp.toPx()),
                strokeWidth = 24.dp.toPx()
            )
            drawLine(
                color = orange.copy(alpha = 0.95f),
                start = Offset(inset + corner * 0.35f, y),
                end = Offset(size.width - inset - corner * 0.35f, y),
                strokeWidth = 4.dp.toPx()
            )

            if (!hasCameraPermission) {
                val qr = size.width * 0.095f
                val center = Offset(size.width / 2f, size.height / 2f)
                val grey = Color(0xFF6E6E6E)
                drawRect(grey, Offset(center.x - qr * 1.25f, center.y - qr), Size(qr, qr), alpha = 0.9f)
                drawRect(grey, Offset(center.x + qr * 0.25f, center.y - qr), Size(qr, qr), alpha = 0.9f)
                drawRect(grey, Offset(center.x - qr * 1.25f, center.y + qr * 0.45f), Size(qr, qr), alpha = 0.9f)
                repeat(3) { row ->
                    repeat(3) { col ->
                        if ((row + col) % 2 == 0) {
                            drawRect(grey, Offset(center.x + qr * 0.25f + col * qr * 0.32f, center.y + qr * 0.4f + row * qr * 0.32f), Size(qr * 0.22f, qr * 0.22f), alpha = 0.95f)
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 34.dp)
                .background(Color.Black.copy(alpha = 0.66f), RoundedCornerShape(22.dp))
                .padding(horizontal = 22.dp, vertical = 10.dp)
        ) {
            Text(
                text = "Align QR code within the frame",
                color = White.copy(alpha = 0.88f),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
