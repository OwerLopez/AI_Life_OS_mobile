package com.ailifeos.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ailifeos.app.SessionState
import com.ailifeos.app.ui.MainScaffold
import com.ailifeos.app.ui.WelcomeScreen
import com.ailifeos.feature.aiassistant.AiAssistantRoute
import com.ailifeos.feature.auth.LoginRoute
import com.ailifeos.feature.auth.RegisterRoute
import com.ailifeos.feature.notes.editor.NoteEditorRoute
import com.ailifeos.feature.settings.SettingsRoute

/**
 * Root navigator. Switches between the auth flow and the main shell based on the
 * session, and hosts the full-screen routes that sit above the bottom bar.
 */
@Composable
fun AiLifeNavHost(session: SessionState) {
    val navController = rememberNavController()

    // React to session changes (login/logout) by swapping graphs at the root.
    // popUpTo targets the NavHost's own graph id — the correct way to clear the
    // entire back stack in Navigation-Compose (a literal 0 matches no real node).
    LaunchedEffect(session) {
        when (session) {
            SessionState.Authenticated ->
                navController.navigate(Routes.MAIN) {
                    popUpTo(navController.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            SessionState.Unauthenticated ->
                navController.navigate(Routes.AUTH_GRAPH) {
                    popUpTo(navController.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            SessionState.Loading -> Unit
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (session == SessionState.Authenticated) Routes.MAIN else Routes.AUTH_GRAPH,
    ) {
        navigation(startDestination = Routes.WELCOME, route = Routes.AUTH_GRAPH) {
            composable(Routes.WELCOME) {
                WelcomeScreen(
                    onGetStarted = { navController.navigate(Routes.REGISTER) },
                    onAlreadyHaveAccount = { navController.navigate(Routes.LOGIN) },
                )
            }
            composable(Routes.LOGIN) {
                LoginRoute(onNavigateToRegister = { navController.navigate(Routes.REGISTER) })
            }
            composable(Routes.REGISTER) {
                RegisterRoute(onNavigateBack = { navController.popBackStack() })
            }
        }

        composable(Routes.MAIN) {
            MainScaffold(
                onOpenNoteEditor = { noteId -> navController.navigate(Routes.noteEditor(noteId)) },
                onOpenAssistant = { navController.navigate(Routes.ASSISTANT) },
                onOpenSettings = { navController.navigate(Routes.SETTINGS) },
            )
        }

        composable(
            route = Routes.NOTE_EDITOR_WITH_ARG,
            arguments = listOf(
                navArgument(Routes.ARG_NOTE_ID) {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
            ),
        ) {
            NoteEditorRoute(onDone = { navController.popBackStack() })
        }

        composable(Routes.ASSISTANT) {
            AiAssistantRoute(onNavigateBack = { navController.popBackStack() })
        }

        composable(Routes.SETTINGS) {
            SettingsRoute(onNavigateBack = { navController.popBackStack() })
        }
    }
}
