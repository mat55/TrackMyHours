package com.trackmyhours.presentation.hours.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trackmyhours.data.repository.contract.IHoursRepository
import com.trackmyhours.domain.LaunchedHoursDto
import com.trackmyhours.presentation.hours.model.HoursUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HoursViewModel @Inject constructor(
    private val repository: IHoursRepository
) : ViewModel() {

    val uiState: StateFlow<HoursUiState> =
        repository.getAllHours()
            .map { list -> HoursUiState(isLoading = false, hours = list) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = HoursUiState(isLoading = true)
            )

    fun getHour(id: Int?): Flow<LaunchedHoursDto?> =
        if (id == null) flowOf(null) else repository.getHourById(id)

    fun upsertHour(launchedHours: LaunchedHoursDto) {
        viewModelScope.launch {
            repository.upsertHour(launchedHours)
        }
    }

    fun deleteHour(launchedHours: LaunchedHoursDto) {
        viewModelScope.launch {
            repository.deleteHour(launchedHours)
        }
    }
}