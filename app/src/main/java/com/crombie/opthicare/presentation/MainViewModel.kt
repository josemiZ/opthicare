package com.crombie.opthicare.presentation

import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.model.AppStartDestination
import com.crombie.opthicare.domain.usecase.DetermineStartDestinationUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    determineStartDestinationUseCase: DetermineStartDestinationUseCase,
): BaseViewModel() {

    val startDestination: StateFlow<AppStartDestination?> =
        flow {
            emitAll(determineStartDestinationUseCase())
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )
}