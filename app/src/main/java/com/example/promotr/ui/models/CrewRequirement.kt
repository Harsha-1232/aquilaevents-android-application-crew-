package com.example.promotr.ui.models

/**
 * Data model for crew requirements
 */
data class CrewRequirement(
    val crewTypes: List<CrewType>,
    val totalCrewRequired: Int,
    val maleCrewCount: Int = 0,
    val femaleCrewCount: Int = 0
)

enum class CrewType {
    EVENT_STAFF,
    DJ,
    PROMOTER,
    VOLUNTEER,
    SECURITY
}

fun CrewType.displayName(): String {
    return when (this) {
        CrewType.EVENT_STAFF -> "Event Staff"
        CrewType.DJ -> "DJ"
        CrewType.PROMOTER -> "Promoter"
        CrewType.VOLUNTEER -> "Volunteer"
        CrewType.SECURITY -> "Security"
    }
}
