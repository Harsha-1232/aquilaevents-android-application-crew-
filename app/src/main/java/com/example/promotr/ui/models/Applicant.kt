package com.example.promotr.ui.models

/**
 * Data model for job applicants
 */
data class Applicant(
    val id: String,
    val name: String,
    val profileImageUrl: String? = null,
    val rating: Double,
    val jobsCompleted: Int,
    val distance: String, // e.g., "2.4 km"
    val isKycVerified: Boolean,
    val hasWorkedWithYou: Boolean = false,
    val completionRate: Int, // e.g., 98
    val status: ApplicantStatus = ApplicantStatus.NEW,
    val isSelected: Boolean = false,
    val isProfileComplete: Boolean = true
)

enum class ApplicantStatus {
    NEW,
    VERIFIED,
    PENDING_KYC
}

enum class ApplicantFilter {
    ALL,
    VERIFIED_ONLY,
    HIGH_RATING,
    WORKED_WITH_ME
}
