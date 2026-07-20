package com.ailifeos.feature.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import com.ailifeos.core.designsystem.component.AiLifeTopBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ailifeos.core.designsystem.component.AiLifeTextField
import com.ailifeos.core.designsystem.component.EmptyState
import com.ailifeos.core.designsystem.component.GlassCard
import com.ailifeos.core.designsystem.component.GradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchRoute(
    onOpenNote: (String) -> Unit,
    viewModel: SearchViewModel = hiltViewModel(),
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val results by viewModel.results.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = Color.Transparent,
        topBar = { AiLifeTopBar(title = "Buscar") },
    ) { padding ->
        GradientBackground {
            Column(Modifier.padding(padding).fillMaxSize()) {
                AiLifeTextField(
                    value = query,
                    onValueChange = viewModel::onQueryChange,
                    label = "Busca en tu conocimiento",
                    leadingIcon = Icons.Rounded.Search,
                    modifier = Modifier.padding(16.dp),
                )
                when {
                    query.isBlank() -> EmptyState(
                        icon = Icons.Rounded.Search,
                        title = "Busca en todo",
                        message = "Encuentra notas por título, contenido, categoría o etiquetas.",
                    )
                    results.isEmpty() -> EmptyState(
                        icon = Icons.Rounded.Search,
                        title = "Sin resultados",
                        message = "Nada coincidió con \"$query\".",
                    )
                    else -> LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(results, key = { it.id }) { note ->
                            GlassCard(onClick = { onOpenNote(note.id) }) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(
                                        note.title.ifBlank { "Sin título" },
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        note.content,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
