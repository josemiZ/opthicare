package com.crombie.opthicare.data.remote

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class NsdServiceRegistrar @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager
    private var registrationListener: NsdManager.RegistrationListener? = null

    fun registerBrokerService(port: Int, serviceName: String = "mqtt-broker") {
        val serviceInfo = NsdServiceInfo().apply {
            this.serviceName = serviceName
            serviceType = "_mqtt._tcp."  // Tipo de servicio MQTT
            this.port = port
        }

        registrationListener = object : NsdManager.RegistrationListener {
            override fun onServiceRegistered(serviceInfo1: NsdServiceInfo) {
                Log.i("NSD", "Servicio registrado como: ${serviceInfo1.serviceName}")
            }

            override fun onRegistrationFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
                Log.e("NSD", "Fallo al registrar servicio: $errorCode")
            }

            override fun onServiceUnregistered(serviceInfo: NsdServiceInfo) {
                Log.i("NSD", "Servicio eliminado: ${serviceInfo.serviceName}")
            }

            override fun onUnregistrationFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
                Log.e("NSD", "Fallo al eliminar servicio: $errorCode")
            }
        }

        nsdManager.registerService(serviceInfo, NsdManager.PROTOCOL_DNS_SD, registrationListener)
    }

    fun unregisterBrokerService() {
        registrationListener?.let { nsdManager.unregisterService(it) }
        registrationListener = null
    }
}