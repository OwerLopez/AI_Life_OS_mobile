package com.ailifeos.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Room representation of a note. Indexed by userId for fast per-user queries. */
@Entity(
    tableName = "notes",
    indices = [Index("userId"), Index("updatedAt")],
)
data class NoteEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val title: String,
    val content: String,
    val category: String,
    @ColumnInfo(name = "tags") val tags: List<String>,
    val createdAt: Long,
    val updatedAt: Long,
    val isSynced: Boolean,
)
