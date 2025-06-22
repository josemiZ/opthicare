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
            id = patient.id,
            name = patient.name,
            lastName = patient.lastName,
            gender = patient.gender,
            age = patient.age,
            documentNumber = patient.documentNumber,
            language = patient.language
        )
        return dao.insertPatient(entity)
    }

    override suspend fun searchPatients(query: String): List<PatientModel> {
        return dao.searchPatients(query).map {
            PatientModel(
                id = it.id,
                name = it.name,
                lastName = it.lastName,
                gender = it.gender,
                age = it.age,
                documentNumber = it.documentNumber,
                language = it.language
            )
        }
    }
}