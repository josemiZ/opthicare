package com.crombie.opthicare.domain.repository

import com.crombie.opthicare.domain.model.PatientModel

interface PatientRepository {
    suspend fun savePatient(patient: PatientModel): Long
    suspend fun searchPatients(query: String): List<PatientModel>
}