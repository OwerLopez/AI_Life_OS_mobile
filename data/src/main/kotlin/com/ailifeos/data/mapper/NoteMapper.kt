package com.ailifeos.data.mapper

import com.ailifeos.core.database.entity.NoteEntity
import com.ailifeos.domain.model.Note

fun NoteEntity.toDomain(): Note = Note(
    id = id,
    userId = userId,
    title = title,
    content = content,
    category = category,
    tags = tags,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced,
)

fun Note.toEntity(): NoteEntity = NoteEntity(
    id = id,
    userId = userId,
    title = title,
    content = content,
    category = category,
    tags = tags,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced,
)
