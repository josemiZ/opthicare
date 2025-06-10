package com.crombie.opthicare.presentation.ui.vrsetup

import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.model.MqttConnectionModel
import com.crombie.opthicare.domain.usecase.MqttUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VRSetupViewModel @Inject constructor(
    private val mqttUseCase: MqttUseCase
): BaseViewModel() {
    private val connectionState: StateFlow<MqttConnectionModel> = mqttUseCase
        .connectionState
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MqttConnectionModel(false, null))

    val uiState: StateFlow<MqttUiState> = connectionState
        .map { connected ->
            if (connected.isSuccess) MqttUiState.Success
            else MqttUiState.Error(connected.error.orEmpty())
        }
        .onStart {
            emit(MqttUiState.Loading)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = MqttUiState.Loading
        )

    fun connect() {
        viewModelScope.launch {
            mqttUseCase.connect()
        }
    }

    fun disconnect() {
        viewModelScope.launch {
            mqttUseCase.disconnect()
        }
    }
}

sealed class MqttUiState {
    data object Loading : MqttUiState()
    data class Error(val message: String) : MqttUiState()
    data object Success : MqttUiState()
}