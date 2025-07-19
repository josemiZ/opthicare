package com.crombie.opthicare.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import com.crombie.opthicare.domain.model.BrokerStatus
import com.crombie.opthicare.presentation.ui.broker.BrokerMessagesScreen
import com.crombie.opthicare.presentation.ui.broker.BrokerViewModel
import com.crombie.opthicare.presentation.ui.broker.NetworkConfigurationScreen
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class BrokerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OpthiCareTheme {
                val viewModel by viewModels<BrokerViewModel>()
                val port by remember { mutableIntStateOf(1883) }
                val ipAddress by remember { mutableStateOf(viewModel.getIp()) }
                val status by viewModel.brokerStatus.collectAsState()
                val messages by viewModel.messages.collectAsState()
                var showMessagesScreen by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    viewModel.startBroker(port)
                }

                if (showMessagesScreen) {
                    BrokerMessagesScreen(
                        messages = messages,
                        onSendMessage = {
                            // Llamar función del VM para enviar el JSON
                            lifecycleScope.launch {
                                viewModel.sendJsonMessage()
                            }
                        },
                        onBack = { showMessagesScreen = false }
                    )
                } else {
                    NetworkConfigurationScreen(
                        ipAddress = ipAddress,
                        networkName = "Wifi",
                        connectionType = "Wifi",
                        mqttPort = port.toString(),
                        isMqttListening = status == BrokerStatus.Started,
                        onOpenMessages = { showMessagesScreen = true }
                    )
                }
            }
        }
    }
}