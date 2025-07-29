package com.crombie.opthicare.data.repository

import com.crombie.opthicare.data.local.datastore.LocalMqttBroker
import com.crombie.opthicare.domain.model.BrokerConfigModel
import com.crombie.opthicare.domain.model.BrokerStatus
import com.crombie.opthicare.domain.repository.BrokerRepository
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class BrokerRepositoryImpl @Inject constructor(
    private val broker: LocalMqttBroker
) : BrokerRepository {
    override val status: StateFlow<BrokerStatus>
        get() = broker.status
    override suspend fun start(config: BrokerConfigModel) = broker.startBroker(config.port)
    override suspend fun stop() = broker.stopBroker()
    override fun getLocalIp(): String = broker.getLocalIpAddress()
}