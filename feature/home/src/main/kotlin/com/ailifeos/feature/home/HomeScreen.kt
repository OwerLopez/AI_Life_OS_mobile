package com.ailifeos.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.StickyNote2
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ailifeos.core.designsystem.component.GlassCard
import com.ailifeos.core.designsystem.component.GradientBackground
import com.ailifeos.core.designsystem.component.GradientHeroHeader
import com.ailifeos.core.designsystem.component.LoadingState
import com.ailifeos.core.designsystem.component.QuickActionCard
import com.ailifeos.core.designsystem.component.SectionHeader
import com.ailifeos.core.designsystem.component.SolidIconBadge
import com.ailifeos.core.designsystem.component.UserAvatar
import com.ailifeos.core.designsystem.theme.AccentBlue
import com.ailifeos.core.designsystem.theme.AccentGreen
import com.ailifeos.core.designsystem.theme.AccentOrange
import com.ailifeos.core.designsystem.theme.AccentPink
import com.ailifeos.core.designsystem.theme.AccentPurple
import com.ailifeos.core.designsystem.theme.AccentTeal
import com.ailifeos.domain.model.ActivityItem
import com.ailifeos.domain.model.ActivityType

@Composable
fun HomeRoute(
    onOpenAssistant: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenNotes: () -> Unit,
    onOpenTasks: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenProfile: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    if (state.isLoading) {
        LoadingState()
    } else {
        HomeScreen(
            state = state,
            onOpenAssistant = onOpenAssistant,
            onOpenSettings = onOpenSettings,
            onOpenNotes = onOpenNotes,
            onOpenTasks = onOpenTasks,
            onOpenSearch = onOpenSearch,
            onOpenProfile = onOpenProfile,
        )
    }
}

@Composable
private fun HomeScreen(
    state: HomeUiState,
    onOpenAssistant: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenNotes: () -> Unit,
    onOpenTasks: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenProfile: () -> Unit,
) {
    GradientBackground {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item { Header(state, onOpenProfile) }

            item {
                SectionHeader(
                    title = "Accesos rápidos",
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
            }
            item {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    QuickActionCard(Icons.Rounded.StickyNote2, "Notas", AccentBlue, onOpenNotes, Modifier.weight(1f))
                    QuickActionCard(Icons.Rounded.TaskAlt, "Tareas", AccentOrange, onOpenTasks, Modifier.weight(1f))
                    QuickActionCard(Icons.Rounded.AutoAwesome, "Asistente IA", AccentPurple, onOpenAssistant, Modifier.weight(1f))
                }
            }
            item {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    QuickActionCard(Icons.Rounded.Search, "Buscar", AccentPink, onOpenSearch, Modifier.weight(1f))
                    QuickActionCard(Icons.Rounded.Person, "Perfil", AccentGreen, onOpenProfile, Modifier.weight(1f))
                    QuickActionCard(Icons.Rounded.Settings, "Ajustes", AccentTeal, onOpenSettings, Modifier.weight(1f))
                }
            }

            item {
                SectionHeader(
                    title = "Tu resumen",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                )
            }
            item {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    StatTile(state.stats.totalNotes, "Notas", Icons.Rounded.StickyNote2, AccentBlue, Modifier.weight(1f))
                    StatTile(state.stats.pendingTasks, "Pendientes", Icons.Rounded.TaskAlt, AccentOrange, Modifier.weight(1f))
                }
            }
            item {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    StatTile(state.stats.completedTasks, "Completadas", Icons.Rounded.CheckCircle, AccentGreen, Modifier.weight(1f))
                    StatTile(state.stats.notesThisWeek, "Esta semana", Icons.Rounded.Description, AccentPink, Modifier.weight(1f))
                }
            }

            item {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    AiStatusCard(configured = state.aiConfigured, onClick = onOpenAssistant)
                }
            }

            item {
                SectionHeader(
                    title = "Actividad reciente",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                )
            }

            if (state.recentActivity.isEmpty()) {
                item {
                    Text(
                        "Aún no hay actividad. Crea tu primera nota o tarea.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
            } else {
                items(state.recentActivity, key = { it.id }) { item ->
                    ActivityRow(item, Modifier.padding(horizontal = 16.dp))
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun Header(state: HomeUiState, onOpenProfile: () -> Unit) {
    GradientHeroHeader(modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth().padding(20.dp).padding(top = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    "Hola, ${state.userName.ifBlank { "bienvenido" }} 👋",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
                Text(
                    "Tu conocimiento de un vistazo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f),
                )
            }
            Box(modifier = Modifier.padding(1.dp)) {
                IconButton(onClick = onOpenProfile) {
                    UserAvatar(name = state.userName, photoUrl = state.photoUrl, size = 52.dp)
                }
            }
        }
    }
}

/** Colorful stat tile: flat accent icon badge + animated count-up value. */
@Composable
private fun StatTile(
    value: Int,
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
) {
    GlassCard(modifier = modifier) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SolidIconBadge(icon = icon, color = color, size = 42.dp, circular = false)
            Text("$value", style = MaterialTheme.typography.headlineMedium)
            Text(
                label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun AiStatusCard(configured: Boolean, onClick: () -> Unit) {
    GlassCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            SolidIconBadge(icon = Icons.Rounded.AutoAwesome, color = AccentPurple, size = 48.dp)
            Column(Modifier.weight(1f)) {
                Text("Asistente IA", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (configured) "Listo — resume y organiza tus notas" else "No disponible en este momento",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun ActivityRow(item: ActivityItem, modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SolidIconBadge(
                icon = if (item.type == ActivityType.NOTE) Icons.Rounded.Description else Icons.Rounded.CheckCircle,
                color = if (item.type == ActivityType.NOTE) AccentBlue else AccentGreen,
                size = 38.dp,
            )
            Text(
                item.title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}
