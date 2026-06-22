package com.ayush.attendie.student

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.ayush.attendie.utils.QrCodeAnalyzer

@Composable
fun ScanQrScreen() {
    val context = LocalContext.current
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current

    // State to track if we have camera permission
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    // Launcher to request permission
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted ->
            hasCameraPermission = granted
        }
    )

    // Ask for permission as soon as the screen opens if we don't have it
    LaunchedEffect(key1 = true) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    var manualSessionId by remember { mutableStateOf("") }
    var scanResult by remember { mutableStateOf<String?>(null) }

    // The Camera Controller (Modern CameraX API)
    val cameraController = remember {
        LifecycleCameraController(context).apply {
            bindToLifecycle(lifecycleOwner)

            // --- Attach the Analyzer ---
            setImageAnalysisAnalyzer(
                ContextCompat.getMainExecutor(context),
                QrCodeAnalyzer { decodedResult ->
                    // This block triggers the instant ZXing finds a QR code!
                    scanResult = decodedResult
                }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Mark Attendance",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Point your camera at the teacher's QR code",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- CAMERA PREVIEW ---
        if (hasCameraPermission) {
            Box(
                modifier = Modifier
                    .size(250.dp) // Same size as the Teacher's QR code!
            ) {
                AndroidView(
                    factory = { ctx ->
                        PreviewView(ctx).apply {
                            controller = cameraController
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        } else {
            // Fallback UI if permission is denied
            Box(
                modifier = Modifier.size(250.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Camera Permission Required", color = Color.Red)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text("OR", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = manualSessionId,
            onValueChange = { manualSessionId = it },
            label = { Text("Enter Session ID manually") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { scanResult = manualSessionId },
            modifier = Modifier.fillMaxWidth(),
            enabled = manualSessionId.isNotBlank()
        ) {
            Text("Submit Attendance")
        }

        scanResult?.let {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Successfully marked present for session:\n$it",
                color = Color(0xFF4CAF50),
                textAlign = TextAlign.Center
            )
        }
    }
}