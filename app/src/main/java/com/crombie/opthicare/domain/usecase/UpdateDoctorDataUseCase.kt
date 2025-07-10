package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.repository.DoctorRepository
import javax.inject.Inject

class UpdateDoctorDataUseCase @Inject constructor(
    private val repository: DoctorRepository
) {

    suspend operator fun invoke(name: String, clinic: String): Int = repository.updateDoctor(name, clinic)
}