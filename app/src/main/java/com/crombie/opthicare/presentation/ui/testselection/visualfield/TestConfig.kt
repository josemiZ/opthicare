package com.crombie.opthicare.presentation.ui.testselection.visualfield

data class TestConfig(
    val examType: ExamType = ExamType.VISUAL_FIELD_THRESHOLD,
    val pattern: PatternType = PatternType.P_24_2,
    val strategy: Strategy = Strategy.STANDARD,
    val stimulusSize: StimulusSize = StimulusSize.I,
    val speed: Speed = Speed.NORMAL,
    val fovealThreshold: Boolean = true,
    val fixationPoint: FixationPoint = FixationPoint.CROSS
)

enum class ExamType(val label: String) {
    VISUAL_FIELD_THRESHOLD("Visual Field Threshold"),
    VISUAL_FIELD_SCREENING("Visual Field Screening")
}

enum class PatternType(val label: String) {
    P_24_2("24-2"),
    P_30_2("30-2"),
    P_10_2("10-2");
    companion object {
        fun fromLabel(label: String): PatternType {
            return entries.find { it.label == label }?: P_24_2
        }
    }
}

enum class Strategy(val label: String) {
    STANDARD("Standard"),
    FAST("Fast")
}

enum class StimulusSize(val label: String) {
    I("I"),
    II("II"),
    III("III"),
    IV("IV"),
    V("V")
}

enum class Speed(val label: String) {
    NORMAL("Normal"),
    FAST("Fast")
}

enum class FixationPoint(val label: String) {
    CROSS("Cross"),
    DOT("Dot"),
    RING("Ring")
}