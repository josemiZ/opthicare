package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.MqttConnectionModel
import com.crombie.opthicare.domain.repository.MqttRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MqttUseCase @Inject constructor(
    private val repository: MqttRepository
) {
    val connectionState: Flow<MqttConnectionModel> = repository.isConnected

    suspend fun isClientConnected(): Boolean = repository.isClientConnected()
    suspend fun connect() = repository.connect()
    suspend fun disconnect() = repository.disconnect()
    suspend fun publish(topic: String, message: String): Boolean {
        return repository.publish(topic, message)
    }

    fun subscribe(topic: String): Flow<String> {
        return repository.subscribe(topic)
    }

    fun subscribeAll(): Flow<Pair<String, String>> = repository.subscribeAll()
}