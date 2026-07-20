package com.ailifeos.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Room representation of a task. Priority/status are stored as their enum names. */
@Entity(
    tableName = "tasks",
    indices = [Index("userId"), Index("status"), Index("deadline")],
)
data class TaskEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val deadline: Long?,
    val createdAt: Long,
    val updatedAt: Long,
    val isSynced: Boolean,
)
