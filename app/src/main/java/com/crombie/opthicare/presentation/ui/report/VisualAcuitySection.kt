package com.crombie.opthicare.presentation.ui.report

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crombie.opthicare.R

@Composable
fun VisualAcuitySection(right: String, left: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0073C4))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        stringResource(id = R.string.visual_acuity),
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                VisualEyeResult(stringResource(R.string.right_eye), right, Color(0xFF34C759)) // Green
                VisualEyeResult(stringResource(R.string.left_eye), left, Color(0xFFFFC300)) // Yellow
            }

            HorizontalDivider(Modifier.padding(vertical = 12.dp))

            Column(Modifier.padding(horizontal = 16.dp)) {
                Text(stringResource(R.string.expected_ideal_value_10_10), fontWeight = FontWeight.Bold, color = Color(0xFF0F2C5C))
                Spacer(Modifier.height(8.dp))
                StatusLabel(stringResource(R.string.no_blindness_detected), Color(0xFF34C759).copy(alpha = 0.15f), Color(0xFF34C759))
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun VisualEyeResult(label: String, value: String, badgeColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C5C))
        Spacer(Modifier.height(4.dp))
        Text(value, fontWeight = FontWeight.Bold, color = Color(0xFF0073C4))
        Spacer(Modifier.height(4.dp))
        StatusLabel(stringResource(R.string.value_found), badgeColor.copy(alpha = 0.15f), badgeColor)
    }
}

@Composable
fun StatusLabel(text: String, backgroundColor: Color, textColor: Color) {
    Box(
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(text = text, color = textColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}