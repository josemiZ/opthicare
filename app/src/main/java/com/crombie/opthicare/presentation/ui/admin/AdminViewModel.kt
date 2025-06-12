package com.crombie.opthicare.presentation.ui.admin

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.usecase.CreateLicenseUseCase
import com.crombie.opthicare.domain.usecase.ValidateLicenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val validateLicenseUseCase: ValidateLicenseUseCase,
    private val createLicenseUseCase: CreateLicenseUseCase
) : ViewModel() {

    private val _uiState = mutableStateOf<AdminUiState>(AdminUiState.AwaitingPassword)
    val uiState: State<AdminUiState> = _uiState

    private val correctPassword = "admin123"
    private val aesKey = "1234567890123456".toByteArray()
    private val aesIv = "6543210987654321".toByteArray()

    private var currentAction = LicenseAction.View

    fun verifyPassword(input: String) {
        if (input == correctPassword) {
            when (currentAction) {
                LicenseAction.View -> checkLicense()
                LicenseAction.Create -> _uiState.value = AdminUiState.ShowDatePicker
            }
        } else {
            _uiState.value = AdminUiState.InvalidPassword
        }
    }

    private fun checkLicense() {
        _uiState.value = AdminUiState.Loading
        viewModelScope.launch {
            val result = validateLicenseUseCase.execute()
            _uiState.value = when (result) {
                is LicenseState.Valid, is LicenseState.Expired -> AdminUiState.ShowLicense(
                    expiryDate = result.licenseDate ?: Date()
                )
                is LicenseState.NotFound -> AdminUiState.LicenseNotFound
            }
        }
    }

    fun requestPasswordAgain() {
        currentAction = LicenseAction.View
        _uiState.value = AdminUiState.AwaitingPassword
    }

    fun requestPasswordForCreation() {
        currentAction = LicenseAction.Create
        _uiState.value = AdminUiState.AwaitingPassword
    }

    fun createLicense(day: Int, month: Int, year: Int) {
        val success = createLicenseUseCase.execute(day, month, year)
        if (success) {
            checkLicense()
        } else {
            _uiState.value = AdminUiState.LicenseNotFound
        }
    }
}