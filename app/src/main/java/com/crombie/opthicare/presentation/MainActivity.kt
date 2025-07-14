package com.crombie.opthicare.presentation

import android.content.Context
import android.content.Intent
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.drawable.Icon
import android.os.Build
import android.os.Bundle
import android.util.Log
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
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.AppStartDestination
import com.crombie.opthicare.presentation.ui.navigation.AppNavigation
import com.crombie.opthicare.presentation.ui.navigation.MainNavigationComponents
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupDynamicShortcut(this)
        CoroutineScope(Dispatchers.IO).launch {
            val shortcutManager = getSystemService(ShortcutManager::class.java)
            val shortcuts = shortcutManager.manifestShortcuts
            Log.d("ShortcutCheck", "Shortcuts activos: ${shortcuts.map { it.id }}")
            val isSupported = ShortcutManagerCompat.isRequestPinShortcutSupported(baseContext)
            Log.d("Shortcuts", "Pinned shortcuts soportados: $isSupported")
            Log.d("ShortcutTarget", AdminActivity::class.java.name)
        }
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

        val intent = Intent(context, AdminActivity::class.java).apply {
            action = Intent.ACTION_VIEW
        }

        val shortcut = ShortcutInfo.Builder(context, "admin_dynamic_shortcut")
            .setShortLabel(getString(R.string.admin_access))
            .setLongLabel(getString(R.string.open_admin_menu))
            .setIcon(Icon.createWithResource(context, R.mipmap.ic_launcher))
            .setIntent(intent)
            .build()

        shortcutManager.dynamicShortcuts = listOf(shortcut)
    }
}