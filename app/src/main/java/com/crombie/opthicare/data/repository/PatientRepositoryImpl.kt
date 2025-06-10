package com.crombie.opthicare.data.repository

import com.crombie.opthicare.data.local.database.Patient
import com.crombie.opthicare.data.local.database.PatientDao
import com.crombie.opthicare.domain.model.PatientModel
import com.crombie.opthicare.domain.repository.PatientRepository
import javax.inject.Inject

class PatientRepositoryImpl @Inject constructor(
    private val dao: PatientDao
) : PatientRepository {
    override suspend fun savePatient(patient: PatientModel): Long {
        val entity = Patient(
            name = patient.name,
            lastName = patient.lastName,
            gender = patient.gender,
            age = patient.age,
            documentNumber = patient.documentNumber,
            language = patient.language,
            leftEye = patient.leftEye,
            rightEye = patient.rightEye
        )
        return dao.insertPatient(entity)
    }
}