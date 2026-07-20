package com.ailifeos.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.StickyNote2
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.ui.graphics.vector.ImageVector

/** Route constants for the whole navigation graph. */
object Routes {
    const val AUTH_GRAPH = "auth_graph"
    const val WELCOME = "welcome"
    const val LOGIN = "login"
    const val REGISTER = "register"

    const val MAIN = "main"

    const val HOME = "home"
    const val NOTES = "notes"
    const val TASKS = "tasks"
    const val SEARCH = "search"
    const val PROFILE = "profile"

    const val ASSISTANT = "assistant"
    const val SETTINGS = "settings"

    const val NOTE_EDITOR = "note_editor"
    const val ARG_NOTE_ID = "noteId"
    const val NOTE_EDITOR_WITH_ARG = "$NOTE_EDITOR?$ARG_NOTE_ID={$ARG_NOTE_ID}"

    fun noteEditor(noteId: String? = null): String =
        if (noteId == null) NOTE_EDITOR else "$NOTE_EDITOR?$ARG_NOTE_ID=$noteId"
}

/** The five bottom-navigation tabs. */
enum class TopLevelDestination(val route: String, val label: String, val icon: ImageVector) {
    HOME(Routes.HOME, "Inicio", Icons.Rounded.Home),
    NOTES(Routes.NOTES, "Notas", Icons.Rounded.StickyNote2),
    TASKS(Routes.TASKS, "Tareas", Icons.Rounded.TaskAlt),
    SEARCH(Routes.SEARCH, "Buscar", Icons.Rounded.Search),
    PROFILE(Routes.PROFILE, "Perfil", Icons.Rounded.Person),
}
