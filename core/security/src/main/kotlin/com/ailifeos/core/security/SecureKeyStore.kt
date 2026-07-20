package com.ailifeos.core.security

import kotlinx.coroutines.flow.Flow

/**
 * Secure, at-rest storage for sensitive credentials (e.g. a user-supplied AI API
 * key entered in Settings). Backed by Android's EncryptedSharedPreferences.
 * API keys are NEVER hard-coded; they come either from local.properties at build
 * time or from this encrypted store at runtime.
 */
interface SecureKeyStore {

    /** Emits the current Gemini API key (empty string when none is stored). */
    val geminiApiKey: Flow<String>

    suspend fun setGeminiApiKey(key: String)

    suspend fun getGeminiApiKey(): String

    suspend fun clear()
}
