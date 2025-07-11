package com.crombie.opthicare.presentation.ui.admin

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LicenseUpdateStep(
    currentDate: Date,
    selectedDate: Date?,
    onSelectDateClick: () -> Unit,
    onSave: () -> Unit
) {
    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    Column(
        Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.update_license),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(24.dp))

        Text(stringResource(R.string.current_expiration_date), fontWeight = FontWeight.SemiBold)
        Text(formatter.format(currentDate), color = Color.Gray)

        Spacer(Modifier.height(16.dp))

        Text(stringResource(R.string.select_new_expiration_date), fontWeight = FontWeight.SemiBold)

        OutlinedButton(
            onClick = onSelectDateClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.DateRange, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(stringResource(R.string.select_date))
        }

        selectedDate?.let {
            Spacer(Modifier.height(8.dp))
            Text(stringResource(R.string.new_selected_date, formatter.format(it)), fontWeight = FontWeight.Medium)
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onSave,
            enabled = selectedDate != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.save))
        }
    }
}