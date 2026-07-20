package com.ailifeos.domain.usecase.note

import com.ailifeos.domain.model.Note
import com.ailifeos.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Streams a single note by id, or null if it no longer exists. */
class ObserveNoteUseCase @Inject constructor(
    private val repository: NoteRepository,
) {
    operator fun invoke(noteId: String): Flow<Note?> = repository.observeNote(noteId)
}
