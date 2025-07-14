package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.AppStartDestination
import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.repository.DoctorRepository
import com.crombie.opthicare.domain.repository.MqttRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class DetermineStartDestinationUseCase @Inject constructor(
    private val repository: DoctorRepository,
    private val mqttRepository: MqttRepository,
    private val validateLicenseUseCase: ValidateLicenseUseCase
) {
    operator fun invoke(): Flow<AppStartDestination> {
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