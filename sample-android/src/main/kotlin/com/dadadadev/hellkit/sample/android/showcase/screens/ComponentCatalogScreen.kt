package com.dadadadev.hellkit.sample.android.showcase.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dadadadev.hellkit.sample.android.showcase.ComponentDestination
import com.dadadadev.hellkit.sample.android.showcase.ShowcaseSection
import com.dadadadev.hellkit.ui.components.AppCard
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
fun ComponentCatalogScreen(
    onOpenDestination: (ComponentDestination) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.large)) {
        Text("Component catalog", style = AppTheme.typography.title)
        Text(
            text = "This app consumes :library as a normal Android app and keeps demo logic outside the UI kit.",
            style = AppTheme.typography.body,
            color = AppTheme.colors.onSurfaceVariant,
        )

        ShowcaseSection(
            title = "Available components",
            description = "Open each component to verify API shape, states and theme behavior.",
        ) {
            ComponentDestination.entries
                .filterNot { it == ComponentDestination.Catalog }
                .forEach { destination ->
                    AppCard(
                        title = destination.title,
                        subtitle = destination.description,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { onOpenDestination(destination) },
                    )
                }
        }
    }
}
