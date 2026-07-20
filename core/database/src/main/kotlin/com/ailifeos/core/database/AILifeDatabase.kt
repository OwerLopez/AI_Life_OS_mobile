package com.ailifeos.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.ailifeos.core.database.converter.Converters
import com.ailifeos.core.database.dao.NoteDao
import com.ailifeos.core.database.dao.TaskDao
import com.ailifeos.core.database.entity.NoteEntity
import com.ailifeos.core.database.entity.TaskEntity

@Database(
    entities = [NoteEntity::class, TaskEntity::class],
    version = 1,
    exportSchema = false,
)
@TypeConverters(Converters::class)
abstract class AILifeDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun taskDao(): TaskDao

    companion object {
        const val NAME = "ailifeos.db"
    }
}
