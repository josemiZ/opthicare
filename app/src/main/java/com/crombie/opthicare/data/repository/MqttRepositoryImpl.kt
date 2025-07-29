package com.crombie.opthicare.data.repository

import com.crombie.opthicare.data.local.datastore.MqttConnectionPrefs
import com.crombie.opthicare.data.remote.NsdServiceDiscovery
import com.crombie.opthicare.domain.model.MqttConnectionModel
import com.crombie.opthicare.domain.repository.MqttRepository
import com.hivemq.client.mqtt.MqttClient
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
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.future.await
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject

class MqttRepositoryImpl @Inject constructor(
    private val nsdDiscovery: NsdServiceDiscovery,
    private val mqttConnectionPrefs: MqttConnectionPrefs
) : MqttRepository {

    private var mqttClient: Mqtt3AsyncClient? = null
    private val _isConnected = MutableStateFlow(MqttConnectionModel(false, null))
    override val isConnected: StateFlow<MqttConnectionModel> = _isConnected.asStateFlow()
    override val isConnectedToMqtt: Flow<Boolean> = mqttConnectionPrefs.hasConnectedToMqtt()

    /**
     * Crea el cliente MQTT si no existe.
     */
    private suspend fun createClient() = withContext(Dispatchers.IO) {
        if (mqttClient == null) {
            val broker = nsdDiscovery.discoverBroker()
                ?: throw Exception("No se encontró el broker MQTT en la red local")

            mqttClient = MqttClient.builder()
                .useMqttVersion3()
                .identifier(UUID.randomUUID().toString())
                .serverHost(broker.first)   // IP descubierta
                .serverPort(broker.second)  // Puerto descubierto
                .buildAsync()
        }
    }

    override suspend fun isClientConnected(): Boolean {
        createClient()
        return mqttClient?.state == MqttClientState.CONNECTED
    }

    override suspend fun connect() = withContext(Dispatchers.IO) {
        createClient()

        if (mqttClient?.state == MqttClientState.CONNECTED) {
            _isConnected.value = MqttConnectionModel(true, null)
            return@withContext
        }

        try {
            mqttClient!!.connectWith()
                .cleanSession(true)
                .send()
                .join()

            mqttConnectionPrefs.setHasConnectedToMqtt(true)
            _isConnected.value = MqttConnectionModel(true, null)
        } catch (e: Exception) {
            mqttConnectionPrefs.setHasConnectedToMqtt(false)
            _isConnected.value = MqttConnectionModel(false, e.message)
        }
    }

    override suspend fun publish(topic: String, message: String): Boolean =
        withContext(Dispatchers.IO) {
            createClient()
            return@withContext try {
                checkConnected()
                mqttClient!!.publishWith()
                    .topic(topic)
                    .qos(MqttQos.EXACTLY_ONCE)
                    .payload(message.toByteArray())
                    .send()
                    .await()
                true
            } catch (e: Exception) {
                _isConnected.value = MqttConnectionModel(false, e.message)
                false
            }
        }

    override suspend fun disconnect() = withContext(Dispatchers.IO) {
        try {
            mqttClient?.disconnect()?.join()
        } catch (_: Exception) {
        }
        mqttClient = null
        mqttConnectionPrefs.setHasConnectedToMqtt(false)
        _isConnected.value = MqttConnectionModel(false, null)
    }

    override fun subscribe(topic: String): Flow<String> = flow {
        createClient()
        checkConnected()

        callbackFlow {
            val subscription = mqttClient!!.subscribeWith()
                .topicFilter(topic)
                .qos(MqttQos.AT_MOST_ONCE)
                .callback { publish ->
                    trySend(String(publish.payloadAsBytes)).isSuccess
                }
                .send()

            subscription.whenComplete { _, throwable ->
                if (throwable != null) close(throwable)
            }

            awaitClose {
                mqttClient?.unsubscribeWith()?.topicFilter(topic)?.send()
            }
        }.collect { emit(it) }
    }.flowOn(Dispatchers.IO)

    override fun subscribeAll(): Flow<Pair<String, String>> = flow {
        createClient()
        checkConnected()

        callbackFlow {
            mqttClient!!.subscribeWith()
                .topicFilter("#")
                .qos(MqttQos.AT_MOST_ONCE)
                .callback { publish ->
                    val topic = publish.topic.toString()
                    val payload = String(publish.payloadAsBytes)
                    trySend(topic to payload).isSuccess
                }
                .send()

            awaitClose {
                mqttClient?.unsubscribeWith()?.topicFilter("#")?.send()
            }
        }.collect { emit(it) }
    }.flowOn(Dispatchers.IO)

    private fun checkConnected() {
        if (mqttClient?.state != MqttClientState.CONNECTED) {
            throw IllegalStateException("MQTT client is not connected.")
        }
    }
}