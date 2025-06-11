package com.crombie.opthicare.presentation.ui.testselection.vrcalibration

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun VrCalibrationTestView(
    currentStep: InstructionStep,
    modifier: Modifier = Modifier,
    onClick: (InstructionStep) -> Unit,
) {
    InstructionStepsUI(
        currentStep = currentStep,
        onPrevious = {
            when (it) {
                InstructionStep.Step3 -> onClick(InstructionStep.Step2)
                InstructionStep.Step2 -> onClick(InstructionStep.Step1)
                else -> onClick(it)
            }
        },
        onNext = {
            when (it) {
                InstructionStep.Step2 -> onClick(InstructionStep.Step3)
                InstructionStep.Step3 -> onClick(InstructionStep.FinalStep)
                else -> onClick(it)
            }
        },
        modifier = modifier
    )
}
