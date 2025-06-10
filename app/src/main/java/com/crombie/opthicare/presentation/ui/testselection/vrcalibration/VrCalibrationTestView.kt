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
            onClick(it)
        },
        onNext = {
            onClick(it)
        },
        modifier = modifier
    )
}
