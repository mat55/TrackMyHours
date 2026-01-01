package com.trackmyhours.di

import com.trackmyhours.data.repository.AbsenceRepository
import com.trackmyhours.data.repository.HoursRepository
import com.trackmyhours.data.repository.contract.IAbsenceRepository
import com.trackmyhours.data.repository.contract.IHoursRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindHoursRepository(hoursRepository: HoursRepository): IHoursRepository

    @Binds
    @Singleton
    abstract fun bindAbsenceRepository(absenceRepository: AbsenceRepository): IAbsenceRepository
}