package com.crombie.opthicare.presentation.ui.common

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CommonButton(text: String, modifier: Modifier = Modifier, isEnable: Boolean = true, onClick: () -> Unit = {}) {
    Button(onClick = onClick, enabled = isEnable, modifier = modifier) {
        Text(text = text)
    }
}