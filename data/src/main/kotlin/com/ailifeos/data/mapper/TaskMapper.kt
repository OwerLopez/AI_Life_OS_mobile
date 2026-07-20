package com.ailifeos.data.mapper

import com.ailifeos.core.database.entity.TaskEntity
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.model.TaskPriority
import com.ailifeos.domain.model.TaskStatus

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    userId = userId,
    title = title,
    description = description,
    priority = runCatching { TaskPriority.valueOf(priority) }.getOrDefault(TaskPriority.MEDIUM),
    status = runCatching { TaskStatus.valueOf(status) }.getOrDefault(TaskStatus.PENDING),
    deadline = deadline,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced,
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    userId = userId,
    title = title,
    description = description,
    priority = priority.name,
    status = status.name,
    deadline = deadline,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced,
)
