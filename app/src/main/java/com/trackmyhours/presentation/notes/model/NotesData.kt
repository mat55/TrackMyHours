package com.trackmyhours.presentation.notes.model

import androidx.compose.ui.graphics.Color

data class NotesData(
    val id: Int,
    val title: String?,
    val description: String?,
    val date: String,
    val icon: Int,
    val iconBackgroundColor: Color,
    val iconTint: Color
)
