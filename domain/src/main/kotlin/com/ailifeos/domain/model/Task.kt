package com.ailifeos.domain.model

/** A user task with priority, completion status and an optional deadline. */
data class Task(
    val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val priority: TaskPriority,
    val status: TaskStatus,
    val deadline: Long?,
    val createdAt: Long,
    val updatedAt: Long,
    val isSynced: Boolean = false,
)

enum class TaskPriority { LOW, MEDIUM, HIGH }

enum class TaskStatus { PENDING, COMPLETED }
