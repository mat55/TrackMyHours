package com.trackmyhours.data.repository.contract

import com.trackmyhours.domain.AbsenceDto
import kotlinx.coroutines.flow.Flow

interface IAbsenceRepository {

    fun getAll(): Flow<List<AbsenceDto>>

    fun getAbsenceById(id: Int): Flow<AbsenceDto?>

    suspend fun upsertAbsences(absence: AbsenceDto)
}