package com.crombie.opthicare.domain.repository

import com.crombie.opthicare.domain.model.BrokerStatus
import com.crombie.opthicare.domain.model.BrokerConfigModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface BrokerRepository {
    suspend fun start(config: BrokerConfigModel)
    suspend fun stop()
    fun getLocalIp(): String
    val status: StateFlow<BrokerStatus>
}