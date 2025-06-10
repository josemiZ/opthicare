package com.crombie.opthicare.presentation.ui.configuration

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import com.crombie.opthicare.presentation.utils.ThemePreview

@Composable
fun VRConfigurationView(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(all = 16.dp)
    ) {
        Text(text = stringResource(R.string.under_construction))
    }
}

@ThemePreview
@Composable
private fun Preview() {
    OpthiCareTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            VRConfigurationView(modifier = Modifier.padding(it))
        }
    }
}