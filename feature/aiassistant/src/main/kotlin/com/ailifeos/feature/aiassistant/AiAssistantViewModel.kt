package com.ailifeos.feature.aiassistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.usecase.ai.GetAiConfigStateUseCase
import com.ailifeos.domain.usecase.ai.SummarizeTextUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.ailifeos.core.common.result.onSuccess
import com.ailifeos.core.common.result.onError

data class AiAssistantUiState(
    val input: String = "",
    val output: String? = null,
    val isLoading: Boolean = false,
    val aiConfigured: Boolean = false,
    val errorMessage: String? = null,
)

@HiltViewModel
class AiAssistantViewModel @Inject constructor(
    private val summarizeText: SummarizeTextUseCase,
    private val getAiConfigState: GetAiConfigStateUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(AiAssistantUiState())
    val state: StateFlow<AiAssistantUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update { it.copy(aiConfigured = getAiConfigState() == AiConfigState.CONFIGURED) }
        }
    }

    fun onInputChange(value: String) = _state.update { it.copy(input = value, errorMessage = null) }

    fun summarize() {
        val current = _state.value
        if (current.isLoading) return
        _state.update { it.copy(isLoading = true, errorMessage = null, output = null) }
        viewModelScope.launch {
            summarizeText(current.input)
                .onSuccess { result -> _state.update { it.copy(isLoading = false, output = result) } }
                .onError { e -> _state.update { it.copy(isLoading = false, errorMessage = e.message) } }
        }
    }
}

