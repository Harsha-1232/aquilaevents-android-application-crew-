package com.example.promotr.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object OnboardingSelection : Screen("onboarding_selection")
    object OnboardingSteps : Screen("onboarding_steps")
    object Auth : Screen("auth")
    object OtpVerification : Screen("otp_verification")
    object RoleSelection : Screen("role_selection")
    object Main : Screen("main")
    object CrewHome : Screen("crew_home")
    object BasicInfo : Screen("basic_info")
    object Experience : Screen("experience")
    object PhotoUpload : Screen("photo_upload")
    object CompleteProfile : Screen("complete_profile")
    
    // KYC
    object AadhaarUpload : Screen("aadhaar_upload")
    object PanUpload : Screen("pan_upload")
    object BankVerification : Screen("bank_verification")
    object SelfieFaceMatch : Screen("selfie_face_match")
    
    object Profile : Screen("profile")
    object MyJobs : Screen("my_jobs")
    object Earnings : Screen("earnings")
    object JobApplicationStep1 : Screen("job_application_step1")
    object JobApplicationStep2 : Screen("job_application_step2")
    object JobApplicationStep3 : Screen("job_application_step3")
    object JobConfirmed : Screen("job_confirmed")
    
    // Attendance
    object ScanQr : Screen("scan_qr")
    object AttendanceSelfie : Screen("attendance_selfie")
    
    // Earnings/Payment
    object PaymentReceived : Screen("payment_received")
    
    object Notifications : Screen("notifications")
    object ExclusiveOpportunities : Screen("exclusive_opportunities")
    object ActionRequired : Screen("action_required")
    object RateExperience : Screen("rate_experience")
    object OrganizerHome : Screen("organizer_home")
    object OrganizerApplicants : Screen("organizer_applicants")
    object OrganizerCreateJob : Screen("organizer_create_job")
    object OrganizerCrewRequirements : Screen("organizer_crew_requirements")
    object OrganizerEventDay : Screen("organizer_event_day")
    object OrganizerSetPayment : Screen("organizer_set_payment")
    object OrganizerPaymentSummary : Screen("organizer_payment_summary")
    object OrganizerSpendingOverview : Screen("organizer_spending_overview")
    object OrganizerProfile : Screen("organizer_profile")
    object OrganizerNotifications : Screen("organizer_notifications")
}
