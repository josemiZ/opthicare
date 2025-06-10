package com.crombie.opthicare.presentation.ui.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.configuration.ConfigurationMenuView
import com.crombie.opthicare.presentation.ui.navigation.MainNavigationComponents
import com.crombie.opthicare.presentation.ui.navigation.MenuNavigationComponents
import com.crombie.opthicare.presentation.ui.patientdata.PatientFormView
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuView(modifier: Modifier = Modifier, onNavigationClicked: (MainNavigationComponents) -> Unit = {}) {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val innerNavController = rememberNavController()
    val navBackStackEntry by innerNavController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route.orEmpty()

    val patientFormTitle = stringResource(id = R.string.patient_form)
    val configurationTitle = stringResource(id = R.string.configuration)

    val title = if (currentDestination == MenuNavigationComponents.PATIENT_FORM.name) {
        patientFormTitle
    } else {
        configurationTitle
    }

    ModalNavigationDrawer(drawerContent = {
        ModalDrawerSheet {
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(Modifier.height(12.dp))
                Text(stringResource(R.string.menu), modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text(patientFormTitle) },
                    selected = currentDestination == MenuNavigationComponents.PATIENT_FORM.name,
                    onClick = {
                        innerNavController.navigate(MenuNavigationComponents.PATIENT_FORM.name)
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    label = { Text(configurationTitle) },
                    selected = currentDestination == MenuNavigationComponents.CONFIGURATION_MENU.name,
                    onClick = {
                        innerNavController.navigate(MenuNavigationComponents.CONFIGURATION_MENU.name)
                        scope.launch { drawerState.close() }
                    }
                )

            }
        }
    }, drawerState = drawerState) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                if (drawerState.isClosed) {
                                    drawerState.open()
                                } else {
                                    drawerState.close()
                                }
                            }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            },
            modifier = modifier
        ) {
            NavHost(
                navController = innerNavController,
                startDestination = MenuNavigationComponents.PATIENT_FORM.name,
                modifier = Modifier.fillMaxSize().padding(it)
            ) {
                composable(MenuNavigationComponents.PATIENT_FORM.name) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        PatientFormView {
                            onNavigationClicked.invoke(MainNavigationComponents.PatientData)
                        }
                    }
                }
                composable(MenuNavigationComponents.CONFIGURATION_MENU.name) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        ConfigurationMenuView(onNavigationClicked = onNavigationClicked)
                    }
                }
            }
        }
    }
}