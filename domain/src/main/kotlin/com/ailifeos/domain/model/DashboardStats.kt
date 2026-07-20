package com.ailifeos.domain.model

/** Aggregated, real counts derived from the local database for the Home dashboard. */
data class DashboardStats(
    val totalNotes: Int,
    val pendingTasks: Int,
    val completedTasks: Int,
    val notesThisWeek: Int,
)
