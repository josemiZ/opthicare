package com.crombie.opthicare.domain.repository

import com.crombie.opthicare.domain.model.DoctorModel
import kotlinx.coroutines.flow.Flow

interface DoctorRepository {

    suspend fun saveDoctorData(name: String, clinic: String): Long
    suspend fun getDoctorData(): DoctorModel?
    fun getDoctorFlow(): Flow<DoctorModel?>
    suspend fun updateDoctor(name: String, clinic: String): Int
}