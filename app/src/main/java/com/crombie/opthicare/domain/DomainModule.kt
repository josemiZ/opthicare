package com.crombie.opthicare.domain

import com.crombie.opthicare.data.local.datastore.InMemoryAuthenticator
import com.crombie.opthicare.domain.repository.BrokerRepository
import com.crombie.opthicare.domain.repository.DoctorRepository
import com.crombie.opthicare.domain.repository.FileRepository
import com.crombie.opthicare.domain.repository.LicenseRepository
import com.crombie.opthicare.domain.repository.MqttRepository
import com.crombie.opthicare.domain.repository.PatientRepository
import com.crombie.opthicare.domain.usecase.AddUserUseCase
import com.crombie.opthicare.domain.usecase.CreateLicenseUseCase
import com.crombie.opthicare.domain.usecase.DetermineStartDestinationUseCase
import com.crombie.opthicare.domain.usecase.FileUploadUseCase
import com.crombie.opthicare.domain.usecase.GetDoctorDataUseCase
import com.crombie.opthicare.domain.usecase.GetLocalIpUseCase
import com.crombie.opthicare.domain.usecase.MqttUseCase
import com.crombie.opthicare.domain.usecase.SaveDoctorDataUseCase
import com.crombie.opthicare.domain.usecase.SavePatientUseCase
import com.crombie.opthicare.domain.usecase.SearchPatientUseCase
import com.crombie.opthicare.domain.usecase.StartBrokerUseCase
import com.crombie.opthicare.domain.usecase.StopBrokerUseCase
import com.crombie.opthicare.domain.usecase.UpdateDoctorDataUseCase
import com.crombie.opthicare.domain.usecase.UpdateUserUseCase
import com.crombie.opthicare.domain.usecase.ValidateLicenseUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(ViewModelComponent::class)
object DomainModule {

    @Provides
    fun provideSaveDoctorDataUseCase(
        repository: DoctorRepository
    ): SaveDoctorDataUseCase = SaveDoctorDataUseCase(repository)

    @Provides
    fun provideGetDoctorDataUseCase(
        repository: DoctorRepository
    ): GetDoctorDataUseCase = GetDoctorDataUseCase(repository)

    @Provides
    fun provideUpdateDoctorDataUseCase(
        repository: DoctorRepository
    ): UpdateDoctorDataUseCase = UpdateDoctorDataUseCase(repository)

    @Provides
    fun provideDetermineStartDestinationUseCase(
        startBrokerUseCase: StartBrokerUseCase,
        repository: DoctorRepository,
        mqttRepository: MqttRepository,
        validateLicenseUseCase: ValidateLicenseUseCase
    ): DetermineStartDestinationUseCase =
        DetermineStartDestinationUseCase(startBrokerUseCase,repository, mqttRepository, validateLicenseUseCase)

    @Provides
    fun provideMqttUseCase(
        repository: MqttRepository
    ): MqttUseCase = MqttUseCase(repository)

    @Provides
    fun provideSavePatientUseCase(
        repository: PatientRepository
    ): SavePatientUseCase = SavePatientUseCase(repository)

    @Provides
    fun provideValidateLicenseUseCase(
        repository: LicenseRepository
    ): ValidateLicenseUseCase = ValidateLicenseUseCase(repository)

    @Provides
    fun provideCreateLicenseUseCase(
        repository: LicenseRepository
    ): CreateLicenseUseCase = CreateLicenseUseCase(repository)

    @Provides
    fun provideSearchPatientUseCase(
        repository: PatientRepository
    ): SearchPatientUseCase = SearchPatientUseCase(repository)

    @Provides
    fun provideFileUseCase(
        repository: FileRepository
    ): FileUploadUseCase = FileUploadUseCase(repository)
}

@Module
@InstallIn(SingletonComponent::class)
object BrokerModule {
    @Provides
    fun provideStartBroker(repo: BrokerRepository) = StartBrokerUseCase(repo)

    @Provides
    fun provideStopBroker(repo: BrokerRepository) = StopBrokerUseCase(repo)

    @Provides
    fun provideGetLocalIp(repo: BrokerRepository) = GetLocalIpUseCase(repo)

    @Provides
    fun provideAddUser(auth: InMemoryAuthenticator) = AddUserUseCase(auth)

    @Provides
    fun provideUpdateUser(auth: InMemoryAuthenticator) = UpdateUserUseCase(auth)
}