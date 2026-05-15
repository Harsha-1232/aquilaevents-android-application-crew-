package com.example.promotr.ui.models

/**
 * Data model for payment transactions
 */
data class PaymentTransaction(
    val id: String,
    val title: String,
    val iconName: String, // Material icon name
    val iconColor: String, // Color hex code
    val amount: String, // e.g., "-$1,200.00"
    val crewCount: Int,
    val date: String, // e.g., "Oct 12"
    val status: PaymentStatus
)

enum class PaymentStatus {
    PAID,
    PENDING
}
