package com.dadadadev.hellkit.sample.android.showcase.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dadadadev.hellkit.sample.android.showcase.DarkThemeSample
import com.dadadadev.hellkit.sample.android.showcase.ShowcaseSection
import com.dadadadev.hellkit.ui.components.AppTextField
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
fun TextFieldsShowcaseScreen() {
    var defaultValue by remember { mutableStateOf("Compose Multiplatform") }
    var longValue by remember {
        mutableStateOf("A longer editable value that checks how the component behaves near common edge cases")
    }
    var darkValue by remember { mutableStateOf("Dark input") }

    Text("Text fields", style = AppTheme.typography.title)

    ShowcaseSection(
        title = "States",
        description = "Default, disabled, error and long-content input states.",
    ) {
        AppTextField(
            value = defaultValue,
            onValueChange = { defaultValue = it },
            label = "Default",
            modifier = Modifier.fillMaxWidth(),
            supportingText = "Editable sample state lives in sample-android.",
        )
        AppTextField(
            value = "Disabled value",
            onValueChange = {},
            label = "Disabled",
            modifier = Modifier.fillMaxWidth(),
            enabled = false,
        )
        AppTextField(
            value = "",
            onValueChange = {},
            label = "Error",
            modifier = Modifier.fillMaxWidth(),
            isError = true,
            placeholder = "Required value",
            supportingText = "This field is required.",
        )
        AppTextField(
            value = longValue,
            onValueChange = { longValue = it },
            label = "Long content",
            modifier = Modifier.fillMaxWidth(),
            singleLine = false,
        )
    }

    ShowcaseSection(title = "Theme") {
        DarkThemeSample {
            AppTextField(
                value = darkValue,
                onValueChange = { darkValue = it },
                label = "Dark theme",
                modifier = Modifier.fillMaxWidth(),
                supportingText = "Rendered under AppTheme(darkTheme = true).",
            )
        }
    }
}
