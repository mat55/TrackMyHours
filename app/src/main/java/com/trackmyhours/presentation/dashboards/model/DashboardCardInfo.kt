package com.trackmyhours.presentation.dashboards.model

import androidx.compose.ui.graphics.Color


data class DashboardCardInfo(
    val icon: Int,
    val iconBackgroundColor: Color,
    val iconTint: Color,
    val title: String,
    val value: String
)
