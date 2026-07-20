package com.ailifeos.data.repository

import com.ailifeos.core.common.dispatchers.IoDispatcher
import com.ailifeos.domain.model.Note
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.repository.NoteRepository
import com.ailifeos.domain.repository.SyncRepository
import com.ailifeos.domain.repository.TaskRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Cloud backup of unsynced local data using Firestore. Room remains the source of
 * truth; this pushes pending changes to `users/{uid}/notes` and `users/{uid}/tasks`
 * and marks them synced. A pull/merge strategy can extend this later.
 */
@Singleton
class FirestoreSyncRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val noteRepository: NoteRepository,
    private val taskRepository: TaskRepository,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : SyncRepository {

    override suspend fun pushUnsynced(userId: String): Result<Int> = withContext(ioDispatcher) {
        runCatching {
            val notes = noteRepository.getUnsynced(userId)
            val tasks = taskRepository.getUnsynced(userId)

            val userDoc = firestore.collection(USERS).document(userId)
            notes.forEach { note ->
                userDoc.collection(NOTES).document(note.id).set(note.toMap(), SetOptions.merge()).await()
            }
            tasks.forEach { task ->
                userDoc.collection(TASKS).document(task.id).set(task.toMap(), SetOptions.merge()).await()
            }

            noteRepository.markSynced(notes.map { it.id })
            taskRepository.markSynced(tasks.map { it.id })
            notes.size + tasks.size
        }
    }

    private fun Note.toMap(): Map<String, Any?> = mapOf(
        "id" to id,
        "userId" to userId,
        "title" to title,
        "content" to content,
        "category" to category,
        "tags" to tags,
        "createdAt" to createdAt,
        "updatedAt" to updatedAt,
    )

    private fun Task.toMap(): Map<String, Any?> = mapOf(
        "id" to id,
        "userId" to userId,
        "title" to title,
        "description" to description,
        "priority" to priority.name,
        "status" to status.name,
        "deadline" to deadline,
        "createdAt" to createdAt,
        "updatedAt" to updatedAt,
    )

    private companion object {
        const val USERS = "users"
        const val NOTES = "notes"
        const val TASKS = "tasks"
    }
}
