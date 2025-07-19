package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.AppStartDestination
import com.crombie.opthicare.domain.model.BrokerConfigModel
import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.repository.DoctorRepository
import com.crombie.opthicare.domain.repository.MqttRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.withContext
import javax.inject.Inject

class DetermineStartDestinationUseCase @Inject constructor(
    private val startBrokerUseCase: StartBrokerUseCase,
    private val repository: DoctorRepository,
    private val mqttRepository: MqttRepository,
    private val validateLicenseUseCase: ValidateLicenseUseCase
) {
    suspend operator fun invoke(): Flow<AppStartDestination> {
        withContext(Dispatchers.IO) {
            startBrokerUseCase.invoke(BrokerConfigModel(1883))
        }

        val licenseState = validateLicenseUseCase.execute()

        return when (licenseState) {
            is LicenseState.NotFound,
            is LicenseState.Expired -> flowOf(AppStartDestination.LicenseExpired)

            is LicenseState.Valid -> combine(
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
}