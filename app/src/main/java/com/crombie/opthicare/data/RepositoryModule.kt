package com.crombie.opthicare.data

import com.crombie.opthicare.data.remote.FtpClient
import com.crombie.opthicare.data.repository.BrokerRepositoryImpl
import com.crombie.opthicare.data.repository.DoctorRepositoryImpl
import com.crombie.opthicare.data.repository.FileRepositoryImpl
import com.crombie.opthicare.data.repository.LicenseRepositoryImpl
import com.crombie.opthicare.data.repository.MqttRepositoryImpl
import com.crombie.opthicare.data.repository.PatientRepositoryImpl
import com.crombie.opthicare.domain.repository.BrokerRepository
import com.crombie.opthicare.domain.repository.DoctorRepository
import com.crombie.opthicare.domain.repository.FileRepository
import com.crombie.opthicare.domain.repository.LicenseRepository
import com.crombie.opthicare.domain.repository.MqttRepository
import com.crombie.opthicare.domain.repository.PatientRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindDoctorRepository(
        doctorRepositoryImpl: DoctorRepositoryImpl
    ): DoctorRepository

    @Binds
    abstract fun bindMqttRepository(
        mqttRepositoryImpl: MqttRepositoryImpl
    ): MqttRepository

    @Binds
    abstract fun bindPatientRepository(
        patientRepositoryImpl: PatientRepositoryImpl
    ): PatientRepository

    @Binds
    abstract fun bindLicenseRepository(
        licenseRepositoryImpl: LicenseRepositoryImpl
    ): LicenseRepository

    @Binds
    abstract fun bindFileRepository(
        fileRepositoryImpl: FileRepositoryImpl
    ): FileRepository

    @Binds
    abstract fun bindBrokenRepository(
        brokerRepositoryImpl: BrokerRepositoryImpl
    ): BrokerRepository
}