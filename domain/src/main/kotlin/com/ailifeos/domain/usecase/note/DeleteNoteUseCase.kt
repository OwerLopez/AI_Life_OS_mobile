package com.ailifeos.domain.usecase.note

import com.ailifeos.domain.repository.NoteRepository
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(
    private val repository: NoteRepository,
) {
    suspend operator fun invoke(noteId: String) = repository.delete(noteId)
}
