package com.crombie.opthicare.presentation.ui.patientdata

import android.content.Context
import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.PatientModel
import com.crombie.opthicare.domain.usecase.MqttUseCase
import com.crombie.opthicare.domain.usecase.SavePatientUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import com.crombie.opthicare.presentation.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PatientDataViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val savePatientUseCase: SavePatientUseCase,
    private val mqttUseCase: MqttUseCase,
): BaseViewModel() {
    private val _saveState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val saveState: StateFlow<UiState<Unit>> = _saveState

    fun savePatientIfNeeded(
        name: String,
        lastName: String,
        gender: String,
        age: Int,
        documentNumber: String?,
        language: String,
        leftEye: Double,
        rightEye: Double,
        rememberPatient: Boolean,
    ) {
        viewModelScope.launch {
            _saveState.value = UiState.Loading

            try {
                val patient = PatientModel(name, lastName, gender, age, documentNumber, language, leftEye, rightEye)

                if (!mqttUseCase.isClientConnected()) {
                    mqttUseCase.connect()
                }

                val publishSuccess = mqttUseCase.publish(topic = "language", message = language)

                _saveState.value = if (rememberPatient) {
                    val saveSuccess = savePatientUseCase(patient)
                    if (publishSuccess && saveSuccess) {
                        UiState.Success(Unit)
                    } else {
                        UiState.Error(context.getString(R.string.could_not_save_patient_data))
                    }
                } else {
                    if (publishSuccess) {
                        UiState.Success(Unit)
                    } else {
                        UiState.Error(context.getString(R.string.could_not_send_language))
                    }
                }
            } catch (e: Exception) {
                _saveState.value = UiState.Error(e.localizedMessage ?: context.getString(R.string.unknown_error))
            }
        }
    }

    fun resetState() {
        _saveState.value = UiState.Idle
    }
}