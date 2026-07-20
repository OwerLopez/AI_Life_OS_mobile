package com.ailifeos.domain.usecase.ai

import com.ailifeos.core.common.result.AppResult
import com.ailifeos.domain.repository.AiRepository
import javax.inject.Inject

/** Summarizes arbitrary text via the AI provider. */
class SummarizeTextUseCase @Inject constructor(
    private val repository: AiRepository,
) {
    suspend operator fun invoke(text: String): AppResult<String> {
        if (text.isBlank()) {
            return AppResult.Error(IllegalArgumentException("Escribe un texto para resumir."))
        }
        return repository.summarize(text)
    }
}
