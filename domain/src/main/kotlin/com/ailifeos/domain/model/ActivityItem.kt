package com.ailifeos.domain.model

/** A unified recent-activity entry shown on the dashboard, sourced from notes and tasks. */
data class ActivityItem(
    val id: String,
    val title: String,
    val type: ActivityType,
    val timestamp: Long,
)

enum class ActivityType { NOTE, TASK }
