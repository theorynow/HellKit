package com.dadadadev.hellkit.sample.android.showcase.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dadadadev.hellkit.sample.android.showcase.DarkThemeSample
import com.dadadadev.hellkit.sample.android.showcase.ShowcaseSection
import com.dadadadev.hellkit.sample.android.showcase.StateRow
import com.dadadadev.hellkit.ui.components.AppButton
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
fun ButtonsShowcaseScreen() {
    Text("Buttons", style = AppTheme.typography.title)

    ShowcaseSection(
        title = "States",
        description = "Default, disabled, loading and long-label button states from :library.",
    ) {
        StateRow {
            AppButton(text = "Default", onClick = {})
            AppButton(text = "Disabled", enabled = false, onClick = {})
            AppButton(text = "Loading", loading = true, onClick = {})
            AppButton(
                text = "Very long content that should still behave as a normal button",
                modifier = Modifier.fillMaxWidth(),
                onClick = {},
            )
        }
    }

    ShowcaseSection(title = "Theme") {
        DarkThemeSample {
            StateRow {
                AppButton(text = "Default", onClick = {})
                AppButton(text = "Disabled", enabled = false, onClick = {})
            }
        }
    }
}
