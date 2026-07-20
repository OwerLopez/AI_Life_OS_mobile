package com.ailifeos.core.database.di

import android.content.Context
import androidx.room.Room
import com.ailifeos.core.database.AILifeDatabase
import com.ailifeos.core.database.dao.NoteDao
import com.ailifeos.core.database.dao.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AILifeDatabase =
        Room.databaseBuilder(context, AILifeDatabase::class.java, AILifeDatabase.NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideNoteDao(db: AILifeDatabase): NoteDao = db.noteDao()

    @Provides
    fun provideTaskDao(db: AILifeDatabase): TaskDao = db.taskDao()
}
