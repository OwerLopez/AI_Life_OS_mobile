package com.ailifeos.domain.usecase.note

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.Note
import com.ailifeos.domain.repository.NoteRepository
import java.util.UUID
import javax.inject.Inject

/**
 * Creates a new note or updates an existing one. Enforces the invariant that a
 * note must have either a title or content, generates the id/timestamps, and
 * delegates persistence to the repository.
 */
class SaveNoteUseCase @Inject constructor(
    private val repository: NoteRepository,
    private val time: TimeProvider,
) {
    data class Params(
        val id: String? = null,
        val userId: String,
        val title: String,
        val content: String,
        val category: String,
        val tags: List<String>,
    )

    suspend operator fun invoke(params: Params): Result<Note> {
        val title = params.title.trim()
        val content = params.content.trim()
        if (title.isEmpty() && content.isEmpty()) {
            return Result.failure(IllegalArgumentException("La nota necesita un título o contenido."))
        }

        val now = time.now()
        // On update, preserve the original creation time; on create, use now.
        val existing = params.id?.let { repository.getById(it) }
        val createdAt = existing?.createdAt ?: now

        val note = Note(
            id = params.id ?: UUID.randomUUID().toString(),
            userId = params.userId,
            title = title,
            content = content,
            category = params.category.trim().ifEmpty { DEFAULT_CATEGORY },
            tags = params.tags.map { it.trim() }.filter { it.isNotEmpty() }.distinct(),
            createdAt = createdAt,
            updatedAt = now,
            isSynced = false,
        )
        repository.upsert(note)
        return Result.success(note)
    }

    private companion object {
        const val DEFAULT_CATEGORY = "General"
    }
}
