package com.crombie.opthicare.presentation.utils

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Devices.TABLET
import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Dark Mode", showBackground = true, uiMode = UI_MODE_NIGHT_YES, device = TABLET)
@Preview(name = "Light Mode", showBackground = true, uiMode = UI_MODE_NIGHT_NO, device = TABLET)
annotation class ThemePreview



