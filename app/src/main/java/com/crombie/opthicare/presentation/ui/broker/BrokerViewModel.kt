package com.crombie.opthicare.presentation.ui.broker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.model.BrokerConfigModel
import com.crombie.opthicare.domain.model.BrokerStatus
import com.crombie.opthicare.domain.usecase.AddUserUseCase
import com.crombie.opthicare.domain.usecase.GetLocalIpUseCase
import com.crombie.opthicare.domain.usecase.MqttUseCase
import com.crombie.opthicare.domain.usecase.StartBrokerUseCase
import com.crombie.opthicare.domain.usecase.StopBrokerUseCase
import com.crombie.opthicare.domain.usecase.UpdateUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BrokerViewModel @Inject constructor(
    private val start: StartBrokerUseCase,
    private val stop: StopBrokerUseCase,
    private val addUser: AddUserUseCase,
    private val updateUser: UpdateUserUseCase,
    private val getIp: GetLocalIpUseCase,
    private val mqttUseCase: MqttUseCase
) : ViewModel() {

    val brokerStatus: StateFlow<BrokerStatus> = start.observeStatus()
    private val _messages = MutableStateFlow<List<BrokerMessage>>(emptyList())
    val messages: StateFlow<List<BrokerMessage>> = _messages.asStateFlow()

    private val publishTopic = "test/finish"

    init {
        viewModelScope.launch {
            mqttUseCase.connect()
            mqttUseCase.subscribeAll().collect { (topic, payload) ->
                val message = BrokerMessage(topic, payload, System.currentTimeMillis())
                _messages.update { current -> current + message }
            }
        }
    }

    suspend fun sendJsonMessage() {
        val json = """
            {
  "agudeza_visual": {
    "ojo_derecho": {
      "correct": 7,
      "total": 10
    },
    "ojo_izquierdo": {
      "correct": 7,
      "total": 10
    }
  },
  "daltonismo": {
    "resultado": "presenta daltonismo",
    "porcentaje_errores": 40,
    "criterio": "Más del 25% de errores en la identificación de los discos"
  },
  "macula": {
    "ojo_derecho": {
      "codigo": "CD04",
      "descripcion": "Deformación en cuadrante inferior derecho",
      "imagen_asociada": "DEF_INF_DER.jpg"
    },
    "ojo_izquierdo": {
      "codigo": "SD00",
      "descripcion": "Sin deformación percibida",
      "imagen_asociada": "Lineas_Rectas.jpg"
    }
  }
}
        """.trimIndent()
        mqttUseCase.publish(publishTopic, json)
    }

    fun startBroker(port: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            start(BrokerConfigModel(port))
        }
    }

    fun stopBroker() {
        viewModelScope.launch(Dispatchers.IO) {
            stop()
        }
    }
    fun addUser(user: String, pass: String) = addUser.invoke(user, pass)
    fun updateUser(user: String, pass: String) = updateUser.invoke(user, pass)
    fun getIp(): String = getIp.invoke()
}
