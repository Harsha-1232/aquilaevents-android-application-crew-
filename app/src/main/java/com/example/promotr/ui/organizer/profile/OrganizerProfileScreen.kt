package com.example.promotr.ui.organizer.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CardMembership
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Support
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promotr.ui.theme.HomeBackgroundLight
import com.example.promotr.ui.theme.HomePrimary
import com.example.promotr.ui.theme.White

@Composable
fun OrganizerProfileScreen(
    userName: String = "Alex Thompson",
    userLocation: String = "Agency • Los Angeles, CA",
    profileImageUrl: String? = null,
    jobsPosted: Int = 24,
    crewHired: Int = 186,
    isAccountComplete: Boolean = false,
    onBack: () -> Unit = {},
    onSettings: () -> Unit = {},
    onEditProfilePicture: () -> Unit = {},
    onSetUpPayment: () -> Unit = {},
    onPersonalInformation: () -> Unit = {},
    onLoginSecurity: () -> Unit = {},
    onCompanyProfile: () -> Unit = {},
    onTaxVatInfo: () -> Unit = {},
    onPaymentMethods: () -> Unit = {},
    onTransactionHistory: () -> Unit = {},
    onHelpCenter: () -> Unit = {},
    onContactSupport: () -> Unit = {},
    onNotifications: () -> Unit = {},
    onAppearance: () -> Unit = {},
    onLogOut: () -> Unit = {},
    onDeleteAccount: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToEarnings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(HomeBackgroundLight)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = HomeBackgroundLight.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIos,
                        contentDescription = "Back",
                        tint = Color(0xFF1B140D),
                        modifier = Modifier
                            .size(20.dp)
                            .clickable(onClick = onBack)
                    )
                    Text(
                        text = "My Profile",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B140D)
                    )
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color(0xFF1B140D),
                        modifier = Modifier
                            .size(24.dp)
                            .clickable(onClick = onSettings)
                    )
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Profile Picture and Info
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box {
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .background(
                                    color = Color(0xFFE7DBCF),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (profileImageUrl != null) {
                                // Use AsyncImage here if needed
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = userName,
                                    tint = Color(0xFF9A734C),
                                    modifier = Modifier.size(60.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = userName,
                                    tint = Color(0xFF9A734C),
                                    modifier = Modifier.size(60.dp)
                                )
                            }
                        }
                        // Camera Edit Button
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .size(36.dp)
                                .background(
                                    color = HomePrimary,
                                    shape = CircleShape
                                )
                                .clickable(onClick = onEditProfilePicture)
                                .shadow(
                                    elevation = 2.dp,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CameraAlt,
                                contentDescription = "Edit photo",
                                tint = White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Text(
                        text = userName,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B140D)
                    )
                    Text(
                        text = userLocation,
                        fontSize = 14.sp,
                        color = Color(0xFF9A734C)
                    )
                }

                // Account Status Banner
                if (!isAccountComplete) {
                    AccountStatusBanner(
                        onSetUpPayment = onSetUpPayment
                    )
                }

                // Activity Section
                ActivitySection(
                    jobsPosted = jobsPosted,
                    crewHired = crewHired
                )

                // Profile Section
                ProfileSection(
                    onPersonalInformation = onPersonalInformation,
                    onLoginSecurity = onLoginSecurity
                )

                // Organizer Details Section
                OrganizerDetailsSection(
                    onCompanyProfile = onCompanyProfile,
                    onTaxVatInfo = onTaxVatInfo
                )

                // Payments Section
                PaymentsSection(
                    onPaymentMethods = onPaymentMethods,
                    onTransactionHistory = onTransactionHistory
                )

                // Help & Support Section
                HelpSupportSection(
                    onHelpCenter = onHelpCenter,
                    onContactSupport = onContactSupport
                )

                // App Settings Section
                AppSettingsSection(
                    onNotifications = onNotifications,
                    onAppearance = onAppearance
                )

                // Action Buttons
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = onLogOut,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HomePrimary,
                            contentColor = White
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 4.dp
                        )
                    ) {
                        Text(
                            text = "Log Out",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "Delete Account",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF9CA3AF),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onDeleteAccount)
                            .padding(vertical = 8.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }

                // Version Info
                Text(
                    text = "VERSION 2.4.0 (BUILD 108)",
                    fontSize = 11.sp,
                    color = Color(0xFF9CA3AF),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                // Bottom spacing for navigation
                Spacer(modifier = Modifier.height(100.dp))
            }
        }

        // Bottom Navigation
        OrganizerProfileBottomNav(
            currentTab = OrganizerProfileTab.PROFILE,
            onTabSelected = { tab ->
                when (tab) {
                    OrganizerProfileTab.HOME -> onNavigateToHome()
                    OrganizerProfileTab.EARNINGS -> onNavigateToEarnings()
                    OrganizerProfileTab.PROFILE -> onNavigateToProfile()
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun AccountStatusBanner(
    onSetUpPayment: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 1.dp,
                shape = RoundedCornerShape(12.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = White,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Warning",
                    tint = HomePrimary,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = "Account Status: Incomplete",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B140D)
                )
            }
            Text(
                text = "Complete your payout details to start booking crew members for your next event.",
                fontSize = 13.sp,
                color = Color(0xFF9A734C),
                lineHeight = 18.sp
            )
            Button(
                onClick = onSetUpPayment,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HomePrimary,
                    contentColor = White
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 2.dp
                )
            ) {
                Text(
                    text = "Set up payment",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun ActivitySection(
    jobsPosted: Int,
    crewHired: Int
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Activity",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B140D)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ActivityCard(
                title = "JOBS POSTED",
                value = "$jobsPosted",
                modifier = Modifier.weight(1f)
            )
            ActivityCard(
                title = "CREW HIRED",
                value = "$crewHired",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ActivityCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .shadow(
                elevation = 1.dp,
                shape = RoundedCornerShape(12.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = White,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF9A734C),
                letterSpacing = 0.5.sp
            )
            Text(
                text = value,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B140D)
            )
        }
    }
}

