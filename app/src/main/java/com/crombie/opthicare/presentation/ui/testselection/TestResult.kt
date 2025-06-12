package com.crombie.opthicare.presentation.ui.testselection

import kotlinx.serialization.Serializable

@Serializable
data class TestResult(
    val visualAcuity: VisualAcuityResult? = null,
    val colorBlindness: ColorBlindnessResult? = null,
    val macula: MaculaResult? = null
)

@Serializable
data class VisualAcuityResult(
    val leftEye: Int,
    val rightEye: Int
)

@Serializable
data class ColorBlindnessResult(
    val eye: Int
)

@Serializable
data class MaculaResult(
    val firstQuarter: Boolean,
    val secondQuarter: Boolean,
    val thirdQuarter: Boolean,
    val fourthQuarter: Boolean
)

fun TestResult.getCompletedTestTypes(): List<TestType> {
    val completed = mutableListOf<TestType>()
    if (visualAcuity != null) completed.add(TestType.VISUAL_ACUITY)
    if (colorBlindness != null) completed.add(TestType.COLOR_BLINDNESS)
    if (macula != null) completed.add(TestType.MACULA)
    return completed
}