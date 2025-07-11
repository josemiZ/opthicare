package com.crombie.opthicare.presentation.ui.admin

import java.util.Date

sealed class AdminUiState {
    data object Loading : AdminUiState()
    data object AwaitingPassword : AdminUiState()
    data object InvalidPassword : AdminUiState()
    data object LicenseNotFound : AdminUiState()
    data class ShowLicense(val expiryDate: Date) : AdminUiState()
    data class ShowUpdateLicense(val currentDate: Date, val newDate: Date?) : AdminUiState()
    data class UpdateSuccess(val newDate: Date) : AdminUiState()
}

enum class LicenseAction { View, Create }