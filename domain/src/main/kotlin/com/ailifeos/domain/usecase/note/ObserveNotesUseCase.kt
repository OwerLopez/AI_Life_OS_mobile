package com.ailifeos.domain.usecase.note

import com.ailifeos.domain.model.Note
import com.ailifeos.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Streams all notes belonging to [userId], newest first (ordering handled by the repo). */
class ObserveNotesUseCase @Inject constructor(
    private val repository: NoteRepository,
) {
    operator fun invoke(userId: String): Flow<List<Note>> = repository.observeNotes(userId)
}
