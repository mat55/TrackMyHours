package com.trackmyhours.data.repository

import com.trackmyhours.data.db.dao.AbsenceDao
import com.trackmyhours.data.db.entity.toAbsenceDto
import com.trackmyhours.data.repository.contract.IAbsenceRepository
import com.trackmyhours.domain.AbsenceDto
import com.trackmyhours.domain.toAbsenceEntity
import com.trackmyhours.utils.mapAll
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AbsenceRepository @Inject constructor(
    private val absenceDao: AbsenceDao
) : IAbsenceRepository {

    override fun getAll(): Flow<List<AbsenceDto>> = absenceDao.getAll().mapAll { it.toAbsenceDto() }

    override fun getAbsenceById(id: Int): Flow<AbsenceDto?> =
        absenceDao.getById(id).map { it?.toAbsenceDto() }

    override suspend fun upsertAbsences(absence: AbsenceDto) {
        absenceDao.insertOrUpdate(absence.toAbsenceEntity())
    }
}