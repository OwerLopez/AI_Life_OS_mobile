package com.ailifeos.domain.usecase.ai

import com.ailifeos.core.common.result.AppResult
import com.ailifeos.domain.model.AiNoteInsight
import com.ailifeos.domain.repository.AiRepository
import javax.inject.Inject

/**
 * Asks the AI provider to summarize, categorize and tag a note's contents.
 * Returns an [AppResult.Error] (never a fabricated insight) when the provider is
 * unavailable or unconfigured.
 */
class EnrichNoteUseCase @Inject constructor(
    private val repository: AiRepository,
) {
    suspend operator fun invoke(title: String, content: String): AppResult<AiNoteInsight> {
        if (title.isBlank() && content.isBlank()) {
            return AppResult.Error(IllegalArgumentException("Aún no hay nada que analizar."))
        }
        return repository.enrich(title, content)
    }
}
