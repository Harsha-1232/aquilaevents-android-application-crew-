package com.example.promotr.ui.models

/**
 * Data model for event day crew members
 */
data class EventDayCrew(
    val id: String,
    val name: String,
    val profileImageUrl: String? = null,
    val checkInTime: String? = null, // e.g., "11:45 AM"
    val status: CrewCheckInStatus,
    val isVerified: Boolean = false,
    val isCheckedIn: Boolean = false,
    val isLate: Boolean = false,
    val requiresSelfieApproval: Boolean = false
)

enum class CrewCheckInStatus {
    VERIFIED,
    PENDING,
    APPROVE_SELFIE,
    NOT_CHECKED_IN
}
