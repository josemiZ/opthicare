package com.crombie.opthicare.presentation.ui.testselection.vrcalibration

import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.usecase.MqttUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import com.crombie.opthicare.presentation.utils.OpthicareTopics
import com.crombie.opthicare.presentation.utils.buildCalibrationStatusMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VrCalibrationViewModel @Inject constructor(
    private val mqttUseCase: MqttUseCase,
) : BaseViewModel() {

    private val _calibrationResult = MutableStateFlow<Boolean?>(null)
    val calibrationResult: StateFlow<Boolean?> = _calibrationResult

    fun connect() {
        viewModelScope.launch {
            mqttUseCase.connect()
        }
    }

    fun startCalibration() {
        publishMessage(buildCalibrationStatusMessage(CalibrationStatus.Started))
    }

    private fun publishMessage(message: String) {
        viewModelScope.launch {
            val state = mqttUseCase.publish(OpthicareTopics.CALIBRATION, message)
            _calibrationResult.value = state
        }
    }
}