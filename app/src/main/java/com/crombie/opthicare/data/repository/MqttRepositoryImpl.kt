package com.crombie.opthicare.data.repository

import com.crombie.opthicare.data.local.datastore.MqttConnectionPrefs
import com.crombie.opthicare.domain.model.MqttConnectionModel
import com.crombie.opthicare.domain.repository.MqttRepository
import com.hivemq.client.mqtt.MqttClientState
import com.hivemq.client.mqtt.datatypes.MqttQos
import com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.future.await
import javax.inject.Inject

class MqttRepositoryImpl @Inject constructor(
    private val mqttClient: Mqtt3AsyncClient,
    private val mqttConnectionPrefs: MqttConnectionPrefs
) : MqttRepository {

    private val _isConnected = MutableStateFlow(MqttConnectionModel(false, null))
    override val isConnected: StateFlow<MqttConnectionModel> = _isConnected.asStateFlow()
    override val isConnectedToMqtt: Flow<Boolean> = mqttConnectionPrefs.hasConnectedToMqtt()

    override fun isClientConnected(): Boolean {
        return mqttClient.state == MqttClientState.CONNECTED
    }

    override suspend fun connect() {
        if (mqttClient.state == MqttClientState.CONNECTED) {
            _isConnected.value = _isConnected.value.copy(isSuccess = true)
            return
        }

        try {
            mqttClient.connectWith()
                .cleanSession(true)  // Para MQTT 3
                .send()
                .join()  // Bloqueamos hasta conexión completa

            mqttConnectionPrefs.setHasConnectedToMqtt(true)
            _isConnected.value = _isConnected.value.copy(isSuccess = true)
        } catch (e: Exception) {
            mqttConnectionPrefs.setHasConnectedToMqtt(false)
            _isConnected.value = _isConnected.value.copy(isSuccess = false, error = e.message)
        }
    }

    override suspend fun publish(topic: String, message: String): Boolean {
        return try {
            mqttClient.publishWith()
                .topic(topic)
                .qos(MqttQos.EXACTLY_ONCE)
                .payload(message.toByteArray())
                .send()
                .await()
            true
        } catch (e: Exception) {
            _isConnected.value = _isConnected.value.copy(isSuccess = false, error = e.message)
            false
        }
    }

    override suspend fun disconnect() {
        try {
            mqttClient.disconnect().join()
        } catch (_: Exception) {
        }
        mqttConnectionPrefs.setHasConnectedToMqtt(false)
        _isConnected.value = _isConnected.value.copy(isSuccess = false)
    }

    override fun subscribe(topic: String): Flow<String> = callbackFlow {
        val subscription = mqttClient.subscribeWith()
            .topicFilter(topic)
            .qos(MqttQos.AT_MOST_ONCE)
            .callback { publish ->
                trySend(String(publish.payloadAsBytes)).isSuccess
            }
            .send()

        subscription.whenComplete { _, throwable ->
            if (throwable != null) {
                close(throwable)
            }
        }

        awaitClose {
            mqttClient.unsubscribeWith().topicFilter(topic).send()
        }
    }.flowOn(Dispatchers.IO)

    override fun subscribeAll(): Flow<Pair<String, String>> = callbackFlow {
        mqttClient.subscribeWith()
            .topicFilter("#") // todos los tópicos
            .qos(MqttQos.AT_MOST_ONCE)
            .callback { publish ->
                val topic = publish.topic.toString()
                val payload = String(publish.payloadAsBytes)
                trySend(topic to payload).isSuccess
            }
            .send()

        awaitClose {
            mqttClient.unsubscribeWith().topicFilter("#").send()
        }
    }.flowOn(Dispatchers.IO)
}