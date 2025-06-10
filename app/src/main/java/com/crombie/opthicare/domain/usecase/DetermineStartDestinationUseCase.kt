package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.AppStartDestination
import com.crombie.opthicare.domain.repository.DoctorRepository
import com.crombie.opthicare.domain.repository.MqttRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class DetermineStartDestinationUseCase @Inject constructor(
    private val repository: DoctorRepository,
    private val mqttRepository: MqttRepository
) {
    operator fun invoke(): Flow<AppStartDestination> {
        return combine(
            repository.getDoctorFlow(),
            mqttRepository.isConnectedToMqtt
        ) { doctor, isConnected ->
            when {
                doctor == null -> AppStartDestination.DoctorForm
                !isConnected -> AppStartDestination.VRSetup
                else -> AppStartDestination.Main
            }
        }
    }
}