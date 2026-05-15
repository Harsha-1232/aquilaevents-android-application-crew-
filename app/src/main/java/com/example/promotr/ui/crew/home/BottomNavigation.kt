package com.example.promotr.ui.crew.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.BrandOrange
import com.example.promotr.ui.theme.White
import com.example.promotr.ui.theme.MediumGrey

enum class BottomNavItem {
    HOME, MY_JOBS, SCAN, WALLET, PROFILE
}

@Composable
fun BottomNavigation(
    currentItem: BottomNavItem,
    onItemClick: (BottomNavItem) -> Unit,
    showScanAction: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(0.dp))
            .background(White)
            .height(if (showScanAction) 120.dp else 82.dp)
            .padding(horizontal = 12.dp, vertical = 12.dp)
            .padding(bottom = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            BottomNavButton(
                icon = if (currentItem == BottomNavItem.HOME) Icons.Filled.Home else Icons.Outlined.Home,
                label = "Home",
                isSelected = currentItem == BottomNavItem.HOME,
                onClick = { onItemClick(BottomNavItem.HOME) }
            )
            BottomNavButton(
                icon = if (currentItem == BottomNavItem.MY_JOBS) Icons.Filled.Work else Icons.Outlined.WorkOutline,
                label = "My Jobs",
                isSelected = currentItem == BottomNavItem.MY_JOBS,
                onClick = { onItemClick(BottomNavItem.MY_JOBS) }
            )
            if (showScanAction) {
                Box(modifier = Modifier.width(82.dp))
            }
            BottomNavButton(
                icon = if (currentItem == BottomNavItem.WALLET) Icons.Filled.AccountBalanceWallet else Icons.Outlined.AccountBalanceWallet,
                label = "Wallet",
                isSelected = currentItem == BottomNavItem.WALLET,
                onClick = { onItemClick(BottomNavItem.WALLET) }
            )
            BottomNavButton(
                icon = if (currentItem == BottomNavItem.PROFILE) Icons.Filled.Person else Icons.Outlined.PersonOutline,
                label = "Profile",
                isSelected = currentItem == BottomNavItem.PROFILE,
                onClick = { onItemClick(BottomNavItem.PROFILE) }
            )
        }

        if (showScanAction) {
            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .clickable { onItemClick(BottomNavItem.SCAN) },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .shadow(14.dp, CircleShape, clip = false, spotColor = BrandOrange.copy(alpha = 0.32f))
                        .clip(CircleShape)
                        .background(BrandOrange, CircleShape)
                        .border(5.dp, White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.QrCode2,
                        contentDescription = "Scan",
                        tint = White,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Text(
                    text = "SCAN",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandOrange
                )
            }
        }
    }
}

@Composable
private fun BottomNavButton(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val color by animateColorAsState(
        targetValue = if (isSelected) BrandOrange else MediumGrey,
        animationSpec = tween(200),
        label = "nav_color"
    )

    Column(
        modifier = Modifier
            .width(72.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = color
        )
    }
}
