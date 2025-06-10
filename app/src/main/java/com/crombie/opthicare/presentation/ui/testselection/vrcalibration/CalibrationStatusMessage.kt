package com.crombie.opthicare.presentation.ui.testselection.vrcalibration

import kotlinx.serialization.Serializable

@Serializable
data class CalibrationStatusMessage(
    val calibrationStatus: CalibrationStatus
)