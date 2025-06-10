package com.crombie.opthicare.presentation.utils

import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.CalibrationStatus
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

object CalibrationStatusSerializer : KSerializer<CalibrationStatus> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("CalibrationStatus", PrimitiveKind.INT)

    override fun serialize(encoder: Encoder, value: CalibrationStatus) {
        encoder.encodeInt(value.value)
    }

    override fun deserialize(decoder: Decoder): CalibrationStatus {
        val intValue = decoder.decodeInt()
        return CalibrationStatus.fromInt(intValue)
    }
}
