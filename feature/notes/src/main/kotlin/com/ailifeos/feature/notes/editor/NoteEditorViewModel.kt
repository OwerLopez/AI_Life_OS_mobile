package com.ailifeos.feature.notes.editor

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.usecase.ai.EnrichNoteUseCase
import com.ailifeos.domain.usecase.ai.GetAiConfigStateUseCase
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.note.ObserveNoteUseCase
import com.ailifeos.domain.usecase.note.SaveNoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.ailifeos.core.common.result.onSuccess
import com.ailifeos.core.common.result.onError

data class NoteEditorUiState(
    val title: String = "",
    val content: String = "",
    val category: String = "General",
    val tagsText: String = "",
    val isNew: Boolean = true,
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
    val aiConfigured: Boolean = false,
    val aiLoading: Boolean = false,
    val aiSummary: String? = null,
    val errorMessage: String? = null,
)

@HiltViewModel
class NoteEditorViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val observeNote: ObserveNoteUseCase,
    private val saveNote: SaveNoteUseCase,
    private val enrichNote: EnrichNoteUseCase,
    private val getAiConfigState: GetAiConfigStateUseCase,
    private val getCurrentUserId: GetCurrentUserIdUseCase,
) : ViewModel() {

    private val noteId: String? = savedStateHandle
        .get<String>(ARG_NOTE_ID)
        ?.takeIf { it.isNotBlank() && it != NEW }

    private val _state = MutableStateFlow(NoteEditorUiState(isNew = noteId == null))
    val state: StateFlow<NoteEditorUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update { it.copy(aiConfigured = getAiConfigState() == AiConfigState.CONFIGURED) }
        }
        if (noteId != null) loadNote(noteId)
    }

    private fun loadNote(id: String) {
        viewModelScope.launch {
            observeNote(id).first()?.let { note ->
                _state.update {
                    it.copy(
                        title = note.title,
                        content = note.content,
                        category = note.category,
                        tagsText = note.tags.joinToString(", "),
                        isNew = false,
                    )
                }
            }
        }
    }

    fun onTitleChange(v: String) = _state.update { it.copy(title = v, errorMessage = null) }
    fun onContentChange(v: String) = _state.update { it.copy(content = v, errorMessage = null) }
    fun onCategoryChange(v: String) = _state.update { it.copy(category = v) }
    fun onTagsChange(v: String) = _state.update { it.copy(tagsText = v) }

    fun save() {
        val current = _state.value
        if (current.isSaving) return
        val userId = getCurrentUserId() ?: run {
            _state.update { it.copy(errorMessage = "No hay sesión activa.") }
            return
        }
        _state.update { it.copy(isSaving = true, errorMessage = null) }
        viewModelScope.launch {
            val result = saveNote(
                SaveNoteUseCase.Params(
                    id = noteId,
                    userId = userId,
                    title = current.title,
                    content = current.content,
                    category = current.category,
                    tags = current.tagsText.split(",").map { it.trim() }.filter { it.isNotEmpty() },
                ),
            )
            result
                .onSuccess { _state.update { it.copy(isSaving = false, isSaved = true) } }
                .onFailure { e ->
                    _state.update { it.copy(isSaving = false, errorMessage = e.message) }
                }
        }
    }

    fun enrichWithAi() {
        val current = _state.value
        if (current.aiLoading) return
        _state.update { it.copy(aiLoading = true, errorMessage = null) }
        viewModelScope.launch {
            enrichNote(current.title, current.content)
                .onSuccess { insight ->
                    _state.update {
                        it.copy(
                            aiLoading = false,
                            aiSummary = insight.summary,
                            category = insight.category.ifBlank { it.category },
                            tagsText = insight.tags.joinToString(", ").ifBlank { it.tagsText },
                        )
                    }
                }
                .onError { e ->
                    _state.update { it.copy(aiLoading = false, errorMessage = e.message) }
                }
        }
    }

    private companion object {
        const val ARG_NOTE_ID = "noteId"
        const val NEW = "new"
    }
}
