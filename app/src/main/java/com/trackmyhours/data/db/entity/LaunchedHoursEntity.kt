package com.trackmyhours.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.trackmyhours.domain.LaunchedHoursDto

@Entity(
    tableName = LaunchedHoursEntity.TABLE_NAME,
    indices = [Index(value = [LaunchedHoursEntity.COLUMN_ID])]
)
data class LaunchedHoursEntity(
    @ColumnInfo(name = COLUMN_ID) @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = COLUMN_DAY) val day: String,
    @ColumnInfo(name = COLUMN_DATE) val date: String,
    @ColumnInfo(name = COLUMN_ACTIVITY) val activity: String,
    @ColumnInfo(name = COLUMN_START_DATE) val startDate: String,
    @ColumnInfo(name = COLUMN_END_DATE) val endDate: String,
    @ColumnInfo(name = COLUMN_INTERVAL_TIME) val intervalTime: String,
    @ColumnInfo(name = COLUMN_COMMENTS) val comments: String
) {
    companion object {
        const val TABLE_NAME = "launched_hours"
        const val COLUMN_ID = "id"
        const val COLUMN_DAY = "day"
        const val COLUMN_DATE = "date"
        const val COLUMN_ACTIVITY = "activity"
        const val COLUMN_START_DATE = "start_date"
        const val COLUMN_END_DATE = "end_date"
        const val COLUMN_INTERVAL_TIME = "interval_time"
        const val COLUMN_COMMENTS = "comments"
    }
}

fun LaunchedHoursEntity.toLaunchedHoursDto(): LaunchedHoursDto = LaunchedHoursDto(
    id = id,
    day = day,
    date = date,
    activity = activity,
    startDate = startDate,
    endDate = endDate,
    intervalTime = intervalTime,
    comments = comments
)