package com.ailifeos.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ailifeos.app.navigation.Routes
import com.ailifeos.app.navigation.TopLevelDestination
import com.ailifeos.core.designsystem.component.BottomBarItem
import com.ailifeos.core.designsystem.component.GlassBottomBar
import com.ailifeos.core.designsystem.component.GradientBackground
import com.ailifeos.feature.home.HomeRoute
import com.ailifeos.feature.notes.list.NotesListRoute
import com.ailifeos.feature.profile.ProfileRoute
import com.ailifeos.feature.search.SearchRoute
import com.ailifeos.feature.tasks.TasksRoute

/**
 * The signed-in shell: a floating glass bottom bar hosting the five top-level
 * tabs over a shared gradient background. Full-screen routes (note editor,
 * assistant, settings) are handled by the outer navigator via the callbacks.
 */
@Composable
fun MainScaffold(
    onOpenNoteEditor: (String?) -> Unit,
    onOpenAssistant: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    GradientBackground {
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                GlassBottomBar(
                    items = TopLevelDestination.entries.map { destination ->
                        BottomBarItem(
                            icon = destination.icon,
                            label = destination.label,
                            selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true,
                            onClick = { navController.navigateToTab(destination.route) },
                        )
                    },
                )
            },
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = Routes.HOME,
                modifier = Modifier.padding(padding),
            ) {
                composable(Routes.HOME) {
                    HomeRoute(
                        onOpenAssistant = onOpenAssistant,
                        onOpenSettings = onOpenSettings,
                        onOpenNotes = { navController.navigateToTab(Routes.NOTES) },
                        onOpenTasks = { navController.navigateToTab(Routes.TASKS) },
                        onOpenSearch = { navController.navigateToTab(Routes.SEARCH) },
                        onOpenProfile = { navController.navigateToTab(Routes.PROFILE) },
                    )
                }
                composable(Routes.NOTES) {
                    NotesListRoute(
                        onOpenNote = { onOpenNoteEditor(it) },
                        onCreateNote = { onOpenNoteEditor(null) },
                    )
                }
                composable(Routes.TASKS) { TasksRoute() }
                composable(Routes.SEARCH) { SearchRoute(onOpenNote = { onOpenNoteEditor(it) }) }
                composable(Routes.PROFILE) { ProfileRoute(onOpenSettings = onOpenSettings) }
            }
        }
    }
}

/** Switches to a top-level tab, preserving each tab's own back stack/state. */
private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
