package com.crombie.opthicare.presentation.ui.testselection

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class TestResult(
    @SerialName("agudeza_visual")
    val visualAcuity: VisualAcuityResult? = null,
    @SerialName("daltonismo")
    val colorBlindness: ColorBlindnessResult? = null,
    @SerialName("macula")
    val macula: MaculaResult? = null
) : Parcelable

@Serializable
@Parcelize
data class VisualAcuityResult(
    @SerialName("ojo_izquierdo")
    val leftEye: VisualAcuityEye,
    @SerialName("ojo_derecho")
    val rightEye: VisualAcuityEye
) : Parcelable

@Serializable
@Parcelize
data class VisualAcuityEye(
    @SerialName("correct")
    val correct: Int,
    @SerialName("total")
    val total: Int
) : Parcelable {
    val accuracy: String
        get() = "${correct}/${total}"
}

@Serializable
@Parcelize
data class ColorBlindnessResult(
    @SerialName("resultado")
    val result: String,
    @SerialName("porcentaje_errores")
    val errorPercentage: Int,
    @SerialName("criterio")
    val criteria: String
) : Parcelable

@Serializable
@Parcelize
data class MaculaResult(
    @SerialName("ojo_derecho")
    val rightEye: MaculaEye,
    @SerialName("ojo_izquierdo")
    val leftEye: MaculaEye
) : Parcelable

@Serializable
@Parcelize
data class MaculaEye(
    @SerialName("codigo")
    val code: MaculaCode,
    @SerialName("descripcion")
    val description: String,
) : Parcelable

@Serializable
@Parcelize
enum class MaculaCode : Parcelable {
    @SerialName("SD00")
    NO_DEFORMATION,

    @SerialName("CD01")
    DEFORMATION_FIRST_QUADRANT,

    @SerialName("CD02")
    DEFORMATION_SECOND_QUADRANT,

    @SerialName("CD03")
    DEFORMATION_THIRD_QUADRANT,

    @SerialName("CD04")
    DEFORMATION_FOURTH_QUADRANT,
}

fun TestResult.getCompletedTestTypes(): List<TestType> {
    val completed = mutableListOf<TestType>()
    if (visualAcuity != null) completed.add(TestType.VISUAL_ACUITY)
    if (colorBlindness != null) completed.add(TestType.COLOR_BLINDNESS)
    if (macula != null) completed.add(TestType.MACULA)
    return completed
}