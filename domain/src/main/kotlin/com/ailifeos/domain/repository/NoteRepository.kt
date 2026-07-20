package com.ailifeos.domain.repository

import com.ailifeos.domain.model.Note
import kotlinx.coroutines.flow.Flow

/** Contract for note persistence. Implemented in the data layer (offline-first). */
interface NoteRepository {

    fun observeNotes(userId: String): Flow<List<Note>>

    fun observeNote(noteId: String): Flow<Note?>

    suspend fun getById(noteId: String): Note?

    fun searchNotes(userId: String, query: String): Flow<List<Note>>

    suspend fun upsert(note: Note)

    suspend fun delete(noteId: String)

    suspend fun countByUser(userId: String): Int

    suspend fun getUnsynced(userId: String): List<Note>

    suspend fun markSynced(ids: List<String>)
}
