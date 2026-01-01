package com.trackmyhours.presentation.hours.model

import com.trackmyhours.domain.LaunchedHoursDto

data class HoursUiState(
    val isLoading: Boolean = true,
    val hours: List<LaunchedHoursDto> = emptyList()
)
