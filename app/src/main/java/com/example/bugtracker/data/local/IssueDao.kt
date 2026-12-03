package com.example.bugtracker.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface IssueDao {

    @Query("SELECT * FROM issues WHERE syncState != 'PENDING_DELETE' ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<IssueEntity>>

    @Query("SELECT * FROM issues WHERE syncState IN ('PENDING_CREATE','PENDING_UPDATE','PENDING_DELETE')")
    suspend fun getUnsynced(): List<IssueEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(issue: IssueEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(issues: List<IssueEntity>)

    @Delete
    suspend fun delete(issue: IssueEntity)
}