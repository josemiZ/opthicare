package com.crombie.opthicare.presentation.ui.report

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.crombie.opthicare.R

@Composable
fun PatientInfoSection(
    name: String,
    lastName: String,
    gender: String,
    id: String,
    age: Int,
    date: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD1E4F3)) // Azul claro
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color(0xFF0F2C5C),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.patient),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF0F2C5C)
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    LabelText(stringResource(id = R.string.name), name)
                    LabelText(stringResource(id = R.string.document_number), id)
                }
                Column(modifier = Modifier.weight(1f)) {
                    LabelText(stringResource(id = R.string.lastname), lastName)
                    LabelText(stringResource(id = R.string.age), stringResource(R.string.x_years, age))
                }
                Column(modifier = Modifier.weight(1f)) {
                    LabelText(stringResource(id = R.string.gender), gender)
                    LabelText(stringResource(R.string.test_date), date)
                }
            }
        }
    }
}

@Composable
fun LabelText(label: String, value: String) {
    Row {
        Text(
            text = "$label: ",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F2C5C)
        )
        Text(text = value, color = Color(0xFF0F2C5C))
    }
}