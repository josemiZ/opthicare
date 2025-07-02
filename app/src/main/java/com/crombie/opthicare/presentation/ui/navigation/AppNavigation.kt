package com.crombie.opthicare.presentation.ui.navigation

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.common.TopBarView
import com.crombie.opthicare.presentation.ui.configuration.AdminConfigurationView
import com.crombie.opthicare.presentation.ui.configuration.DoctorConfigurationView
import com.crombie.opthicare.presentation.ui.configuration.VRConfigurationView
import com.crombie.opthicare.presentation.ui.configuration.createlicense.LicenseCreationView
import com.crombie.opthicare.presentation.ui.configuration.createlicense.LicenseCreationViewModel
import com.crombie.opthicare.presentation.ui.configuration.licensevalidation.LicenseValidationView
import com.crombie.opthicare.presentation.ui.configuration.licensevalidation.LicenseValidationViewModel
import com.crombie.opthicare.presentation.ui.doctordata.DoctorDataView
import com.crombie.opthicare.presentation.ui.doctordata.DoctorDataViewModel
import com.crombie.opthicare.presentation.ui.main.MainMenuView
import com.crombie.opthicare.presentation.ui.patientdata.PatientDataView
import com.crombie.opthicare.presentation.ui.patientdata.PatientDataViewModel
import com.crombie.opthicare.presentation.ui.report.ReportScreen
import com.crombie.opthicare.presentation.ui.testselection.TestIntroView
import com.crombie.opthicare.presentation.ui.testselection.TestResult
import com.crombie.opthicare.presentation.ui.vrsetup.VRSetupView
import com.crombie.opthicare.presentation.ui.vrsetup.VRSetupViewModel
import com.crombie.opthicare.presentation.utils.CustomNavType
import com.crombie.opthicare.presentation.utils.UiState
import com.crombie.opthicare.presentation.utils.navigateUpTo
import kotlin.reflect.typeOf

