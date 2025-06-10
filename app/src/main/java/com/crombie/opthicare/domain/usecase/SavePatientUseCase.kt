package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.PatientModel
import com.crombie.opthicare.domain.repository.PatientRepository
import javax.inject.Inject

class SavePatientUseCase @Inject constructor(
    private val repository: PatientRepository
) {
    suspend operator fun invoke(patient: PatientModel): Boolean {
        return repository.savePatient(patient) != -1L
    }
}