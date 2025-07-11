package com.crombie.opthicare.presentation.ui.admin

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.usecase.CreateLicenseUseCase
import com.crombie.opthicare.domain.usecase.ValidateLicenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val validateLicenseUseCase: ValidateLicenseUseCase,
    private val createLicenseUseCase: CreateLicenseUseCase
) : ViewModel() {

    private val _uiState = mutableStateOf<AdminUiState>(AdminUiState.AwaitingPassword)
    val uiState: State<AdminUiState> = _uiState

    private val _showDatePicker = mutableStateOf(false)
    val showDatePicker: State<Boolean> = _showDatePicker

    private val correctPassword = "admin123"
    private val aesKey = "1234567890123456".toByteArray()
    private val aesIv = "6543210987654321".toByteArray()

    private var currentAction = LicenseAction.View
    private var currentExpirationDate: Date? = null

    fun verifyPassword(input: String) {
        if (input == correctPassword) {
            Log.d("AdminViewModel", "Correct password entered $currentAction")
            when (currentAction) {
                LicenseAction.View -> checkLicense()
                LicenseAction.Create -> _uiState.value =
                    AdminUiState.ShowUpdateLicense(currentExpirationDate ?: Date(), null)
            }
        } else {
            _uiState.value = AdminUiState.InvalidPassword
        }
    }

    fun checkLicense() {
        _uiState.value = AdminUiState.Loading
        viewModelScope.launch {
            val result = validateLicenseUseCase.execute()
            _uiState.value = when (result) {
                is LicenseState.Valid -> {
                    currentExpirationDate = result.expirationDate
                    AdminUiState.ShowLicense(result.expirationDate)
                }

                is LicenseState.Expired -> {
                    currentExpirationDate = result.expirationDate
                    AdminUiState.ShowLicense(result.expirationDate)
                }

                is LicenseState.NotFound -> {
                    currentExpirationDate = null
                    AdminUiState.LicenseNotFound
                }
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

    fun requestShowPickerDialog() {
        _showDatePicker.value = true
    }

    fun hidePickerDialog() {
        _showDatePicker.value = false
    }

    fun createLicense(newDate: Date?) {
        if (newDate == null) return
        val calendar = Calendar.getInstance().apply { time = newDate }

        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val month = calendar.get(Calendar.MONTH) + 1
        val year = calendar.get(Calendar.YEAR)
        val success = createLicenseUseCase.execute(day, month, year)
        if (success) {
            _uiState.value = AdminUiState.UpdateSuccess(newDate)
        } else {
            _uiState.value = AdminUiState.LicenseNotFound
        }
    }

    fun saveDate(day: Int, month: Int, year: Int) {
        val date = Calendar.getInstance().apply {
            set(year, month - 1, day)
        }.time
        _uiState.value = AdminUiState.ShowUpdateLicense(currentExpirationDate ?: Date(), date)
        _showDatePicker.value = false
    }
}