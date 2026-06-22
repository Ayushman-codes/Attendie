package com.ayush.attendie.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.ayush.attendie.auth.LoginScreen
import com.ayush.attendie.student.*
import com.ayush.attendie.teacher.*

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN // Bypassing Login for now to test functions! Change to STUDENT to test student side.
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        // --- Student Routes ---
        composable(Routes.STUDENT) {
            StudentDashboardScreen(navController) // Passed the navController here
        }

        composable(Routes.SCAN_QR) {
            ScanQrScreen()
        }

        composable(Routes.ATTENDANCE_HISTORY) {
            AttendanceHistoryScreen()
        }

        composable(Routes.STUDENT_SCHEDULE) {
            StudentScheduleScreen()
        }

        // --- Teacher Routes ---
        composable(Routes.TEACHER) {
            TeacherDashboardScreen(navController)
        }

        composable(Routes.GENERATE_ATTENDANCE) {
            GenerateAttendanceScreen()
        }

        composable(Routes.ATTENDANCE_RECORDS) {
            AttendanceRecordsScreen()
        }

        composable(Routes.SCHEDULE) {
            ScheduleScreen()
        }

        composable(Routes.ANALYTICS) {
            AnalyticsScreen()
        }
    }
}