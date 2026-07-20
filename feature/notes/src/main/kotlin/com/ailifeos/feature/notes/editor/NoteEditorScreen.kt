package com.ailifeos.feature.notes.editor

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ailifeos.core.designsystem.component.AiLifeTextField
import com.ailifeos.core.designsystem.component.AiLifeTopBar
import com.ailifeos.core.designsystem.component.GlassCard
import com.ailifeos.core.designsystem.component.GradientBackground
import com.ailifeos.core.designsystem.component.PrimaryButton
import com.ailifeos.core.designsystem.component.SecondaryButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditorRoute(
    onDone: () -> Unit,
    viewModel: NoteEditorViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state.isSaved) { if (state.isSaved) onDone() }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            AiLifeTopBar(
                title = if (state.isNew) "Nueva nota" else "Editar nota",
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Volver")
                    }
                },
            )
        },
    ) { padding ->
        GradientBackground {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AiLifeTextField(
                    value = state.title,
                    onValueChange = viewModel::onTitleChange,
                    label = "Título",
                )
                OutlinedTextField(
                    value = state.content,
                    onValueChange = viewModel::onContentChange,
                    label = { Text("Contenido") },
                    modifier = Modifier.fillMaxWidth().height(200.dp),
                    shape = MaterialTheme.shapes.medium,
                )
                AiLifeTextField(
                    value = state.category,
                    onValueChange = viewModel::onCategoryChange,
                    label = "Categoría",
                )
                AiLifeTextField(
                    value = state.tagsText,
                    onValueChange = viewModel::onTagsChange,
                    label = "Etiquetas (separadas por coma)",
                )

                SecondaryButton(
                    text = if (state.aiLoading) "Analizando…" else "Enriquecer con IA",
                    onClick = viewModel::enrichWithAi,
                    enabled = state.aiConfigured && !state.aiLoading,
                    icon = Icons.Rounded.AutoAwesome,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (!state.aiConfigured) {
                    Text(
                        "El Asistente IA no está disponible en este momento.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                AnimatedVisibility(visible = state.aiSummary != null) {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                                Text("Resumen IA", style = MaterialTheme.typography.titleSmall)
                            }
                            Text(state.aiSummary.orEmpty(), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                state.errorMessage?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
                }

                PrimaryButton(
                    text = "Guardar",
                    onClick = viewModel::save,
                    loading = state.isSaving,
                    icon = Icons.Rounded.Save,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}
