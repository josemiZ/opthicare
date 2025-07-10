package com.crombie.opthicare.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.room.Room
import com.crombie.opthicare.data.local.database.AppDatabase
import com.crombie.opthicare.data.local.database.DoctorDao
import com.crombie.opthicare.data.local.database.PatientDao
import com.crombie.opthicare.data.local.datastore.MqttConnectionPrefs
import com.crombie.opthicare.data.local.datastore.MqttConnectionPrefsImpl
import com.crombie.opthicare.data.remote.FtpClient
import com.hivemq.client.mqtt.MqttClient
import com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.util.UUID
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    private const val DATASTORE_NAME = "mqtt_prefs.preferences_pb"

    @Provides
    @Singleton
    fun providePreferencesDataStore(
        @ApplicationContext context: Context
    ): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
            produceFile = { context.dataStoreFile(DATASTORE_NAME) }
        )
    }

    @Provides
    @Singleton
    fun provideMqttConnectionPrefs(
        dataStore: DataStore<Preferences>
    ): MqttConnectionPrefs {
        return MqttConnectionPrefsImpl(dataStore)
    }

    @Provides
    @Singleton
    fun providesMqttAsyncClient(): Mqtt5AsyncClient = MqttClient.builder()
        .useMqttVersion5()
        .identifier(UUID.randomUUID().toString())
        .serverHost("f576b912a8854866a426e4cbfae84acb.s1.eu.hivemq.cloud")
        .serverPort(8883)
        .sslWithDefaultConfig()
        .simpleAuth()
        .username("hivemq.webclient.1749667670652")
        .password("TMt6liA8rf7YVL&b?9>!".toByteArray())
        .applySimpleAuth()
        .buildAsync()

    @Provides
    @Singleton
    fun provideFtpClient(): FtpClient {
        return FtpClient(
            server = "ftp://151.106.106.195",
            username = "u627626038",
            password = "Dina7539%",
            port = 21
        )
    }

    @Provides
    fun provideRoomDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(context, AppDatabase::class.java, "Opthicare Database").build()

    @Provides
    fun provideDoctorDao(
        appDatabase: AppDatabase
    ): DoctorDao = appDatabase.doctorDao()

    @Provides
    fun providePatientDao(database: AppDatabase): PatientDao {
        return database.patientDao()
    }
}