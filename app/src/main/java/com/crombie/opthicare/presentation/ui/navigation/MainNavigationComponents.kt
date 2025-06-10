package com.crombie.opthicare.presentation.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class MainNavigationComponents {

    @Serializable
    data object DoctorForm: MainNavigationComponents()

    @Serializable
    data object VRConnection: MainNavigationComponents()

    @Serializable
    data object Main: MainNavigationComponents()

    @Serializable
    data object DoctorConfiguration: MainNavigationComponents()

    @Serializable
    data object VRConfiguration: MainNavigationComponents()

    @Serializable
    data object AdminConfiguration: MainNavigationComponents()

    @Serializable
    data object LicenseValidation: MainNavigationComponents()

    @Serializable
    data object LicenseCreation: MainNavigationComponents()

    @Serializable
    data object PatientData: MainNavigationComponents()

    @Serializable
    data object TestSelection: MainNavigationComponents()
}