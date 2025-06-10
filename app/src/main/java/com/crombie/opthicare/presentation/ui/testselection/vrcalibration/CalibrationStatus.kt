package com.crombie.opthicare.presentation.ui.testselection.vrcalibration

import com.crombie.opthicare.presentation.utils.CalibrationStatusSerializer
import kotlinx.serialization.Serializable

@Serializable(with = CalibrationStatusSerializer::class)
enum class CalibrationStatus(val value: Int) {
    NotStarted(0),
    Started(1),
    Finished(2);

    companion object {
        fun fromInt(value: Int): CalibrationStatus = entries.first { it.value == value }
    }
}