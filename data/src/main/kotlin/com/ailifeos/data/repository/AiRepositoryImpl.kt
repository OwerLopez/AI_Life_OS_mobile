package com.ailifeos.data.repository

import com.ailifeos.core.common.dispatchers.IoDispatcher
import com.ailifeos.core.common.result.AppResult
import com.ailifeos.core.common.result.runCatchingResult
import com.ailifeos.core.network.BuildConfig
import com.ailifeos.core.network.gemini.GeminiApiService
import com.ailifeos.core.network.gemini.model.Content
import com.ailifeos.core.network.gemini.model.GeminiRequest
import com.ailifeos.core.network.gemini.model.Part
import com.ailifeos.core.network.gemini.model.firstText
import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.model.AiNoteInsight
import com.ailifeos.domain.repository.AiRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Real AI enrichment against Google Gemini. The API key is the app's own key,
 * bundled at build time via BuildConfig (from local.properties, never committed
 * to source control) — it is a first-party feature included for every user, not
 * something end users configure themselves. If the app was built without a key,
 * the repository reports NOT_CONFIGURED and every call returns an error — it
 * never fabricates a response.
 */
@Singleton
class AiRepositoryImpl @Inject constructor(
    private val api: GeminiApiService,
    private val json: Json,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : AiRepository {

    private fun resolveKey(): String = BuildConfig.GEMINI_API_KEY

    override suspend fun configState(): AiConfigState =
        if (resolveKey().isNotBlank()) AiConfigState.CONFIGURED else AiConfigState.NOT_CONFIGURED

    override suspend fun summarize(content: String): AppResult<String> =
        withContext(ioDispatcher) {
            val key = resolveKey()
            if (key.isBlank()) {
                return@withContext AppResult.Error(IllegalStateException(NOT_CONFIGURED_MESSAGE))
            }
            runCatchingResult {
                val prompt = "Responde siempre en español. Resume la siguiente nota en 2 o 3 " +
                    "oraciones concisas:\n\n$content"
                val response = api.generateContent(
                    model = GeminiApiService.DEFAULT_MODEL,
                    apiKey = key,
                    request = prompt.asRequest(),
                )
                response.firstText()?.trim()
                    ?: error("La IA devolvió una respuesta vacía.")
            }.translateGeminiError()
        }

    override suspend fun enrich(title: String, content: String): AppResult<AiNoteInsight> =
        withContext(ioDispatcher) {
            val key = resolveKey()
            if (key.isBlank()) {
                return@withContext AppResult.Error(IllegalStateException(NOT_CONFIGURED_MESSAGE))
            }
            runCatchingResult {
                val prompt = buildString {
                    appendLine("Organizas una base de conocimiento personal. Responde siempre en español.")
                    appendLine("Analiza la nota y responde ÚNICAMENTE con JSON minificado con esta forma:")
                    appendLine("""{"summary": "...", "category": "...", "tags": ["...","..."]}""")
                    appendLine("Reglas: category es una sola palabra en español; incluye de 3 a 5 " +
                        "etiquetas en minúsculas; summary debe estar en español.")
                    appendLine()
                    appendLine("Título: $title")
                    appendLine("Contenido: $content")
                }
                val response = api.generateContent(
                    model = GeminiApiService.DEFAULT_MODEL,
                    apiKey = key,
                    request = prompt.asRequest(),
                )
                val text = response.firstText()?.let(::stripCodeFences)
                    ?: error("La IA devolvió una respuesta vacía.")
                parseInsight(text)
            }.translateGeminiError()
        }

    private fun String.asRequest() = GeminiRequest(
        contents = listOf(Content(parts = listOf(Part(text = this)))),
    )

    private fun stripCodeFences(raw: String): String =
        raw.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()

    private fun parseInsight(text: String): AiNoteInsight {
        val obj: JsonObject = json.parseToJsonElement(text).jsonObject
        val tags = (obj["tags"] as? JsonArray ?: JsonArray(emptyList()))
            .jsonArray.mapNotNull { it.jsonPrimitive.contentOrNullSafe() }
        return AiNoteInsight(
            summary = obj["summary"]?.jsonPrimitive?.content.orEmpty(),
            category = obj["category"]?.jsonPrimitive?.content?.ifBlank { "General" } ?: "General",
            tags = tags,
        )
    }

    private fun kotlinx.serialization.json.JsonPrimitive.contentOrNullSafe(): String? =
        content.trim().takeIf { it.isNotEmpty() }

    /**
     * Translates network/HTTP failures from the Gemini API into Spanish messages.
     * The message is carried by a *new* exception (not just [AppResult.Error]'s
     * `message` field) because callers read `throwable.message` directly.
     */
    private fun <T> AppResult<T>.translateGeminiError(): AppResult<T> = when (this) {
        is AppResult.Success -> this
        is AppResult.Error -> {
            val message = when (val e = throwable) {
                is HttpException -> when (e.code()) {
                    400 -> "Solicitud inválida a la IA. Intenta reformular el texto."
                    401, 403 -> "No se pudo autenticar con el servicio de IA."
                    404 -> "El modelo de IA no está disponible en este momento."
                    429 -> "Se alcanzó el límite de uso de la IA. Intenta más tarde."
                    in 500..599 -> "El servicio de IA no está disponible. Intenta más tarde."
                    else -> "No se pudo conectar con la IA (código ${e.code()})."
                }
                is IOException -> "Sin conexión a internet. Verifica tu red."
                else -> null
            }
            if (message != null) {
                AppResult.Error(IllegalStateException(message, throwable))
            } else {
                this
            }
        }
    }

    private companion object {
        const val NOT_CONFIGURED_MESSAGE = "El Asistente IA no está disponible en este momento."
    }
}
