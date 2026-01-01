package com.trackmyhours.domain

import com.trackmyhours.data.db.entity.LaunchedHoursEntity
import com.trackmyhours.presentation.hours.model.LaunchedHoursCardInfo

data class LaunchedHoursDto (
    val id: Int = 0,
    val day: String,
    val date: String,
    val activity: String,
    val startDate: String,
    val endDate: String,
    val intervalTime: String,
    val comments: String
)

fun LaunchedHoursDto.toLaunchedHoursEntity(): LaunchedHoursEntity = LaunchedHoursEntity (
    id = id,
    day = day,
    date = date,
    activity = activity,
    startDate = startDate,
    endDate = endDate,
    intervalTime = intervalTime,
    comments = comments
)

fun LaunchedHoursDto.toCardsListInfo(): LaunchedHoursCardInfo = LaunchedHoursCardInfo (
    day = day,
    date = date,
    activity = activity,
    startDate = startDate,
    endDate = endDate,
    intervalTime = intervalTime,
    comments = comments
)