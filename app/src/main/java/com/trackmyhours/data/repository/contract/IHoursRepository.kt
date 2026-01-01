package com.trackmyhours.data.repository.contract

import com.trackmyhours.domain.LaunchedHoursDto
import kotlinx.coroutines.flow.Flow

interface IHoursRepository {

    fun getAllHours(): Flow<List<LaunchedHoursDto>>

    fun getHourById(id: Int): Flow<LaunchedHoursDto?>

    suspend fun upsertHour(launchedHours: LaunchedHoursDto)

    suspend fun deleteHour(launchedHours: LaunchedHoursDto)
}