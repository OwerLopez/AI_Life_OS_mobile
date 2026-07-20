package com.ailifeos.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.ActivityItem
import com.ailifeos.domain.model.AiConfigState
import com.ailifeos.domain.model.DashboardStats
import com.ailifeos.domain.usecase.ai.GetAiConfigStateUseCase
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.auth.ObserveAuthStateUseCase
import com.ailifeos.domain.usecase.dashboard.GetDashboardStatsUseCase
import com.ailifeos.domain.usecase.dashboard.ObserveRecentActivityUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val userName: String = "",
    val photoUrl: String? = null,
    val stats: DashboardStats = DashboardStats(0, 0, 0, 0),
    val recentActivity: List<ActivityItem> = emptyList(),
    val aiConfigured: Boolean = false,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    getCurrentUserId: GetCurrentUserIdUseCase,
    getDashboardStats: GetDashboardStatsUseCase,
    observeRecentActivity: ObserveRecentActivityUseCase,
    observeAuthState: ObserveAuthStateUseCase,
    private val getAiConfigState: GetAiConfigStateUseCase,
) : ViewModel() {

    private val aiConfigured = MutableStateFlow(false)
    private val userId = getCurrentUserId()

    val state: StateFlow<HomeUiState> =
        (userId?.let { uid ->
            combine(
                getDashboardStats(uid),
                observeRecentActivity(uid),
                observeAuthState(),
                aiConfigured,
            ) { stats, activity, user, ai ->
                HomeUiState(
                    isLoading = false,
                    userName = user?.displayName?.takeIf { it.isNotBlank() }
                        ?: user?.email?.substringBefore('@').orEmpty(),
                    photoUrl = user?.photoUrl,
                    stats = stats,
                    recentActivity = activity,
                    aiConfigured = ai,
                )
            }
        } ?: flowOf(HomeUiState(isLoading = false)))
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    init {
        refreshAiState()
    }

    fun refreshAiState() {
        viewModelScope.launch {
            aiConfigured.value = getAiConfigState() == AiConfigState.CONFIGURED
        }
    }
}
