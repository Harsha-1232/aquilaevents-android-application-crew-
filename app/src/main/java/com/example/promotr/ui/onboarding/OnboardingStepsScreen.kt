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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.promotr.R
import com.example.promotr.ui.components.ModernProgressDots
import com.example.promotr.ui.components.OnboardingNextButton
import com.example.promotr.ui.theme.BackgroundGradientEnd
import com.example.promotr.ui.theme.BackgroundGradientMid
import com.example.promotr.ui.theme.BackgroundLight
import com.example.promotr.ui.theme.BlobColor1
import com.example.promotr.ui.theme.BlobColor2
import com.example.promotr.ui.theme.CharacterGlowStart
import com.example.promotr.ui.theme.TextPrimary
import com.example.promotr.ui.theme.TextSecondary
import com.example.promotr.ui.theme.TextTertiary
import com.example.promotr.ui.theme.White
import kotlinx.coroutines.launch

data class OnboardingPage(
    val title: String,
    val subtitle: String,
    val imageRes: Int
)

@Composable
fun OnboardingStepsScreen(
    onNavigateToAuth: () -> Unit
) {
    val pagerState = rememberPagerState(initialPage = 0) { 3 }
    val coroutineScope = rememberCoroutineScope()
    val currentPage = pagerState.currentPage
    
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
    
    // Page content - Corrected Order
    val pages = listOf(
        OnboardingPage(
            title = "Hire verified event crew instantly",
            subtitle = "Find trusted, verified crew members for your events in seconds.",
            imageRes = R.drawable.onboarding_crew
        ),
        OnboardingPage(
            title = "Smart attendance &\nguaranteed payments",
            subtitle = "Attendance is tracked automatically, and payments are safe & guaranteed.",
            imageRes = R.drawable.onboarding_attendance
        ),
        OnboardingPage(
            title = "Transparent, reliable,\nstress-free events",
            subtitle = "No confusion, no delays - everything is clear for organizers and crew.",
            imageRes = R.drawable.onboarding_events
        )
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDECD4)) // Match the peach/orange background
    ) {
        // Skip button
        Text(
            text = "Skip",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextTertiary,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp, 48.dp, 24.dp, 0.dp)
                .zIndex(20f)
                .clickable(onClick = onNavigateToAuth)
        )
        
        // Horizontal Pager with smooth animations
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            pageSpacing = 0.dp
        ) { page ->
            // Illustration area
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 80.dp, bottom = 300.dp) // Leave space at top for Skip button
                    .zIndex(10f),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = pages[page].imageRes),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .offset(y = floatOffset.dp)
                        .padding(horizontal = 24.dp), // Extra padding to minimize a bit
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.Center
                )
            }
        }
        
        // Bottom card (fixed, shows current page content)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(
                    color = White,
                    shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                )
                .padding(horizontal = 32.dp, vertical = 40.dp)
                .zIndex(20f)
        ) {
            // Modern Progress Dots
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                ModernProgressDots(
                    currentPage = currentPage,
                    totalPages = 3
                )
            }
            
            // Title (animated based on page)
            val pageContent = pages[currentPage]
            Text(
                text = pageContent.title,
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
                text = pageContent.subtitle,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary,
                lineHeight = 22.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            )
            
            // Next/Get Started button
            OnboardingNextButton(
                text = if (currentPage == 2) "Get Started" else "Next",
                onClick = {
                    if (currentPage < 2) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(currentPage + 1)
                        }
                    } else {
                        onNavigateToAuth()
                    }
                },
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}
