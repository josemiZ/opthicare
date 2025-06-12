package com.crombie.opthicare.presentation.ui.admin

import java.util.Date

sealed class AdminUiState {
    object Loading : AdminUiState()
    object AwaitingPassword : AdminUiState()
    object InvalidPassword : AdminUiState()
    object ShowDatePicker : AdminUiState()
    data class ShowLicense(val expiryDate: Date) : AdminUiState()
    object LicenseNotFound : AdminUiState()
}

enum class LicenseAction { View, Create }