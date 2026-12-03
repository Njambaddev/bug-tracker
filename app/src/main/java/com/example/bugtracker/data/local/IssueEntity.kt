package com.example.bugtracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

enum class Priority { LOW, MEDIUM, HIGH, CRITICAL }
enum class Status { OPEN, IN_PROGRESS, RESOLVED, CLOSED }
enum class SyncState { SYNCED, PENDING_CREATE, PENDING_UPDATE, PENDING_DELETE, FAILED }

@Entity(tableName = "issues")
data class IssueEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val priority: Priority,
    val status: Status = Status.OPEN,
    val createdAt: Long = System.currentTimeMillis(),
    val syncState: SyncState = SyncState.PENDING_CREATE
)