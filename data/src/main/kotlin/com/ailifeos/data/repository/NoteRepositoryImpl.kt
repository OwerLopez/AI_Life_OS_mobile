package com.ailifeos.data.repository

import com.ailifeos.core.common.dispatchers.IoDispatcher
import com.ailifeos.core.database.dao.NoteDao
import com.ailifeos.data.mapper.toDomain
import com.ailifeos.data.mapper.toEntity
import com.ailifeos.domain.model.Note
import com.ailifeos.domain.repository.NoteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Offline-first note repository: Room is the single source of truth. All reads are
 * reactive Flows so the UI updates automatically; writes go to the local DB first
 * and are marked unsynced for a later [com.ailifeos.data] sync pass.
 */
@Singleton
class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : NoteRepository {

    override fun observeNotes(userId: String): Flow<List<Note>> =
        noteDao.observeByUser(userId).map { list -> list.map { it.toDomain() } }

    override fun observeNote(noteId: String): Flow<Note?> =
        noteDao.observeById(noteId).map { it?.toDomain() }

    override suspend fun getById(noteId: String): Note? = withContext(ioDispatcher) {
        noteDao.getById(noteId)?.toDomain()
    }

    override fun searchNotes(userId: String, query: String): Flow<List<Note>> =
        noteDao.search(userId, query).map { list -> list.map { it.toDomain() } }

    override suspend fun upsert(note: Note) = withContext(ioDispatcher) {
        noteDao.upsert(note.toEntity())
    }

    override suspend fun delete(noteId: String) = withContext(ioDispatcher) {
        noteDao.deleteById(noteId)
    }

    override suspend fun countByUser(userId: String): Int = withContext(ioDispatcher) {
        noteDao.countByUser(userId)
    }

    override suspend fun getUnsynced(userId: String): List<Note> = withContext(ioDispatcher) {
        noteDao.getUnsynced(userId).map { it.toDomain() }
    }

    override suspend fun markSynced(ids: List<String>) = withContext(ioDispatcher) {
        if (ids.isNotEmpty()) noteDao.markSynced(ids)
    }
}
