package com.crombie.opthicare.presentation.ui.configuration.licensevalidation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.usecase.ValidateLicenseUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LicenseValidationViewModel @Inject constructor(
    private val validateLicenseUseCase: ValidateLicenseUseCase
) : BaseViewModel() {

    private val _state = mutableStateOf<LicenseState>(LicenseState.NotFound)
    val state: State<LicenseState> = _state

    fun checkLicense() {
        _state.value = validateLicenseUseCase.execute()
    }
}