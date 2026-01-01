package com.trackmyhours.presentation.absence.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trackmyhours.data.repository.contract.IAbsenceRepository
import com.trackmyhours.domain.AbsenceDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AbsenceViewModel @Inject constructor(
    private val absenceRepository: IAbsenceRepository
) : ViewModel() {

    val absenceList = absenceRepository.getAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    fun getAbsence(id: Int?): Flow<AbsenceDto?> =
        if (id == null) flowOf(null) else absenceRepository.getAbsenceById(id)

    fun upsertAbsence(absence: AbsenceDto) {
        viewModelScope.launch {
            absenceRepository.upsertAbsences(absence)
        }
    }
}