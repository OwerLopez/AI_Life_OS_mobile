package com.ailifeos.core.security

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.ailifeos.core.common.dispatchers.IoDispatcher
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EncryptedSecureKeyStore @Inject constructor(
    @ApplicationContext context: Context,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : SecureKeyStore {

    private val prefs: SharedPreferences by lazy {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        EncryptedSharedPreferences.create(
            context,
            FILE_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
        )
    }

    override val geminiApiKey: Flow<String> = callbackFlow {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { p, key ->
            if (key == KEY_GEMINI) trySend(p.getString(KEY_GEMINI, "").orEmpty())
        }
        trySend(prefs.getString(KEY_GEMINI, "").orEmpty())
        prefs.registerOnSharedPreferenceChangeListener(listener)
        awaitClose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }.flowOn(ioDispatcher)

    override suspend fun setGeminiApiKey(key: String) = withContext(ioDispatcher) {
        prefs.edit().putString(KEY_GEMINI, key.trim()).apply()
    }

    override suspend fun getGeminiApiKey(): String = withContext(ioDispatcher) {
        prefs.getString(KEY_GEMINI, "").orEmpty()
    }

    override suspend fun clear(): Unit = withContext(ioDispatcher) {
        prefs.edit().clear().apply()
    }

    private companion object {
        const val FILE_NAME = "ailifeos_secure_prefs"
        const val KEY_GEMINI = "gemini_api_key"
    }
}
