package com.ailifeos.feature.notes.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.Note
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.note.DeleteNoteUseCase
import com.ailifeos.domain.usecase.note.SearchNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NotesUiState(
    val query: String = "",
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = true,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class NotesViewModel @Inject constructor(
    getCurrentUserId: GetCurrentUserIdUseCase,
    searchNotes: SearchNotesUseCase,
    private val deleteNote: DeleteNoteUseCase,
) : ViewModel() {

    private val query = MutableStateFlow("")
    val queryText: StateFlow<String> = query.asStateFlow()

    private val userId = getCurrentUserId()

    val state: StateFlow<NotesUiState> =
        (userId?.let { uid ->
            combine(
                query,
                query.flatMapLatest { q -> searchNotes(uid, q) },
            ) { q, notes ->
                NotesUiState(query = q, notes = notes, isLoading = false)
            }
        } ?: flowOf(NotesUiState(isLoading = false)))
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), NotesUiState())

    fun onQueryChange(value: String) {
        query.value = value
    }

    fun onDelete(noteId: String) {
        viewModelScope.launch { deleteNote(noteId) }
    }
}
