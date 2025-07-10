package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.DoctorModel
import com.crombie.opthicare.domain.repository.DoctorRepository
import javax.inject.Inject

class GetDoctorDataUseCase @Inject constructor(
    private val repository: DoctorRepository
) {

    suspend operator fun invoke(): DoctorModel? = repository.getDoctorData()
}