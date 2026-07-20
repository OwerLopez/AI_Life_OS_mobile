package com.ailifeos.domain.model

/** The authenticated user, mapped from the Firebase Auth account. */
data class User(
    val uid: String,
    val email: String,
    val displayName: String?,
    val photoUrl: String?,
    val isEmailVerified: Boolean,
)
