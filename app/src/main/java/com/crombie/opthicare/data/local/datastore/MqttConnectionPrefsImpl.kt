package com.crombie.opthicare.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MqttConnectionPrefsImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : MqttConnectionPrefs {

    companion object {
        private val HAS_CONNECTED_KEY = booleanPreferencesKey("has_connected_to_mqtt")
    }

    override suspend fun setHasConnectedToMqtt(value: Boolean) {
        dataStore.edit { prefs ->
            prefs[HAS_CONNECTED_KEY] = value
        }
    }

    override fun hasConnectedToMqtt(): Flow<Boolean> {
        return dataStore.data
            .map { prefs -> prefs[HAS_CONNECTED_KEY] ?: false }
    }
}