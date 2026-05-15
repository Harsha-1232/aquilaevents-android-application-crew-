package com.example.promotr.ui.models

/**
 * Data model for notifications
 */
data class Notification(
    val id: String,
    val title: String,
    val description: String,
    val timeAgo: String, // e.g., "2m", "1h", "Yesterday"
    val iconName: String, // Material icon name
    val isRead: Boolean = false,
    val section: NotificationSection
)

enum class NotificationSection {
    TODAY,
    EARLIER
}