@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: Any,
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        composable<MainNavigationComponents.DoctorForm> {
            val viewModel = hiltViewModel<DoctorDataViewModel>()

            val lifecycleOwner = LocalLifecycleOwner.current

            LaunchedEffect(Unit) {
                viewModel.navigationEvent
                    .flowWithLifecycle(lifecycleOwner.lifecycle)
                    .collect {
                        when (it) {
                            is DoctorDataViewModel.NavigationEvent.GoToVrConnection -> {
                                navController.navigateUpTo(MainNavigationComponents.VRConnection)
                            }
                        }
                    }
            }

            TopBarView(
                title = stringResource(id = R.string.doctor_form),
                modifier = Modifier.fillMaxSize()
            ) {
                DoctorDataView { name, clinic ->
                    viewModel.saveDoctorData(name, clinic)
                }
            }
        }

        composable<MainNavigationComponents.VRConnection> {
            val viewModel = hiltViewModel<VRSetupViewModel>()
            val uiState by viewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                viewModel.connect()
            }

            TopBarView(
                title = stringResource(id = R.string.vr_setup),
                modifier = Modifier.fillMaxSize()
            ) {
                VRSetupView(
                    uiState = uiState,
                    onRetry = { viewModel.connect() },
                    onContinue = { navController.navigateUpTo(MainNavigationComponents.Main) }
                )
            }
        }

        composable<MainNavigationComponents.Main> {
            MainMenuView(modifier = Modifier.fillMaxSize()) {
                navController.navigate(it)
            }
        }

        composable<MainNavigationComponents.PatientData> {
            val viewModel = hiltViewModel<PatientDataViewModel>()
            val uiSate = viewModel.saveState.collectAsState()
            val searchResults = viewModel.searchResults

            LaunchedEffect(uiSate.value) {
                if (uiSate.value is UiState.Success) {
                    val patient = (uiSate.value as UiState.Success).data
                    navController.navigate(
                        MainNavigationComponents.TestSelection(
                            PatientUI(
                                patient.name,
                                patient.lastName,
                                patient.gender,
                                patient.age,
                                patient.documentNumber
                            )
                        )
                    )
                    viewModel.resetState()
                }
            }

            TopBarView(
                title = stringResource(id = R.string.patient_form),
                modifier = Modifier.fillMaxSize()
            ) {
                PatientDataView(
                    searchResults = searchResults.value,
                    searchPatient = viewModel::searchPatient,
                    onClick = { patient, rememberPatient ->
                        viewModel.savePatientIfNeeded(
                            patient.id,
                            patient.name,
                            patient.lastName,
                            patient.gender,
                            patient.age,
                            patient.documentNumber,
                            patient.language,
                            rememberPatient
                        )
                    },
                    modifier = Modifier.width(IntrinsicSize.Min)
                )
            }
        }

        composable<MainNavigationComponents.TestSelection>(
            typeMap = mapOf(
                typeOf<PatientUI>() to CustomNavType(PatientUI::class.java, PatientUI.serializer())
            )
        ) {
            val patient = it.toRoute<MainNavigationComponents.TestSelection>().patientData
            TopBarView(
                title = stringResource(id = R.string.test_selection),
                modifier = Modifier.fillMaxSize()
            ) {
                TestIntroView(
                    goToHome = { navController.navigateUpTo(MainNavigationComponents.Main) },
                    goToReport = { result ->
                        navController.navigate(
                            MainNavigationComponents.Report(
                                PatientUI(
                                    patient.name,
                                    patient.lastName,
                                    patient.gender,
                                    patient.age,
                                    patient.documentNumber
                                ),
                                result
                            )
                        )
                    }
                )
            }
        }

        composable<MainNavigationComponents.Report>(
            typeMap = mapOf(
                typeOf<PatientUI>() to CustomNavType(PatientUI::class.java, PatientUI.serializer()),
                typeOf<TestResult>() to CustomNavType(TestResult::class.java, TestResult.serializer())
            )
        ) {
            val patient = it.toRoute<MainNavigationComponents.Report>().patientData
            val result = it.toRoute<MainNavigationComponents.Report>().testResult
            TopBarView(
                title = stringResource(R.string.ophthalmology_report),
                modifier = Modifier.fillMaxSize()
            ) {
                ReportScreen(patient, result)
            }
        }

        composable<MainNavigationComponents.DoctorConfiguration> {
            TopBarView(
                title = stringResource(id = R.string.doctor_form),
                modifier = Modifier.fillMaxSize()
            ) {
                DoctorConfigurationView(doctorName = "Miguel Zea", clinicName = "St. Louis")
            }
        }

        composable<MainNavigationComponents.VRConfiguration> {
            TopBarView(
                title = stringResource(id = R.string.vr_setup),
                modifier = Modifier.fillMaxSize()
            ) {
                VRConfigurationView()
            }
        }

        composable<MainNavigationComponents.AdminConfiguration> {
            TopBarView(
                title = stringResource(id = R.string.configuration),
                modifier = Modifier.fillMaxSize()
            ) {
                AdminConfigurationView()
            }
        }

        composable<MainNavigationComponents.LicenseValidation> {
            val viewModel = hiltViewModel<LicenseValidationViewModel>()
            val state by viewModel.state

            TopBarView(
                title = stringResource(id = R.string.validate_license),
                modifier = Modifier.fillMaxSize()
            ) {
                LicenseValidationView(
                    state = state,
                    checkLicense = viewModel::checkLicense,
                    onNavigateToCreate = {
                        navController.navigate(MainNavigationComponents.LicenseCreation)
                    }
                )
            }
        }

        composable<MainNavigationComponents.LicenseCreation> {
            val viewModel = hiltViewModel<LicenseCreationViewModel>()

            TopBarView(title = stringResource(id = R.string.create_license)) {
                LicenseCreationView(createLicense = { day, month, year ->
                    viewModel.createLicense(day, month, year)
                })
            }
        }
    }
}