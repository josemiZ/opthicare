package com.crombie.opthicare.domain.model

sealed class AppStartDestination {
    data object DoctorForm : AppStartDestination()
    data object VRSetup : AppStartDestination()
    data object Main : AppStartDestination()
    data object LicenseExpired : AppStartDestination()
}