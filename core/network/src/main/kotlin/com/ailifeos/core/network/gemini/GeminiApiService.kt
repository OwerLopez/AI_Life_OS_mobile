package com.ailifeos.core.network.gemini

import com.ailifeos.core.network.gemini.model.GeminiRequest
import com.ailifeos.core.network.gemini.model.GeminiResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * Retrofit contract for Google's Generative Language (Gemini) REST API.
 * The API key is passed per-call as the `x-goog-api-key` header (kept out of the
 * URL to avoid leaking it into logs).
 */
interface GeminiApiService {

    @POST("v1beta/models/{model}:generateContent")
    suspend fun generateContent(
        @Path("model") model: String,
        @Header("x-goog-api-key") apiKey: String,
        @Body request: GeminiRequest,
    ): GeminiResponse

    companion object {
        const val BASE_URL = "https://generativelanguage.googleapis.com/"
        // "gemini-1.5-flash" was retired by Google; "-latest" always resolves to the
        // current recommended fast model for the v1beta API, avoiding stale-model 404s.
        const val DEFAULT_MODEL = "gemini-flash-latest"
    }
}
