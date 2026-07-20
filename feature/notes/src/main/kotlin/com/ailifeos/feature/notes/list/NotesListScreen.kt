package com.ailifeos.feature.notes.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.StickyNote2
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import com.ailifeos.core.designsystem.component.AiLifeTopBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ailifeos.core.designsystem.component.AiLifeTextField
import com.ailifeos.core.designsystem.component.EmptyState
import com.ailifeos.core.designsystem.component.GradientBackground
import com.ailifeos.core.designsystem.component.ListRowCard
import com.ailifeos.core.designsystem.component.LoadingState
import com.ailifeos.core.designsystem.theme.NoteAccentPalette
import com.ailifeos.domain.model.Note

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesListRoute(
    onOpenNote: (String) -> Unit,
    onCreateNote: () -> Unit,
    viewModel: NotesViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        containerColor = Color.Transparent,
        topBar = { AiLifeTopBar(title = "Notas") },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onCreateNote,
                icon = { Icon(Icons.Rounded.Add, contentDescription = null) },
                text = { Text("Nueva nota") },
            )
        },
    ) { padding ->
        GradientBackground {
            Column(Modifier.padding(padding).fillMaxSize()) {
                AiLifeTextField(
                    value = state.query,
                    onValueChange = viewModel::onQueryChange,
                    label = "Buscar notas",
                    leadingIcon = Icons.Rounded.Search,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
                when {
                    state.isLoading -> LoadingState()
                    state.notes.isEmpty() -> EmptyState(
                        icon = Icons.Rounded.StickyNote2,
                        title = if (state.query.isBlank()) "Aún no hay notas" else "Sin resultados",
                        message = if (state.query.isBlank()) {
                            "Captura tu primera idea con el botón +."
                        } else {
                            "Prueba con otro término de búsqueda."
                        },
                    )
                    else -> LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(state.notes, key = { it.id }) { note ->
                            NoteCard(note = note, onClick = { onOpenNote(note.id) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NoteCard(note: Note, onClick: () -> Unit) {
    val accent = NoteAccentPalette.forKey(note.category)
    ListRowCard(
        icon = if (note.content.isBlank()) Icons.Rounded.StickyNote2 else Icons.Rounded.Description,
        accentColor = accent,
        title = note.title.ifBlank { "Sin título" },
        subtitle = note.content.ifBlank { null },
        badgeText = note.category,
        onClick = onClick,
    )
}
