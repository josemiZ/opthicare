package com.crombie.opthicare.data.local.datastore

import android.content.Context
import android.net.wifi.WifiManager
import com.crombie.opthicare.data.remote.NsdServiceRegistrar
import com.crombie.opthicare.domain.model.BrokerStatus
import dagger.hilt.android.qualifiers.ApplicationContext
import io.moquette.broker.Server
import io.moquette.broker.config.MemoryConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.net.InetAddress
import java.util.Properties
import javax.inject.Inject

class LocalMqttBroker @Inject constructor(
    @ApplicationContext private val context: Context,
    private val authenticator: InMemoryAuthenticator,
    private val nsdRegistrar: NsdServiceRegistrar
) {

    private val server = Server()
    private var isRunning = false

    private val _status = MutableStateFlow<BrokerStatus>(BrokerStatus.Idle)
    val status: StateFlow<BrokerStatus> = _status.asStateFlow()

    suspend fun startBroker(port: Int) = withContext(Dispatchers.IO) {
        if (isRunning) return@withContext

        _status.value = BrokerStatus.Starting

        try {
            val props = Properties().apply {
                setProperty("port", port.toString())
                setProperty("host", getLocalIpAddress())
            }
            server.startServer(
                MemoryConfig(props),
                listOf(),
                null,
                authenticator,
                null
            )
            nsdRegistrar.registerBrokerService(port)
            isRunning = true
            _status.value = BrokerStatus.Started
        } catch (e: Exception) {
            _status.value = BrokerStatus.Error(e.message ?: "Error desconocido")
        }
    }

    suspend fun stopBroker() = withContext(Dispatchers.IO) {
        if (isRunning) {
            server.stopServer()
            nsdRegistrar.unregisterBrokerService()
            isRunning = false
            _status.value = BrokerStatus.Idle
        }
    }

    fun getLocalIpAddress(): String {
        val wifiManager = context.getSystemService(Context.WIFI_SERVICE) as WifiManager
        val ipAddress = wifiManager.connectionInfo.ipAddress
        return InetAddress.getByAddress(
            byteArrayOf(
                (ipAddress and 0xff).toByte(),
                (ipAddress shr 8 and 0xff).toByte(),
                (ipAddress shr 16 and 0xff).toByte(),
                (ipAddress shr 24 and 0xff).toByte()
            )
        ).hostAddress ?: "127.0.0.1"
    }
}