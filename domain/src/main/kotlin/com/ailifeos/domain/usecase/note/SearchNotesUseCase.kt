package com.ailifeos.domain.usecase.note

import com.ailifeos.domain.model.Note
import com.ailifeos.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Full-text search over the user's notes. A blank query streams all notes so the
 * UI can reuse a single flow for both the idle and searching states.
 */
class SearchNotesUseCase @Inject constructor(
    private val repository: NoteRepository,
) {
    operator fun invoke(userId: String, query: String): Flow<List<Note>> =
        if (query.isBlank()) {
            repository.observeNotes(userId)
        } else {
            repository.searchNotes(userId, query.trim())
        }
}
