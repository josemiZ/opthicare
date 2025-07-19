package com.crombie.opthicare.presentation.ui.broker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.theme.AccentBlue
import com.crombie.opthicare.presentation.ui.theme.BackgroundLight
import com.crombie.opthicare.presentation.ui.theme.GrayLightBlue
import com.crombie.opthicare.presentation.ui.theme.PrimaryDark
import com.crombie.opthicare.presentation.ui.theme.PrimaryDarkest
import com.crombie.opthicare.presentation.ui.theme.SecondaryText

@Composable
fun NetworkConfigurationScreen(
    ipAddress: String,
    networkName: String,
    connectionType: String,
    mqttPort: String,
    isMqttListening: Boolean,
    onOpenMessages: () -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(16.dp)
    ) {
        Button(
            onClick = onOpenMessages,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Icon(Icons.Default.MailOutline, contentDescription = null)
        }
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Settings, contentDescription = null, tint = AccentBlue)
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.technical_configuration),
                style = MaterialTheme.typography.headlineSmall.copy(color = PrimaryDarkest)
            )
        }

        Text(
            text = stringResource(R.string.admin_panel),
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // Estado de red
        AssistChip(
            leadingIcon = {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32))
            },
            onClick = {},
            label = {
                Text(stringResource(R.string.network_detected), color = Color(0xFF2E7D32))
            },
            enabled = false
        )

        Spacer(Modifier.height(16.dp))

        // IP & MQTT Boxes
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // IP Local
            NetworkCard(title = stringResource(R.string.local_ip_address)) {
                Text(text = "$connectionType - $networkName", color = SecondaryText)
                Spacer(Modifier.height(8.dp))
                Text(ipAddress, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                Spacer(Modifier.height(8.dp))
                Row {
                    Text(stringResource(R.string.conection_type), color = SecondaryText)
                    Text(connectionType, fontWeight = FontWeight.Bold, color = PrimaryDark)
                }
                Row {
                    Text(stringResource(R.string.network), color = SecondaryText)
                    Text(networkName, fontWeight = FontWeight.Bold, color = PrimaryDark)
                }
            }

            // MQTT
            NetworkCard(title = stringResource(R.string.mqtt_port)) {
                Text(stringResource(R.string.messaging_broker), color = SecondaryText)
                Spacer(Modifier.height(8.dp))
                Box(
                    Modifier
                        .background(Color(0xFFF3F6FA), shape = RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    Text(mqttPort, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                }
                Spacer(Modifier.height(8.dp))
                Row {
                    Text(stringResource(R.string.protocol), color = SecondaryText)
                    Text(stringResource(R.string.mqtt), fontWeight = FontWeight.Bold, color = PrimaryDark)
                }
                Row {
                    Text(stringResource(R.string.state), color = SecondaryText)
                    StatusBadge(isMqttListening)
                }
            }
        }
    }
}

@Composable
fun RowScope.NetworkCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        modifier = Modifier.weight(1f)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Spacer(Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            }
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Column(Modifier.padding(vertical = 4.dp)) {
        Text(label, color = SecondaryText)
        Box(
            Modifier
                .fillMaxWidth()
                .background(GrayLightBlue.copy(alpha = 0.3f), shape = RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Text(value, fontWeight = FontWeight.Medium, color = PrimaryDarkest)
        }
    }
}

@Composable
fun StatusBadge(isListening: Boolean) {
    Box(
        Modifier
            .background(
                color = if (isListening) Color(0xFFDFF6E2) else Color(0xFFFFEBEE),
                shape = RoundedCornerShape(50)
            )
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = if (isListening) stringResource(R.string.listening) else stringResource(R.string.disconnected),
            color = if (isListening) Color(0xFF2E7D32) else Color(0xFFD32F2F),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}