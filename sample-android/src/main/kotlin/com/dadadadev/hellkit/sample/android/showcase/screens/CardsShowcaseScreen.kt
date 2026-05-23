package com.dadadadev.hellkit.sample.android.showcase.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dadadadev.hellkit.sample.android.showcase.DarkThemeSample
import com.dadadadev.hellkit.sample.android.showcase.ShowcaseSection
import com.dadadadev.hellkit.ui.components.AppCard
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
fun CardsShowcaseScreen() {
    Text("Cards", style = AppTheme.typography.title)

    ShowcaseSection(
        title = "States",
        description = "Default, selected, disabled-like and long-content examples.",
    ) {
        AppCard(
            title = "Default card",
            subtitle = "Reusable container with a title, subtitle and slot content.",
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Use the content slot for actions, metrics or short supporting copy.", style = AppTheme.typography.body)
        }

        AppCard(
            title = "Selected card",
            subtitle = "Selected state changes the outline and surface.",
            selected = true,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Selected state is a library API, not sample-only styling.", style = AppTheme.typography.body)
        }

        AppCard(
            title = "Disabled card",
            subtitle = "Click handling is omitted when disabled.",
            enabled = false,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("The component still renders stable content for read-only states.", style = AppTheme.typography.body)
        }

        AppCard(
            title = "A card with a deliberately long title that exercises wrapping and content density",
            subtitle = "Long content should remain readable without layout overlap.",
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = "This is enough copy to make the card breathe a little and prove the component can carry real-world catalog content.",
                style = AppTheme.typography.body,
            )
        }
    }

    ShowcaseSection(title = "Theme") {
        DarkThemeSample {
            AppCard(
                title = "Dark theme card",
                subtitle = "Rendered under AppTheme(darkTheme = true).",
                selected = true,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
