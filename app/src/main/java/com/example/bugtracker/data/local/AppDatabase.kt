
package com.example.bugtracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

class Converters {
    @TypeConverter
    fun fromPriority(p: Priority): String = p.name

    @TypeConverter
    fun toPriority(s: String): Priority =
        runCatching { Priority.valueOf(s) }
            .getOrDefault(Priority.MEDIUM)

    @TypeConverter
    fun fromStatus(s: Status): String = s.name

    @TypeConverter
    fun toStatus(s: String): Status =
        runCatching { Status.valueOf(s) }
            .getOrDefault(Status.OPEN)

    @TypeConverter
    fun fromSyncState(s: SyncState): String = s.name

    @TypeConverter
    fun toSyncState(s: String): SyncState =
        runCatching { SyncState.valueOf(s) }
            .getOrDefault(SyncState.PENDING_UPDATE)
}

@Database(entities = [IssueEntity::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun issueDao(): IssueDao
}
