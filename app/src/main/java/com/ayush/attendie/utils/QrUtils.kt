package com.ayush.attendie.utils

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

@Composable
fun QrCodeView(content: String, sizePx: Int = 512) {
    // remember() ensures we only recalculate the QR if the 'content' (sessionId) changes
    val bitmap = remember(content) {
        try {
            val writer = QRCodeWriter()
            val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, sizePx, sizePx)
            val bmp = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.RGB_565)

            for (x in 0 until sizePx) {
                for (y in 0 until sizePx) {
                    bmp.setPixel(x, y, if (bitMatrix[x, y]) Color.BLACK else Color.WHITE)
                }
            }
            bmp.asImageBitmap()
        } catch (e: Exception) {
            // Fallback empty bitmap if generation fails
            Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.RGB_565).asImageBitmap()
        }
    }

    Image(
        bitmap = bitmap,
        contentDescription = "Attendance QR Code",
        modifier = Modifier.size(250.dp),
        filterQuality = FilterQuality.None // Keeps the QR pixels sharp, no blurring
    )
}