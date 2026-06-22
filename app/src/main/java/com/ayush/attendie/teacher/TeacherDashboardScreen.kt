package com.ayush.attendie.teacher

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ayush.attendie.navigation.Routes

@Composable
fun TeacherDashboardScreen(
    navController: NavController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Teacher Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                navController.navigate(Routes.GENERATE_ATTENDANCE)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Attendance")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                navController.navigate(Routes.ATTENDANCE_RECORDS)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Attendance Records")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                navController.navigate(Routes.SCHEDULE)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Schedule")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                navController.navigate(Routes.ANALYTICS)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Analytics")
        }
    }
}