package com.crombie.opthicare.presentation.ui.common

import androidx.compose.foundation.layout.width
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

@Composable
fun CommonTextField(value: TextFieldValue, placeholder: String, onValueChange: (TextFieldValue) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = placeholder) },
        placeholder = { Text(text = placeholder) },
        modifier = Modifier.width(320.dp)
    )
}