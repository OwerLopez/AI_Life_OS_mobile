package com.ailifeos.feature.tasks

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ailifeos.core.designsystem.component.AiLifeTextField
import com.ailifeos.domain.model.TaskPriority

/** Deadline quick-options resolved to epoch millis relative to now. */
private enum class DeadlineOption(val label: String, val offsetMillis: Long?) {
    NONE("Sin fecha", null),
    TODAY("Hoy", 12L * 60 * 60 * 1000),
    TOMORROW("Mañana", 24L * 60 * 60 * 1000),
    NEXT_WEEK("Próxima semana", 7L * 24 * 60 * 60 * 1000),
}

@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onConfirm: (title: String, description: String, priority: TaskPriority, deadline: Long?) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(TaskPriority.MEDIUM) }
    var deadline by remember { mutableStateOf(DeadlineOption.NONE) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nueva tarea") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AiLifeTextField(value = title, onValueChange = { title = it }, label = "Título")
                AiLifeTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = "Descripción (opcional)",
                    singleLine = false,
                )
                Text("Prioridad")
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TaskPriority.entries.forEach { p ->
                        FilterChip(
                            selected = priority == p,
                            onClick = { priority = p },
                            label = { Text(p.label()) },
                        )
                    }
                }
                Text("Fecha límite")
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    DeadlineOption.entries.forEach { option ->
                        FilterChip(
                            selected = deadline == option,
                            onClick = { deadline = option },
                            label = { Text(option.label) },
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val millis = deadline.offsetMillis?.let { System.currentTimeMillis() + it }
                    onConfirm(title, description, priority, millis)
                },
                enabled = title.isNotBlank(),
            ) { Text("Agregar") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } },
    )
}
