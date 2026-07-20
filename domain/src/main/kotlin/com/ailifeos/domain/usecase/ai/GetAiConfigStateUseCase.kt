package com.ailifeos.domain.usecase.ai

import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.repository.AiRepository
import javax.inject.Inject

/** Reports whether an AI API key is configured, so the UI can show real state. */
class GetAiConfigStateUseCase @Inject constructor(
    private val repository: AiRepository,
) {
    suspend operator fun invoke(): AiConfigState = repository.configState()
}
