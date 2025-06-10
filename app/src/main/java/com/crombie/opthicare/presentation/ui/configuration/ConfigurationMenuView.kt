package com.crombie.opthicare.presentation.ui.configuration

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.navigation.MainNavigationComponents
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import com.crombie.opthicare.presentation.utils.ThemePreview

@Composable
fun ConfigurationMenuView(modifier: Modifier = Modifier, onNavigationClicked: (MainNavigationComponents) -> Unit = {}) {
    Column(modifier = modifier.padding(all = 16.dp)) {
        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        onNavigationClicked.invoke(MainNavigationComponents.DoctorConfiguration)
                    }
            ) {
               Text(text = stringResource(R.string.doctor_information))
            }
        }
        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        onNavigationClicked.invoke(MainNavigationComponents.VRConfiguration)
                    }
            ) {
                Text(text = stringResource(R.string.setup_vr_connection))
            }
        }
        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        onNavigationClicked.invoke(MainNavigationComponents.AdminConfiguration)
                    }
            ) {
                Text(text = stringResource(R.string.setup_admin_configuration))
            }
        }
        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        onNavigationClicked.invoke(MainNavigationComponents.LicenseValidation)
                    }
            ) {
                Text(text = stringResource(R.string.validate_license))
            }
        }
    }
}

@ThemePreview
@Composable
private fun Preview() {
    OpthiCareTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            ConfigurationMenuView(modifier = Modifier.padding(it))
        }
    }
}