package com.ayush.attendie.student

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ayush.attendie.navigation.Routes

@Composable
fun StudentDashboardScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Student Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                // Assuming you have SCAN_QR defined in your Routes.kt
                navController.navigate(Routes.SCAN_QR)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Scan QR Code")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                // Assuming you have ATTENDANCE_HISTORY defined in your Routes.kt
                navController.navigate(Routes.ATTENDANCE_HISTORY)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Attendance History")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                // Assuming you have STUDENT_SCHEDULE defined in your Routes.kt
                navController.navigate(Routes.STUDENT_SCHEDULE)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("My Schedule")
        }
    }
}