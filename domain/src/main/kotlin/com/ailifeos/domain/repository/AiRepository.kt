package com.ailifeos.domain.repository

import com.ailifeos.core.common.result.AppResult
import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.model.AiNoteInsight

/**
 * Contract for AI enrichment. Implemented against a real provider (Gemini).
 * When no API key is configured, [configState] returns [AiConfigState.NOT_CONFIGURED]
 * and the app surfaces that state instead of fabricating a response.
 */
interface AiRepository {

    suspend fun configState(): AiConfigState

    suspend fun summarize(content: String): AppResult<String>

    suspend fun enrich(title: String, content: String): AppResult<AiNoteInsight>
}
