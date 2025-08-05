package com.crombie.opthicare.presentation.ui.testselection

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.crombie.opthicare.presentation.ui.navigation.TestNavigationComponents
import com.crombie.opthicare.presentation.ui.testselection.visualfield.VisualFieldTestScreen
import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.InstructionStep
import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.VrCalibrationTestView
import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.VrCalibrationViewModel

@Composable
fun TestIntroView(
    modifier: Modifier = Modifier,
    goToHome: () -> Unit,
    goToReport: (TestResult) -> Unit
) {
    val innerNavController = rememberNavController()
    val testFlowViewModel = hiltViewModel<TestFlowViewModel>()
    NavHost(
        navController = innerNavController,
        startDestination = TestNavigationComponents.VRCalibration,
        modifier = modifier
    ) {
        composable<TestNavigationComponents.VRCalibration> {
            var currentStep by remember { mutableStateOf<InstructionStep>(InstructionStep.Step1) }
            val viewModel = hiltViewModel<VrCalibrationViewModel>()

            val result by viewModel.calibrationResult.collectAsState()
            val calibrationStatus by viewModel.calibrationStatusModel.collectAsState()

            LaunchedEffect(result) {
                if (result == true) {
                    currentStep = InstructionStep.Step2
                    viewModel.listenCalibrationStatus()
                }
            }

            LaunchedEffect(calibrationStatus) {
                if (calibrationStatus.isCalibrationFinished) {
                    currentStep = InstructionStep.Step3
                }
            }

            LaunchedEffect(Unit) {
                viewModel.connect()
            }

            VrCalibrationTestView(currentStep) {
                currentStep = it
                when (it) {
                    InstructionStep.Step1 -> viewModel.startCalibration()
                    InstructionStep.FinalStep -> {
                        innerNavController.navigate(TestNavigationComponents.TestSelection)
                    }

                    else -> {}
                }
            }
        }

        composable<TestNavigationComponents.TestSelection> {
            TestSelectionView(testFlowViewModel.completedTests.collectAsState().value) { selectedTest ->
                testFlowViewModel.selectTest(selectedTest)
                when (selectedTest) {
                    TestType.VISUAL_FIELD_TEST -> {
                        innerNavController.navigate(TestNavigationComponents.VisualFieldTest)
                    }
                    else -> {
                        testFlowViewModel.publishTest(selectedTest)
                        innerNavController.navigate(TestNavigationComponents.TestInProgress)
                    }
                }
            }
        }

        composable<TestNavigationComponents.VisualFieldTest> {
            VisualFieldTestScreen {
                innerNavController.navigate(TestNavigationComponents.TestInProgress)
            }
        }

        composable<TestNavigationComponents.TestInProgress> {
            val result by testFlowViewModel.testResult.collectAsState()
            val testType = testFlowViewModel.selectedTestType.collectAsState().value
            var showDialog by remember { mutableStateOf(false) }

            LaunchedEffect(Unit) {
                testFlowViewModel.subscribe()
            }

            if (result != null) {
                SuccessResultView(
                    testType = testType ?: TestType.VISUAL_ACUITY,
                    onPerformAnotherTest = {
                        testFlowViewModel.reset()
                        innerNavController.navigate(TestNavigationComponents.TestSelection)
                    },
                    onFinishAndGenerateReport = { result?.let(goToReport) }
                )
            } else {
                TestLoadingView(
                    onCancel = { showDialog = true }
                )
            }

            if (showDialog) {
                CancelTestDialog(
                    onDismiss = { showDialog = false },
                    onGoToHome = { goToHome() },
                    onBackToSelection = {
                        testFlowViewModel.reset()
                        innerNavController.popBackStack()
                    }
                )
            }
        }
    }
}