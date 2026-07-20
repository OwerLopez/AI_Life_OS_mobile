package com.ailifeos.data.di

import com.ailifeos.data.repository.AiRepositoryImpl
import com.ailifeos.data.repository.AuthRepositoryImpl
import com.ailifeos.data.repository.FirestoreSyncRepository
import com.ailifeos.data.repository.NoteRepositoryImpl
import com.ailifeos.data.repository.PreferencesRepositoryImpl
import com.ailifeos.data.repository.TaskRepositoryImpl
import com.ailifeos.domain.repository.AiRepository
import com.ailifeos.domain.repository.AuthRepository
import com.ailifeos.domain.repository.NoteRepository
import com.ailifeos.domain.repository.PreferencesRepository
import com.ailifeos.domain.repository.SyncRepository
import com.ailifeos.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindNoteRepository(impl: NoteRepositoryImpl): NoteRepository

    @Binds
    @Singleton
    abstract fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAiRepository(impl: AiRepositoryImpl): AiRepository

    @Binds
    @Singleton
    abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository

    @Binds
    @Singleton
    abstract fun bindSyncRepository(impl: FirestoreSyncRepository): SyncRepository
}
