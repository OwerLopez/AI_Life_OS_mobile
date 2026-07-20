package com.ailifeos.domain.model

/**
 * A single captured piece of knowledge in the user's "second brain".
 *
 * @param id Stable UUID generated on the client so notes can be created offline
 *           and later reconciled with the backend without id collisions.
 * @param tags Free-form labels, optionally AI-generated.
 * @param createdAt / updatedAt Epoch milliseconds (UTC).
 */
data class Note(
    val id: String,
    val userId: String,
    val title: String,
    val content: String,
    val category: String,
    val tags: List<String>,
    val createdAt: Long,
    val updatedAt: Long,
    val isSynced: Boolean = false,
)
