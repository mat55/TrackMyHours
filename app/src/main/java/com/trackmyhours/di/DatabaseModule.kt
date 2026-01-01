package com.trackmyhours.di

import android.content.Context
import androidx.room.Room
import com.trackmyhours.data.db.AppDatabase
import com.trackmyhours.data.db.dao.AbsenceDao
import com.trackmyhours.data.db.dao.LaunchedHoursDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

const val DATABASE_NAME = "trackmyhours_database"

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, DATABASE_NAME).build()
    }

    @Provides
    @Singleton
    fun provideLaunchedHoursDao(appDatabase: AppDatabase): LaunchedHoursDao {
        return appDatabase.launchedHoursDao()
    }

    @Provides
    @Singleton
    fun provideAbsenceDao(appDatabase: AppDatabase): AbsenceDao {
        return appDatabase.absenceDao()
    }
}