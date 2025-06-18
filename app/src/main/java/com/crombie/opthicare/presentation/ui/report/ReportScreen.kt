package com.crombie.opthicare.presentation.ui.report

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ReportScreen() {
    Column(modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
    ) {
        PatientInfoSection(
            name = "María Elena",
            lastName = "González Rodríguez",
            gender = "Femenino",
            id = "12.345.678",
            age = 45,
            date = "15/12/2024"
        )
        VisualAcuitySection(right = "8/10", left = "7/10")
        ColorBlindnessSection()
        MacularVisionSection()
        VisualFieldSection()
    }
}