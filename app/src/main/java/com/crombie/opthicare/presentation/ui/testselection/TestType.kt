package com.crombie.opthicare.presentation.ui.testselection

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.crombie.opthicare.R

enum class TestType(@StringRes val labelRes: Int, @DrawableRes val iconRes: Int) {
    VISUAL_ACUITY(R.string.visual_acuity, R.drawable.ic_eye),
    MACULA(R.string.macula, R.drawable.ic_sight),
    COLOR_BLINDNESS(R.string.color_blindness, R.drawable.ic_palette),
    VISUAL_FIELD_TEST(R.string.visual_field_test, R.drawable.ic_grid);

    companion object {
        fun fromLabel(label: String, context: Context): TestType? {
            return entries.firstOrNull {
                context.getString(it.labelRes).equals(label, ignoreCase = true)
            }
        }
    }
}