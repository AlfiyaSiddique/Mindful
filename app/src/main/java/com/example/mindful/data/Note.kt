package com.example.mindful.data

// Simple data class for a note tailored to Roll No 68
data class Note(
    val id: Int = 0,
    val title: String,
    val description: String,
    val imagePath: String?,
    val date: Long,
    val noteType: String?
)
