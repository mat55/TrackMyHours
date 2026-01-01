package com.trackmyhours.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.trackmyhours.domain.AbsenceDto

@Entity(
    tableName = AbsenceEntity.TABLE_NAME,
    indices = [Index(value = [AbsenceEntity.COLUMN_ID])]
)
data class AbsenceEntity (
    @ColumnInfo(name = COLUMN_ID) @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = COLUMN_START_DATE) val startDate: String,
    @ColumnInfo(name = COLUMN_END_DATE) val endDate: String,
    @ColumnInfo(name = COLUMN_TYPE) val type: String,
    @ColumnInfo(name = COLUMN_REASON) val reason: String
) {
    companion object {
        const val TABLE_NAME = "absences"
        const val COLUMN_ID = "id"
        const val COLUMN_START_DATE = "start_date"
        const val COLUMN_END_DATE = "end_date"
        const val COLUMN_TYPE = "type"
        const val COLUMN_REASON = "reason"
    }
}

fun AbsenceEntity.toAbsenceDto(): AbsenceDto = AbsenceDto(
    id = id,
    startDate = startDate,
    endDate = endDate,
    type = type,
    reason = reason
)