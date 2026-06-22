package com.ayush.attendie.data.model

data class AttendanceSession(
    val sessionId: String = "",
    val subjectName: String = "",
    val durationMinutes: Int = 0,
    val active: Boolean = true
)