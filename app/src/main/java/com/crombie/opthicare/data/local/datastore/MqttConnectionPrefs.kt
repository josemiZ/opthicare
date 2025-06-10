package com.crombie.opthicare.data.local.datastore

import kotlinx.coroutines.flow.Flow

interface MqttConnectionPrefs {
    suspend fun setHasConnectedToMqtt(value: Boolean)
    fun hasConnectedToMqtt(): Flow<Boolean>
}