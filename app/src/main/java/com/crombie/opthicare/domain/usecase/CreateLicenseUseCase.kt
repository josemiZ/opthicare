package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.repository.LicenseRepository
import javax.inject.Inject

class CreateLicenseUseCase @Inject constructor(
    private val repository: LicenseRepository
) {
    fun execute(day: Int, month: Int, year: Int): Boolean {
        return repository.createLicenseFile(day, month, year)
    }
}