package com.example.promotr.ui.onboarding

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.res.painterResource


import coil.compose.AsyncImage
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.promotr.ui.components.OnboardingNextButton
import com.example.promotr.ui.components.OnboardingProgressDots
import com.example.promotr.ui.theme.BackgroundGradientEnd
import com.example.promotr.ui.theme.BackgroundGradientMid
import com.example.promotr.ui.theme.BackgroundLight
import com.example.promotr.ui.theme.BlobColor1
import com.example.promotr.ui.theme.BlobColor2
import com.example.promotr.ui.theme.CharacterGlowStart
import com.example.promotr.ui.theme.PrimaryOrange
import com.example.promotr.ui.theme.TextPrimary
import com.example.promotr.ui.theme.TextSecondary
import com.example.promotr.ui.theme.TextTertiary
import com.example.promotr.ui.theme.White

@Composable
fun OnboardingScreen2(
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    // Floating animation
    val infiniteTransition = rememberInfiniteTransition(label = "float")
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(BackgroundLight, BackgroundGradientMid, BackgroundGradientEnd)
                )
            )
    ) {
        // Blob effects (background)
        Box(
            modifier = Modifier
                .size(384.dp)
                .offset(x = (-80).dp, y = (-40).dp)
                .background(
                    color = BlobColor1.copy(alpha = 0.4f),
                    shape = CircleShape
                )
                .blur(60.dp)
        )
        
        Box(
            modifier = Modifier
                .size(320.dp)
                .offset(x = 120.dp, y = 80.dp)
                .background(
                    color = BlobColor2.copy(alpha = 0.3f),
                    shape = CircleShape
                )
                .blur(60.dp)
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Skip button
            Box(modifier = Modifier.fillMaxWidth().padding(top = 48.dp, end = 24.dp)) {
                Text(
                    text = "Skip",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextTertiary,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .clickable(onClick = onSkip)
                )
            }
            
            // Illustration area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                // Character glow
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(300.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(CharacterGlowStart.copy(alpha = 0.25f), Color.Transparent),
                                center = androidx.compose.ui.geometry.Offset(0.5f, 0.5f),
                                radius = 500f
                            )
                        )
                )
                
                Image(
                    painter = painterResource(id = com.example.promotr.R.drawable.onboarding_crew),
                    contentDescription = "Verified event crew team",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                        .offset(y = floatOffset.dp),
                    contentScale = ContentScale.Fit
                )
            }
            
            // Bottom card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = White,
                        shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                    )
                    .padding(horizontal = 32.dp, vertical = 40.dp)
            ) {
                // Progress dots
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    OnboardingProgressDots(
                        currentStep = 1,
                        totalSteps = 3
                    )
                }
                
                // Title
                Text(
                    text = "Hire verified event crew instantly",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary,
                    lineHeight = 33.6.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )
                
                // Subtitle
                Text(
                    text = "Find trusted promoters, technicians, and event staff for any event — all in one app.",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary,
                    lineHeight = 22.5.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 32.dp)
                )
                
                // Next button
                OnboardingNextButton(
                    text = "Next",
                    onClick = onNext,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}
