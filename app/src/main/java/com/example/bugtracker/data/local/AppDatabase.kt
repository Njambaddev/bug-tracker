package com.example.bugtracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

class Converters {
    @TypeConverter fun fromPriority(p: Priority): String = p.name
    @TypeConverter fun toPriority(s: String): Priority = Priority.valueOf(s)
    @TypeConverter fun fromStatus(s: Status): String = s.name
    @TypeConverter fun toStatus(s: String): Status = Status.valueOf(s)
    @TypeConverter fun fromSyncState(s: SyncState): String = s.name
    @TypeConverter fun toSyncState(s: String): SyncState = SyncState.valueOf(s)
}

@Database(entities = [IssueEntity::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun issueDao(): IssueDao
}