package com.crombie.opthicare.domain.model

sealed class BrokerStatus {
    data object Idle : BrokerStatus()
    data object Starting : BrokerStatus()
    data object Started : BrokerStatus()
    data class Error(val message: String) : BrokerStatus()
}