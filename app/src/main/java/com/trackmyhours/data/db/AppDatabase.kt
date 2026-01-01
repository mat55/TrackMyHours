package com.trackmyhours.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.trackmyhours.data.db.dao.AbsenceDao
import com.trackmyhours.data.db.dao.LaunchedHoursDao
import com.trackmyhours.data.db.entity.AbsenceEntity
import com.trackmyhours.data.db.entity.LaunchedHoursEntity

@Database(
    entities = [
        LaunchedHoursEntity::class,
        AbsenceEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun launchedHoursDao(): LaunchedHoursDao
    abstract fun absenceDao(): AbsenceDao
}