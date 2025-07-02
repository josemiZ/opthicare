package com.crombie.opthicare.presentation.ui.navigation

import android.os.Parcelable
import com.crombie.opthicare.presentation.ui.testselection.TestResult
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class PatientUI(
    val name: String,
    val lastName: String,
    val gender: String,
    val age: Int,
    val documentNumber: String?,
) : Parcelable

@Serializable
sealed class MainNavigationComponents {

    @Serializable
    data object DoctorForm : MainNavigationComponents()

    @Serializable
    data object VRConnection : MainNavigationComponents()

    @Serializable
    data object Main : MainNavigationComponents()

    @Serializable
    data object DoctorConfiguration : MainNavigationComponents()

    @Serializable
    data object VRConfiguration : MainNavigationComponents()

    @Serializable
    data object AdminConfiguration : MainNavigationComponents()

    @Serializable
    data object LicenseValidation : MainNavigationComponents()

    @Serializable
    data object LicenseCreation : MainNavigationComponents()

    @Serializable
    data object PatientData : MainNavigationComponents()

    @Serializable
    data class TestSelection(val patientData: PatientUI) : MainNavigationComponents()

    @Serializable
    data class Report(
        val patientData: PatientUI,
        val testResult: TestResult
    ) : MainNavigationComponents()
}