package com.crombie.opthicare.presentation

import android.content.Context
import android.content.Intent
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.AppStartDestination
import com.crombie.opthicare.presentation.ui.navigation.AppNavigation
import com.crombie.opthicare.presentation.ui.navigation.MainNavigationComponents
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupDynamicShortcut(this)
        enableEdgeToEdge()
        setContent {
            OpthiCareTheme {
                val navController = rememberNavController()
                val mainViewModel: MainViewModel = hiltViewModel()
                val startDestination by mainViewModel.startDestination.collectAsState()
                if (startDestination != null) {
                    val destination = when (startDestination) {
                        AppStartDestination.LicenseExpired -> MainNavigationComponents.LicenseExpired
                        AppStartDestination.VRSetup -> MainNavigationComponents.VRConnection
                        AppStartDestination.Main -> MainNavigationComponents.Main
                        else -> MainNavigationComponents.DoctorForm
                    }
                    AppNavigation(navController = navController, startDestination = destination)
                } else {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo),
                            contentDescription = stringResource(R.string.logo),
                            modifier = Modifier
                                .height(256.dp)
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }

    private fun setupDynamicShortcut(context: Context) {
        val shortcutManager = context.getSystemService(ShortcutManager::class.java)
        val adminShortcut = createAdminShortcut(context)
        val brokerShortcut = createBrokerShortcut(context)

        shortcutManager.dynamicShortcuts = listOf(adminShortcut, brokerShortcut)
    }

    private fun createAdminShortcut(context: Context): ShortcutInfo {
        val intent = Intent(context, AdminActivity::class.java).apply {
            action = Intent.ACTION_VIEW
        }

        return ShortcutInfo.Builder(context, "admin_dynamic_shortcut")
            .setShortLabel(getString(R.string.admin_access))
            .setLongLabel(getString(R.string.open_admin_menu))
            .setIcon(Icon.createWithResource(context, R.mipmap.ic_launcher))
            .setIntent(intent)
            .build()
    }

    private fun createBrokerShortcut(context: Context): ShortcutInfo {
        val intent = Intent(context, BrokerActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
            action = Intent.ACTION_VIEW
        }
        return ShortcutInfo.Builder(context, "broker_dynamic_shortcut")
            .setShortLabel("Broker access")
            .setLongLabel("Open broker menu")
            .setIcon(Icon.createWithResource(context, R.mipmap.ic_launcher))
            .setIntent(intent)
            .build()
    }
}