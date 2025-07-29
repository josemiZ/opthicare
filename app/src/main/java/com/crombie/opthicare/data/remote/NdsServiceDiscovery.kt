package com.crombie.opthicare.data.remote

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import kotlin.coroutines.resume

class NsdServiceDiscovery @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager

    suspend fun discoverBroker(timeoutMs: Long = 5000): Pair<String, Int>? =
        suspendCancellableCoroutine { continuation ->
            var listener: NsdManager.DiscoveryListener? = null
            var isStopped = false

            fun stopDiscoverySafely() {
                if (!isStopped && listener != null) {
                    try {
                        nsdManager.stopServiceDiscovery(listener!!)
                    } catch (e: IllegalArgumentException) {
                        Log.w("NSD", "Listener not registered or already stopped.")
                    }
                    isStopped = true
                }
            }

            listener = object : NsdManager.DiscoveryListener {
                override fun onDiscoveryStarted(serviceType: String) {
                    Log.d("NSD", "Discovery started for $serviceType")
                }

                override fun onServiceFound(service: NsdServiceInfo) {
                    if (service.serviceType.contains("_mqtt._tcp.")) {
                        Log.d("NSD", "MQTT service found: ${service.serviceName}")
                        nsdManager.resolveService(service, object : NsdManager.ResolveListener {
                            override fun onServiceResolved(info: NsdServiceInfo) {
                                Log.d("NSD", "Service resolved: ${info.host.hostAddress}:${info.port}")
                                if (continuation.isActive) {
                                    continuation.resume(info.host.hostAddress to info.port)
                                }
                                stopDiscoverySafely()
                            }

                            override fun onResolveFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
                                Log.e("NSD", "Resolve failed: $errorCode")
                            }
                        })
                    }
                }

                override fun onServiceLost(service: NsdServiceInfo) {
                    Log.d("NSD", "Service lost: ${service.serviceName}")
                }

                override fun onDiscoveryStopped(serviceType: String) {
                    Log.d("NSD", "Discovery stopped")
                }

                override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
                    Log.e("NSD", "Start discovery failed: $errorCode")
                    stopDiscoverySafely()
                    if (continuation.isActive) continuation.resume(null)
                }

                override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) {
                    Log.e("NSD", "Stop discovery failed: $errorCode")
                    stopDiscoverySafely()
                    if (continuation.isActive) continuation.resume(null)
                }
            }

            nsdManager.discoverServices("_mqtt._tcp.", NsdManager.PROTOCOL_DNS_SD, listener!!)

            // Cancelar si la coroutine es cancelada
            continuation.invokeOnCancellation {
                stopDiscoverySafely()
            }

            // Timeout
            CoroutineScope(Dispatchers.IO).launch {
                delay(timeoutMs)
                if (continuation.isActive) {
                    stopDiscoverySafely()
                    continuation.resume(null)
                }
            }
        }
}