package com.ailifeos.domain.usecase.ai

import com.ailifeos.core.common.result.AppResult
import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.repository.AiRepository
import com.ailifeos.domain.repository.NoteRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 * Produces an AI summary ("brain digest") of the user's most recent notes. Returns
 * an error when AI is not configured or there is nothing to summarize — never a
 * fabricated digest.
 */
class GenerateNotesDigestUseCase @Inject constructor(
    private val aiRepository: AiRepository,
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(userId: String, maxNotes: Int = 10): AppResult<String> {
        if (aiRepository.configState() != AiConfigState.CONFIGURED) {
            return AppResult.Error(IllegalStateException("La IA no está configurada."))
        }
        val notes = noteRepository.observeNotes(userId).first().take(maxNotes)
        if (notes.isEmpty()) {
            return AppResult.Error(IllegalStateException("Aún no hay notas para resumir."))
        }
        val combined = notes.joinToString("\n\n") { "• ${it.title}: ${it.content}" }
        return aiRepository.summarize(combined)
    }
}
