package com.trackmyhours.data.db.dao

import androidx.room.Dao
import androidx.room.Query
import com.trackmyhours.data.db.entity.AbsenceEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class AbsenceDao : AppDao<AbsenceEntity>() {

    @Query("SELECT * FROM ${AbsenceEntity.TABLE_NAME}")
    abstract fun getAll(): Flow<List<AbsenceEntity>>

    @Query(
        "SELECT * FROM ${AbsenceEntity.TABLE_NAME} " +
                "WHERE ${AbsenceEntity.COLUMN_ID} = :id LIMIT 1"
    )
    abstract fun getById(id: Int): Flow<AbsenceEntity?>
}