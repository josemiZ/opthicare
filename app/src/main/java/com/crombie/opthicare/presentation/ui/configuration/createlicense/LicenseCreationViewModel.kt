package com.crombie.opthicare.presentation.ui.configuration.createlicense

import com.crombie.opthicare.domain.usecase.CreateLicenseUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LicenseCreationViewModel @Inject constructor(
    private val createLicenseUseCase: CreateLicenseUseCase
) : BaseViewModel() {

    fun createLicense(day: Int, month: Int, year: Int): Boolean {
        return createLicenseUseCase.execute(day, month, year)
    }
}