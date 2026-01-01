package com.trackmyhours.domain

import com.trackmyhours.data.db.entity.AbsenceEntity

data class AbsenceDto (
    val id: Int,
    val startDate: String,
    val endDate: String,
    val type: String,
    val reason: String
)


fun AbsenceDto.toAbsenceEntity(): AbsenceEntity = AbsenceEntity(
    id = id,
    startDate = startDate,
    endDate = endDate,
    type = type,
    reason = reason
)