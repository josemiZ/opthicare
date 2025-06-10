package com.crombie.opthicare.presentation.ui.testselection.vrcalibration

sealed class InstructionStep(val number: Int) {
    data object Step1 : InstructionStep(1)
    data object Step2 : InstructionStep(2)
    data object Step3 : InstructionStep(3)
    data object FinalStep : InstructionStep(4)
}