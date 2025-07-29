package com.crombie.opthicare.domain.repository

import com.crombie.opthicare.domain.model.MqttConnectionModel
import kotlinx.coroutines.flow.Flow

interface MqttRepository {
    val isConnected: Flow<MqttConnectionModel>
    val isConnectedToMqtt: Flow<Boolean>
    suspend fun isClientConnected(): Boolean
    suspend fun connect()
    suspend fun publish(topic: String, message: String): Boolean
    fun subscribe(topic: String): Flow<String>
    suspend fun disconnect()
    fun subscribeAll(): Flow<Pair<String, String>>
}