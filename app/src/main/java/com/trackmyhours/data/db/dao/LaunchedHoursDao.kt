package com.trackmyhours.data.db.dao

import androidx.room.Dao
import androidx.room.Query
import com.trackmyhours.data.db.entity.LaunchedHoursEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class LaunchedHoursDao : AppDao<LaunchedHoursEntity>() {

    @Query("SELECT * FROM ${LaunchedHoursEntity.TABLE_NAME}")
    abstract fun getAll(): Flow<List<LaunchedHoursEntity>>

    @Query(
        "SELECT * FROM ${LaunchedHoursEntity.TABLE_NAME} " +
                "WHERE ${LaunchedHoursEntity.COLUMN_ID} = :id LIMIT 1"
    )
    abstract fun getById(id: Int): Flow<LaunchedHoursEntity?>
}