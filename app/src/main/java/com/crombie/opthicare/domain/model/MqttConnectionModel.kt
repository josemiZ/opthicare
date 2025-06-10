package com.crombie.opthicare.domain.model

data class MqttConnectionModel(
    val isSuccess: Boolean,
    val error: String?
)