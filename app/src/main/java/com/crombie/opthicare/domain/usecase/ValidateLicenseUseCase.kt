package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.repository.LicenseRepository
import java.util.Date
import javax.inject.Inject

class ValidateLicenseUseCase @Inject constructor(
    private val repository: LicenseRepository
) {
    fun execute(): LicenseState {
        val licenseDate = repository.getLicenseData()
        val now = Date()

        return when {
            licenseDate == null -> LicenseState.NotFound
            now.after(licenseDate) -> LicenseState.Expired(licenseDate)
            else -> LicenseState.Valid(licenseDate)
        }
    }
}