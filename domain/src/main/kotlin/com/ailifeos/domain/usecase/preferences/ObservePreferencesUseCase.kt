package com.ailifeos.domain.usecase.preferences

import com.ailifeos.domain.model.UserPreferences
import com.ailifeos.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObservePreferencesUseCase @Inject constructor(
    private val repository: PreferencesRepository,
) {
    operator fun invoke(): Flow<UserPreferences> = repository.preferences
}
