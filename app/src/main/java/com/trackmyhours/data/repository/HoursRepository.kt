package com.trackmyhours.data.repository

import com.trackmyhours.data.db.dao.LaunchedHoursDao
import com.trackmyhours.data.db.entity.toLaunchedHoursDto
import com.trackmyhours.data.repository.contract.IHoursRepository
import com.trackmyhours.domain.LaunchedHoursDto
import com.trackmyhours.domain.toLaunchedHoursEntity
import com.trackmyhours.utils.mapAll
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HoursRepository @Inject constructor(
    private val launchedHoursDao: LaunchedHoursDao
) : IHoursRepository {

    override fun getAllHours(): Flow<List<LaunchedHoursDto>> =
        launchedHoursDao.getAll().mapAll { it.toLaunchedHoursDto() }

    override fun getHourById(id: Int): Flow<LaunchedHoursDto?> =
        launchedHoursDao.getById(id).map { it?.toLaunchedHoursDto() }

    override suspend fun upsertHour(launchedHours: LaunchedHoursDto) {
        launchedHoursDao.insertOrUpdate(launchedHours.toLaunchedHoursEntity())
    }

    override suspend fun deleteHour(launchedHours: LaunchedHoursDto) {
        launchedHoursDao.delete(launchedHours.toLaunchedHoursEntity())
    }
}