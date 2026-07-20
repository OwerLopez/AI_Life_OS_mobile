package com.ailifeos.core.network.gemini.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Request/response DTOs for the Gemini generateContent REST endpoint. */

@Serializable
data class GeminiRequest(
    val contents: List<Content>,
    @SerialName("generationConfig") val generationConfig: GenerationConfig? = null,
)

@Serializable
data class Content(
    val parts: List<Part>,
    val role: String? = null,
)

@Serializable
data class Part(val text: String)

@Serializable
data class GenerationConfig(
    val temperature: Double = 0.4,
    @SerialName("maxOutputTokens") val maxOutputTokens: Int = 1024,
)

@Serializable
data class GeminiResponse(
    val candidates: List<Candidate> = emptyList(),
    @SerialName("promptFeedback") val promptFeedback: PromptFeedback? = null,
)

@Serializable
data class Candidate(
    val content: Content? = null,
    @SerialName("finishReason") val finishReason: String? = null,
)

@Serializable
data class PromptFeedback(
    @SerialName("blockReason") val blockReason: String? = null,
)

/** Convenience accessor for the first text chunk of the first candidate. */
fun GeminiResponse.firstText(): String? =
    candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
