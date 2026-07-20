package com.ailifeos.domain.repository

import com.ailifeos.domain.model.User
import kotlinx.coroutines.flow.Flow

/** Real authentication contract, backed by Firebase Auth in the data layer. */
interface AuthRepository {

    /** Emits the current [User] or null whenever the auth state changes. */
    val authState: Flow<User?>

    /** The currently signed-in user id, or null if signed out. */
    fun currentUserId(): String?

    suspend fun signIn(email: String, password: String): Result<User>

    suspend fun signUp(email: String, password: String, displayName: String): Result<User>

    /** Signs in with a Google ID token obtained via Credential Manager. */
    suspend fun signInWithGoogle(idToken: String): Result<User>

    suspend fun signOut()
}
