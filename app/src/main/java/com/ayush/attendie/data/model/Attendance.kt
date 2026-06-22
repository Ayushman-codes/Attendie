package com.ayush.attendie.data.model

data class Attendance(
    val studentId: String = "",
    val subjectId: String = "",
    val date: Long = 0L,
    val status: Boolean = false
)