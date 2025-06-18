package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.PatientModel
import com.crombie.opthicare.domain.repository.PatientRepository
import javax.inject.Inject

class SearchPatientUseCase @Inject constructor(
    private val repository: PatientRepository
) {
    suspend operator fun invoke(query: String): List<PatientModel> {
        return repository.searchPatients(query)
    }
}