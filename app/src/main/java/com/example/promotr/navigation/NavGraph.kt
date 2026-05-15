package com.example.promotr.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.promotr.ui.auth.LoginScreen
import com.example.promotr.ui.auth.OtpVerificationScreen
import com.example.promotr.ui.auth.RoleSelectionScreen
import com.example.promotr.ui.main.MainScreen
import com.example.promotr.ui.onboarding.OnboardingSelectionScreen
import com.example.promotr.ui.onboarding.OnboardingStepsScreen
import com.example.promotr.ui.splash.SplashScreen
import com.example.promotr.ui.crew.profile.ProfileScreen
import com.example.promotr.ui.crew.earnings.EarningsScreen
import com.example.promotr.ui.crew.jobapplication.JobApplicationStep1Screen
import com.example.promotr.ui.crew.jobapplication.JobApplicationStep2Screen
import com.example.promotr.ui.crew.jobapplication.JobApplicationStep3Screen
import com.example.promotr.ui.crew.notifications.NotificationsScreen
import com.example.promotr.ui.models.JobListing
import com.example.promotr.ui.models.JobType
import com.example.promotr.ui.organizer.home.OrganizerHomeScreen
import com.example.promotr.ui.organizer.applicants.ApplicantsScreen
import com.example.promotr.ui.organizer.createjob.CreateJobScreen
import com.example.promotr.ui.organizer.crewrequirements.CrewRequirementsScreen
import com.example.promotr.ui.organizer.eventday.EventDayAttendanceScreen
import com.example.promotr.ui.organizer.payment.SetPaymentScreen
import com.example.promotr.ui.organizer.payment.PaymentSummaryScreen
import com.example.promotr.ui.organizer.spending.SpendingOverviewScreen
import com.example.promotr.ui.organizer.profile.OrganizerProfileScreen
import com.example.promotr.ui.organizer.notifications.OrganizerNotificationsScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToOnboarding = {
                    navController.navigate(Screen.OnboardingSelection.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToOnboardingSteps = {
                    navController.navigate(Screen.OnboardingSteps.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.OnboardingSelection.route) {
            OnboardingSelectionScreen(
                onNavigateToMain = {
                    navController.navigate(Screen.OnboardingSteps.route) {
                        popUpTo(Screen.OnboardingSelection.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.OnboardingSteps.route) {
            OnboardingStepsScreen(
                onNavigateToAuth = {
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(Screen.OnboardingSteps.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Auth.route) {
            LoginScreen(
                onNavigateToMain = {
                    navController.navigate(Screen.OtpVerification.route)
                },
                defaultToPhone = false
            )
        }
        
        composable(Screen.OtpVerification.route) {
            OtpVerificationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onVerify = {
                    navController.navigate(Screen.RoleSelection.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onContinue = { role ->
                    when (role) {
                        com.example.promotr.ui.auth.UserRole.CREW -> {
                            navController.navigate(Screen.CrewHome.route) {
                                popUpTo(Screen.RoleSelection.route) { inclusive = true }
                            }
                        }
                        com.example.promotr.ui.auth.UserRole.ORGANIZER -> {
                            navController.navigate(Screen.OrganizerHome.route) {
                                popUpTo(Screen.RoleSelection.route) { inclusive = true }
                            }
                        }
                        com.example.promotr.ui.auth.UserRole.HOST -> {
                            // For now, Host also goes to Organizer flow
                            navController.navigate(Screen.OrganizerHome.route) {
                                popUpTo(Screen.RoleSelection.route) { inclusive = true }
                            }
                        }
                    }

                },
                onLogin = {
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Main.route) {
            MainScreen()
        }
        
        composable(Screen.OrganizerHome.route) {
            OrganizerHomeScreen(
                onNavigateToEarnings = {
                    navController.navigate(Screen.OrganizerSpendingOverview.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.OrganizerProfile.route)
                },
                onNotificationsClick = {
                    navController.navigate(Screen.OrganizerNotifications.route)
                },
                onPostNewJob = {
                    navController.navigate(Screen.OrganizerCreateJob.route)
                },
                onViewAllJobs = {
                    // TODO: Navigate to view all jobs screen
                },
                onReviewApplicants = { jobId ->
                    navController.navigate(Screen.OrganizerApplicants.route)
                },
                onManageCrew = { jobId ->
                    navController.navigate(Screen.OrganizerEventDay.route)
                },

                onEditDraft = { jobId ->
                    // TODO: Navigate to edit draft screen
                },
                onPublishNow = { jobId ->
                    // TODO: Handle publish job
                }
            )
        }
        
        composable(Screen.CrewHome.route) {
            com.example.promotr.ui.crew.home.HomeScreen(
                onNavigateToEarnings = {
                    navController.navigate(Screen.Earnings.route)
                },
                onNavigateToMyJobs = {
                    navController.navigate(Screen.MyJobs.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToJobApplication = { job ->
                    // Navigate to step 1 with job data (using default for now)
                    navController.navigate(Screen.JobApplicationStep1.route)
                },
                onFinishSetup = {
                    navController.navigate(Screen.CompleteProfile.route)
                },
                onNotificationsClick = {
                    navController.navigate(Screen.Notifications.route)
                },
                onNavigateToScan = {
                    navController.navigate(Screen.ScanQr.route)
                }
            )
        }
        
        composable(Screen.BasicInfo.route) {
            com.example.promotr.ui.crew.registration.BasicInfoScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.Experience.route)
                }
            )
        }
        
        composable(Screen.Experience.route) {
            com.example.promotr.ui.crew.registration.ExperienceScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.PhotoUpload.route)
                }
            )
        }
        
        composable(Screen.PhotoUpload.route) {
            com.example.promotr.ui.crew.registration.PhotoUploadScreen(
                onBack = {
                    navController.popBackStack()
                },
                onCompleteKyc = {
                    navController.navigate(Screen.AadhaarUpload.route)
                },
                onGoToHome = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.PhotoUpload.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.AadhaarUpload.route) {
            com.example.promotr.ui.crew.kyc.AadhaarUploadScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.PanUpload.route)
                }
            )
        }

        composable(Screen.PanUpload.route) {
            com.example.promotr.ui.crew.kyc.PanUploadScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.BankVerification.route)
                }
            )
        }

        composable(Screen.BankVerification.route) {
            com.example.promotr.ui.crew.kyc.BankVerificationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onVerify = {
                    navController.navigate(Screen.SelfieFaceMatch.route)
                }
            )
        }

        composable(Screen.SelfieFaceMatch.route) {
            com.example.promotr.ui.crew.kyc.SelfieFaceMatchScreen(
                onBack = {
                    navController.popBackStack()
                },
                onFinish = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.AadhaarUpload.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.CompleteProfile.route) {
            com.example.promotr.ui.crew.registration.CompleteProfileScreen(
                onClose = {
                    navController.popBackStack()
                },
                onStart = {
                    navController.navigate(Screen.BasicInfo.route)
                }
            )
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSettingsClick = { },
                onNavigateToHome = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.Profile.route) { inclusive = true }
                    }
                },
                onNavigateToMyJobs = {
                    navController.navigate(Screen.MyJobs.route) {
                        popUpTo(Screen.Profile.route) { inclusive = true }
                    }
                },
                onNavigateToScan = {
                    navController.navigate(Screen.ScanQr.route)
                },
                onNavigateToEarnings = {
                    navController.navigate(Screen.Earnings.route) {
                        popUpTo(Screen.Profile.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.MyJobs.route) {
            com.example.promotr.ui.crew.jobs.MyJobsScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.MyJobs.route) { inclusive = true }
                    }
                },
                onNavigateToEarnings = {
                    navController.navigate(Screen.Earnings.route) {
                        popUpTo(Screen.MyJobs.route) { inclusive = true }
                    }
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.MyJobs.route) { inclusive = true }
                    }
                },
                onNavigateToScan = {
                    navController.navigate(Screen.ScanQr.route)
                },
                onViewJobDetails = { jobId ->
                    navController.navigate(Screen.JobConfirmed.route)
                }
            )
        }

        composable(Screen.Earnings.route) {
            EarningsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.Earnings.route) { inclusive = true }
                    }
                },
                onNavigateToMyJobs = {
                    navController.navigate(Screen.MyJobs.route) {
                        popUpTo(Screen.Earnings.route) { inclusive = true }
                    }
                },
                onNavigateToScan = {
                    navController.navigate(Screen.ScanQr.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.Earnings.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.JobApplicationStep1.route) {
            // Using a default job for now - in production, pass job ID and fetch from ViewModel
            val defaultJob = JobListing(
                id = "1",
                title = "Event Promoter",
                type = JobType.ONE_OFF_EVENT,
                pay = "$25",
                payType = "hr",
                location = "Convention Center, Downtown",
                date = "Sat, Oct 24",
                time = "9:00 AM - 5:00 PM",
                description = "Looking for energetic brand ambassadors to distribute flyers and engage with attendees at the annual Tech Summit."
            )
            JobApplicationStep1Screen(
                job = defaultJob,
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.JobApplicationStep2.route)
                }
            )
        }
        
        composable(Screen.JobApplicationStep2.route) {
            JobApplicationStep2Screen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.JobApplicationStep3.route) {
                        popUpTo(Screen.JobApplicationStep1.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.JobApplicationStep3.route) {
            JobApplicationStep3Screen(
                onGoToHome = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.JobApplicationStep3.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.JobConfirmed.route) {
            com.example.promotr.ui.crew.jobapplication.JobConfirmedScreen(
                onBack = { navController.popBackStack() },
                onViewJobDetails = { navController.popBackStack() },
                onChatWithBot = { }
            )
        }

        composable(Screen.ScanQr.route) {
            com.example.promotr.ui.crew.attendance.ScanQrScreen(
                onBack = { navController.popBackStack() },
                onScan = { navController.navigate(Screen.AttendanceSelfie.route) }
            )
        }

        composable(Screen.AttendanceSelfie.route) {
            com.example.promotr.ui.crew.attendance.AttendanceSelfieScreen(
                onBack = { navController.popBackStack() },
                onTakeSelfie = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.ScanQr.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.PaymentReceived.route) {
            com.example.promotr.ui.crew.earnings.PaymentReceivedScreen(
                onClose = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.PaymentReceived.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Notifications.route) {
            NotificationsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.CrewHome.route) {
                        popUpTo(Screen.Notifications.route) { inclusive = true }
                    }
                },
                onNavigateToMyJobs = {
                    navController.navigate(Screen.MyJobs.route) {
                        popUpTo(Screen.Notifications.route) { inclusive = true }
                    }
                },
                onNavigateToEarnings = {
                    navController.navigate(Screen.Earnings.route) {
                        popUpTo(Screen.Notifications.route) { inclusive = true }
                    }
                },
                onNavigateToScan = {
                    navController.navigate(Screen.ScanQr.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.Notifications.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ExclusiveOpportunities.route) {
            com.example.promotr.ui.crew.home.ExclusiveOpportunitiesScreen(
                onBack = { navController.popBackStack() },
                onAccept = { navController.popBackStack() },
                onDecline = { navController.popBackStack() }
            )
        }

        composable(Screen.ActionRequired.route) {
            com.example.promotr.ui.crew.notifications.ActionRequiredScreen(
                onBack = { navController.popBackStack() },
                onSubmitResponse = { response -> navController.popBackStack() }
            )
        }

        composable(Screen.RateExperience.route) {
            com.example.promotr.ui.crew.jobs.RateExperienceScreen(
                onBack = { navController.popBackStack() },
                onSubmit = { navController.popBackStack() },
                onSkip = { navController.popBackStack() }
            )
        }
        
        composable(Screen.OrganizerApplicants.route) {
            ApplicantsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onFilterClick = {
                    // TODO: Handle filter
                },
                onViewJobDetails = {
                    // TODO: Navigate to job details
                },
                onAcceptApplicant = { applicantId ->
                    // TODO: Handle accept applicant
                },
                onRejectApplicant = { applicantId ->
                    // TODO: Handle reject applicant
                },
                onConfirmSelectedCrew = {
                    // TODO: Handle confirm selected crew
                }
            )
        }
        
        composable(Screen.OrganizerCreateJob.route) {
            CreateJobScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPublishJob = {
                    // TODO: Handle publish job
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.OrganizerCrewRequirements.route) {
            CrewRequirementsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    // TODO: Navigate to next step or save requirements
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.OrganizerEventDay.route) {
            EventDayAttendanceScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMenuClick = {
                    // TODO: Handle menu click
                },
                onMarkEventStarted = {
                    // TODO: Handle mark event started
                },
                onCloseAttendance = {
                    // TODO: Handle close attendance
                },
                onCheckInCrew = { crewId ->
                    // TODO: Handle crew check-in
                },
                onCallCrew = { crewId ->
                    // TODO: Handle call crew
                },
                onReplaceCrew = { crewId ->
                    // TODO: Handle replace crew
                },
                onApproveSelfie = { crewId ->
                    // TODO: Handle approve selfie
                }
            )
        }
        
        composable(Screen.OrganizerSetPayment.route) {
            SetPaymentScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNext = {
                    navController.navigate(Screen.OrganizerPaymentSummary.route)
                }
            )
        }
        
        composable(Screen.OrganizerPaymentSummary.route) {
            PaymentSummaryScreen(
                onBack = {
                    navController.popBackStack()
                },
                onConfirmAndPublish = {
                    // TODO: Handle confirm and publish job
                    navController.navigate(Screen.OrganizerHome.route) {
                        popUpTo(Screen.OrganizerHome.route) { inclusive = true }
                    }
                },
                onEditDetails = {
                    // TODO: Navigate back to edit details
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.OrganizerSpendingOverview.route) {
            SpendingOverviewScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMenuClick = {
                    // TODO: Handle menu click
                },
                onManageBankAccount = {
                    // TODO: Navigate to manage bank account
                },
                onSeeAllPayments = {
                    // TODO: Navigate to see all payments
                },
                onNavigateToHome = {
                    navController.navigate(Screen.OrganizerHome.route) {
                        popUpTo(Screen.OrganizerSpendingOverview.route) { inclusive = true }
                    }
                },
                onNavigateToSpending = {
                    // Already on spending
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.OrganizerProfile.route)
                }
            )
        }
        
        composable(Screen.OrganizerProfile.route) {
            OrganizerProfileScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSettings = {
                    // TODO: Navigate to settings
                },
                onEditProfilePicture = {
                    // TODO: Handle edit profile picture
                },
                onSetUpPayment = {
                    navController.navigate(Screen.OrganizerSetPayment.route)
                },
                onPersonalInformation = {
                    // TODO: Navigate to personal information
                },
                onLoginSecurity = {
                    // TODO: Navigate to login & security
                },
                onCompanyProfile = {
                    // TODO: Navigate to company profile
                },
                onTaxVatInfo = {
                    // TODO: Navigate to tax & VAT info
                },
                onPaymentMethods = {
                    // TODO: Navigate to payment methods
                },
                onTransactionHistory = {
                    navController.navigate(Screen.OrganizerSpendingOverview.route)
                },
                onHelpCenter = {
                    // TODO: Navigate to help center
                },
                onContactSupport = {
                    // TODO: Navigate to contact support
                },
                onNotifications = {
                    navController.navigate(Screen.OrganizerNotifications.route)
                },
                onAppearance = {
                    // TODO: Navigate to appearance settings
                },
                onLogOut = {
                    // TODO: Handle log out
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onDeleteAccount = {
                    // TODO: Handle delete account
                },
                onNavigateToHome = {
                    navController.navigate(Screen.OrganizerHome.route) {
                        popUpTo(Screen.OrganizerProfile.route) { inclusive = true }
                    }
                },
                onNavigateToEarnings = {
                    navController.navigate(Screen.OrganizerSpendingOverview.route)
                },
                onNavigateToProfile = {
                    // Already on profile
                }
            )
        }
        
        composable(Screen.OrganizerNotifications.route) {
            OrganizerNotificationsScreen(
                onMarkAllAsRead = {
                    // TODO: Handle mark all as read
                },
                onNavigateToHome = {
                    navController.navigate(Screen.OrganizerHome.route) {
                        popUpTo(Screen.OrganizerNotifications.route) { inclusive = true }
                    }
                },
                onNavigateToEarnings = {
                    navController.navigate(Screen.OrganizerSpendingOverview.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.OrganizerProfile.route)
                }
            )
        }
    }
}