@Composable
private fun ProfileSection(
    onPersonalInformation: () -> Unit,
    onLoginSecurity: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "PROFILE",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF9A734C),
            letterSpacing = 0.5.sp
        )
        SettingsListItem(
            icon = Icons.Default.Person,
            title = "Personal Information",
            onClick = onPersonalInformation
        )
        SettingsListItem(
            icon = Icons.Default.Lock,
            title = "Login & Security",
            onClick = onLoginSecurity
        )
    }
}

@Composable
private fun OrganizerDetailsSection(
    onCompanyProfile: () -> Unit,
    onTaxVatInfo: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "ORGANIZER DETAILS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF9A734C),
            letterSpacing = 0.5.sp
        )
        SettingsListItem(
            icon = Icons.Default.Business,
            title = "Company Profile",
            onClick = onCompanyProfile
        )
        SettingsListItem(
            icon = Icons.Default.Receipt,
            title = "Tax & VAT Information",
            onClick = onTaxVatInfo
        )
    }
}

@Composable
private fun PaymentsSection(
    onPaymentMethods: () -> Unit,
    onTransactionHistory: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "PAYMENTS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF9A734C),
            letterSpacing = 0.5.sp
        )
        SettingsListItem(
            icon = Icons.Default.CardMembership,
            title = "Payment Methods",
            onClick = onPaymentMethods
        )
        SettingsListItem(
            icon = Icons.Default.History,
            title = "Transaction History",
            onClick = onTransactionHistory
        )
    }
}

@Composable
private fun HelpSupportSection(
    onHelpCenter: () -> Unit,
    onContactSupport: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "HELP & SUPPORT",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF9A734C),
            letterSpacing = 0.5.sp
        )
        SettingsListItem(
            icon = Icons.Default.Help,
            title = "Help Center",
            onClick = onHelpCenter
        )
        SettingsListItem(
            icon = Icons.Default.Support,
            title = "Contact Support",
            onClick = onContactSupport
        )
    }
}

@Composable
private fun AppSettingsSection(
    onNotifications: () -> Unit,
    onAppearance: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "APP SETTINGS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF9A734C),
            letterSpacing = 0.5.sp
        )
        SettingsListItem(
            icon = Icons.Default.Notifications,
            title = "Notifications",
            onClick = onNotifications
        )
        SettingsListItem(
            icon = Icons.Default.DarkMode,
            title = "Appearance",
            onClick = onAppearance
        )
    }
}

@Composable
private fun SettingsListItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = White,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color(0xFF1B140D),
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1B140D)
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = Color(0xFF9A734C),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

enum class OrganizerProfileTab {
    HOME, EARNINGS, PROFILE
}

@Composable
fun OrganizerProfileBottomNav(
    currentTab: OrganizerProfileTab,
    onTabSelected: (OrganizerProfileTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(0.dp),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .background(
                color = White.copy(alpha = 0.95f),
                shape = RoundedCornerShape(0.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xFFE7DBCF).copy(alpha = 0.5f),
                shape = RoundedCornerShape(0.dp)
            )
            .padding(horizontal = 32.dp, vertical = 12.dp)
            .padding(bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OrganizerProfileNavButton(
                icon = Icons.Default.Home,
                label = "Home",
                isSelected = currentTab == OrganizerProfileTab.HOME,
                onClick = { onTabSelected(OrganizerProfileTab.HOME) }
            )
            OrganizerProfileNavButton(
                icon = Icons.Default.Payments,
                label = "Earnings",
                isSelected = currentTab == OrganizerProfileTab.EARNINGS,
                onClick = { onTabSelected(OrganizerProfileTab.EARNINGS) }
            )
            OrganizerProfileNavButton(
                icon = Icons.Default.AccountCircle,
                label = "Profile",
                isSelected = currentTab == OrganizerProfileTab.PROFILE,
                onClick = { onTabSelected(OrganizerProfileTab.PROFILE) }
            )
        }
    }
}

@Composable
private fun OrganizerProfileNavButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(if (isSelected) 40.dp else 32.dp)
                .background(
                    color = if (isSelected) HomePrimary.copy(alpha = 0.1f) else Color.Transparent,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isSelected) HomePrimary else Color(0xFF9A734C),
                modifier = Modifier.size(24.dp)
            )
        }
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) HomePrimary else Color(0xFF9A734C)
        )
    }
}
