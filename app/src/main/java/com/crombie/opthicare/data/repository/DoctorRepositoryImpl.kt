package com.crombie.opthicare.data.repository

import com.crombie.opthicare.data.local.database.DoctorDao
import com.crombie.opthicare.domain.model.DoctorModel
import com.crombie.opthicare.domain.repository.DoctorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DoctorRepositoryImpl @Inject constructor(
    private val doctorDao: DoctorDao,
): DoctorRepository {
    override suspend fun saveDoctorData(name: String, clinic: String): Long {
        return doctorDao.insertDoctor(name, clinic)
    }

    override suspend fun getDoctorData(): DoctorModel? {
        return doctorDao.getDoctor()?.let { DoctorModel(it.name, it.clinic) }
    }

    override fun getDoctorFlow(): Flow<DoctorModel?> {
        return doctorDao.getDoctorAsFlow().map { it -> it?.let { DoctorModel(it.name, it.clinic) }}
    }

    override suspend fun updateDoctor(name: String, clinic: String): Int {
        return doctorDao.updateDoctor(name, clinic)
    }
}