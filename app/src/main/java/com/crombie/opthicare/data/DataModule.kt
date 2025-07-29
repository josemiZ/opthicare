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
import com.crombie.opthicare.data.local.datastore.InMemoryAuthenticator
import com.crombie.opthicare.data.local.datastore.LocalMqttBroker
import com.crombie.opthicare.data.local.datastore.MqttConnectionPrefs
import com.crombie.opthicare.data.local.datastore.MqttConnectionPrefsImpl
import com.crombie.opthicare.data.remote.FtpClient
import com.crombie.opthicare.data.remote.NsdServiceDiscovery
import com.crombie.opthicare.data.remote.NsdServiceRegistrar
import com.hivemq.client.mqtt.MqttClient
import com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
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
    fun providesMqttAsyncClient(): Mqtt3AsyncClient {
        return MqttClient.builder()
            .useMqttVersion3()
            .identifier(UUID.randomUUID().toString())
            .serverHost("mqtt-broker.local")
            .serverPort(1883)
            .buildAsync()
    }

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

    @Provides @Singleton
    fun provideAuthenticator(): InMemoryAuthenticator = InMemoryAuthenticator()

    @Provides @Singleton
    fun provideNdsServiceRegistrar(
        @ApplicationContext context: Context
    ) = NsdServiceRegistrar(context)

    @Provides @Singleton
    fun provideNdsServiceDiscovery(
        @ApplicationContext context: Context
    ) = NsdServiceDiscovery(context)

    @Provides @Singleton
    fun provideBroker(
        @ApplicationContext context: Context,
        auth: InMemoryAuthenticator,
        nsdRegistrar: NsdServiceRegistrar
    ) = LocalMqttBroker(context, auth, nsdRegistrar)
}