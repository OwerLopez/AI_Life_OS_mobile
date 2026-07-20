package com.ailifeos.data.repository

import com.ailifeos.domain.model.User
import com.ailifeos.domain.repository.AuthRepository
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/** Real authentication backed by Firebase Auth (email/password). */
@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
) : AuthRepository {

    override val authState: Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            trySend(auth.currentUser?.toDomain())
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    override fun currentUserId(): String? = firebaseAuth.currentUser?.uid

    override suspend fun signIn(email: String, password: String): Result<User> = runCatching {
        val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
        result.user?.toDomain() ?: error("No se pudo iniciar sesión.")
    }.recoverAuthError()

    override suspend fun signInWithGoogle(idToken: String): Result<User> = runCatching {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val result = firebaseAuth.signInWithCredential(credential).await()
        result.user?.toDomain() ?: error("No se pudo iniciar sesión con Google.")
    }.recoverAuthError()

    override suspend fun signUp(
        email: String,
        password: String,
        displayName: String,
    ): Result<User> = runCatching {
        val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
        val user = result.user ?: error("No se pudo crear la cuenta.")
        user.updateProfile(
            UserProfileChangeRequest.Builder().setDisplayName(displayName).build(),
        ).await()
        user.toDomain(overrideName = displayName)
    }.recoverAuthError()

    /** Translates Firebase Auth's English exception messages to Spanish. */
    private fun Result<User>.recoverAuthError(): Result<User> = recoverCatching { throwable ->
        val message = when (throwable) {
            is FirebaseAuthInvalidCredentialsException -> "Correo o contraseña incorrectos."
            is FirebaseAuthInvalidUserException -> "No existe una cuenta con ese correo."
            is FirebaseAuthUserCollisionException -> "Ya existe una cuenta con ese correo."
            is FirebaseAuthWeakPasswordException -> "La contraseña es muy débil."
            is FirebaseNetworkException -> "Sin conexión. Verifica tu internet."
            else -> throw throwable
        }
        throw IllegalStateException(message, throwable)
    }

    override suspend fun signOut() {
        firebaseAuth.signOut()
    }

    private fun FirebaseUser.toDomain(overrideName: String? = null) = User(
        uid = uid,
        email = email.orEmpty(),
        displayName = overrideName ?: displayName,
        photoUrl = photoUrl?.toString(),
        isEmailVerified = isEmailVerified,
    )
}
