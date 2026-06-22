package com.ayush.attendie.teacher

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ayush.attendie.utils.QrCodeView
import kotlinx.coroutines.delay
import java.util.UUID

@Composable
fun GenerateAttendanceScreen() {

    val subjects = listOf(
        "Java",
        "DBMS",
        "React"
    )

    var selectedSubject by remember { mutableStateOf(subjects[0]) }
    var duration by remember { mutableStateOf(5) }
    var sessionCreated by remember { mutableStateOf(false) }
    var sessionId by remember { mutableStateOf("") }

    // --- NEW: Timer State ---
    var refreshTimer by remember { mutableIntStateOf(30) }

    // --- NEW: The Auto-Refresh Loop ---
    LaunchedEffect(sessionCreated) {
        if (sessionCreated) {
            while (true) {
                delay(1000L) // Wait exactly 1 second
                if (refreshTimer > 0) {
                    refreshTimer--
                } else {
                    // Time's up! Generate a new session ID to defeat screenshot sharing
                    sessionId = UUID.randomUUID().toString()
                    refreshTimer = 30 // Reset the clock

                    // Note: When we attach Firebase, this is exactly where
                    // we will push the NEW sessionId to the database!
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Generate Attendance",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Select Subject")

        subjects.forEach { subject ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedSubject == subject,
                    onClick = { selectedSubject = subject }
                )
                Text(subject)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Attendance Duration")

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = duration == 2,
                onClick = { duration = 2 }
            )
            Text("2 min")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(
                selected = duration == 5,
                onClick = { duration = 5 }
            )
            Text("5 min")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                sessionId = UUID.randomUUID().toString()
                refreshTimer = 30 // Start the clock at 30 seconds
                sessionCreated = true
            },
            enabled = !sessionCreated // Disable button once started
        ) {
            Text(if (sessionCreated) "Attendance Running" else "Start Attendance")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (sessionCreated) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Attendance Session Active",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF4CAF50) // Green indicator
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Subject: $selectedSubject")
                Text("Duration: $duration min")

                Spacer(modifier = Modifier.height(8.dp))

                // --- NEW: Visual Timer ---
                Text(
                    text = "QR Refreshes in: $refreshTimer s",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (refreshTimer <= 5) Color.Red else Color.Black
                )

                Spacer(modifier = Modifier.height(16.dp))

                // The QrCodeView will automatically redraw itself the instant
                // the LaunchedEffect loop changes the 'sessionId' variable!
                QrCodeView(content = sessionId)

                Spacer(modifier = Modifier.height(8.dp))
                Text("ID: ${sessionId.take(8)}...", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
    }
}