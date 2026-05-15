package com.example.promotr.ui.models

/**
 * Data model for organizer job posts
 */
data class OrganizerJobPost(
    val id: String,
    val title: String,
    val status: JobPostStatus,
    val postedTime: String, // e.g., "2h ago", "1d ago", "3h ago"
    val location: String,
    val date: String,
    val time: String,
    val applicantsCount: Int,
    val requiredCount: Int,
    val isQuotaReached: Boolean = false
)

enum class JobPostStatus {
    ACTIVE,
    DRAFT
}
