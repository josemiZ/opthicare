package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.repository.DoctorRepository
import javax.inject.Inject

class SaveDoctorDataUseCase @Inject constructor(
    private val repository: DoctorRepository
) {

    suspend operator fun invoke(
        name: String,
        clinic: String
    ): Boolean = repository.saveDoctorData(name, clinic) != -1L
}