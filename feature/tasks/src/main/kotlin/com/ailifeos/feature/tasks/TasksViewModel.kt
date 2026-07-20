package com.ailifeos.feature.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.model.TaskPriority
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.task.DeleteTaskUseCase
import com.ailifeos.domain.usecase.task.ObserveTasksUseCase
import com.ailifeos.domain.usecase.task.SaveTaskUseCase
import com.ailifeos.domain.usecase.task.ToggleTaskStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TasksUiState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
)

@HiltViewModel
class TasksViewModel @Inject constructor(
    getCurrentUserId: GetCurrentUserIdUseCase,
    observeTasks: ObserveTasksUseCase,
    private val saveTask: SaveTaskUseCase,
    private val toggleStatus: ToggleTaskStatusUseCase,
    private val deleteTask: DeleteTaskUseCase,
) : ViewModel() {

    private val userId = getCurrentUserId()

    val state: StateFlow<TasksUiState> =
        (userId?.let { uid ->
            observeTasks(uid).map { TasksUiState(tasks = it, isLoading = false) }
        } ?: flowOf(TasksUiState(isLoading = false)))
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TasksUiState())

    fun addTask(title: String, description: String, priority: TaskPriority, deadline: Long?) {
        val uid = userId ?: return
        viewModelScope.launch {
            saveTask(
                SaveTaskUseCase.Params(
                    userId = uid,
                    title = title,
                    description = description,
                    priority = priority,
                    deadline = deadline,
                ),
            )
        }
    }

    fun toggle(taskId: String) {
        viewModelScope.launch { toggleStatus(taskId) }
    }

    fun delete(taskId: String) {
        viewModelScope.launch { deleteTask(taskId) }
    }
}
