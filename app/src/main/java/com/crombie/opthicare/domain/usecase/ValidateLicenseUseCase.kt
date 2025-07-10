package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.domain.repository.LicenseRepository
import java.util.Date
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class ValidateLicenseUseCase @Inject constructor(
    private val repository: LicenseRepository
) {
    fun execute(): LicenseState {
        val licenseDate = repository.getLicenseData() ?: return LicenseState.NotFound
        val now = Date()

        return when {
            now.after(licenseDate) -> LicenseState.Expired(licenseDate)
            else -> {
                val diffMillis = licenseDate.time - now.time
                val daysLeft = TimeUnit.MILLISECONDS.toDays(diffMillis).toInt()
                LicenseState.Valid(licenseDate, daysLeft)
            }
        }
    }
}