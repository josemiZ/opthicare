package com.crombie.opthicare.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.crombie.opthicare.presentation.ui.admin.AdminScreen
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OpthiCareTheme {
                AdminScreen()
            }
        }
    }
}