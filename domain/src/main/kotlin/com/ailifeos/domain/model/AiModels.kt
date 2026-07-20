package com.ailifeos.domain.model

/** Whether the AI provider has a usable API key configured. */
enum class AiConfigState { CONFIGURED, NOT_CONFIGURED }

/** Structured output of an AI enrichment pass over a note. */
data class AiNoteInsight(
    val summary: String,
    val category: String,
    val tags: List<String>,
)
