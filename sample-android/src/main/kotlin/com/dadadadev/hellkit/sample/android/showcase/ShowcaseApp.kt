package com.dadadadev.hellkit.sample.android.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dadadadev.hellkit.sample.android.showcase.screens.ButtonsShowcaseScreen
import com.dadadadev.hellkit.sample.android.showcase.screens.CardsShowcaseScreen
import com.dadadadev.hellkit.sample.android.showcase.screens.ComponentCatalogScreen
import com.dadadadev.hellkit.sample.android.showcase.screens.TextFieldsShowcaseScreen
import com.dadadadev.hellkit.ui.theme.AppTheme

enum class ComponentDestination(val title: String, val description: String) {
    Catalog("Catalog", "Overview of available library components"),
    Buttons("Buttons", "Actions, disabled and loading states"),
    Cards("Cards", "Containers, selectable and long-content states"),
    TextFields("Text fields", "Inputs, disabled and validation states"),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowcaseApp() {
    var darkTheme by rememberSaveable { mutableStateOf(false) }
    var destination by rememberSaveable { mutableStateOf(ComponentDestination.Catalog) }

    AppTheme(darkTheme = darkTheme) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("Hellkit UI")
                            Text("Compose Multiplatform component showcase", style = MaterialTheme.typography.bodySmall)
                        }
                    },
                    actions = {
                        Row(
                            modifier = Modifier.padding(end = AppTheme.spacing.medium),
                            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.small),
                        ) {
                            Text("Dark", style = AppTheme.typography.label)
                            Switch(checked = darkTheme, onCheckedChange = { darkTheme = it })
                        }
                    },
                )
            },
        ) { padding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppTheme.colors.background)
                    .padding(padding),
            ) {
                NavigationPane(
                    selected = destination,
                    onSelected = { destination = it },
                    modifier = Modifier.widthIn(min = 240.dp, max = 300.dp),
                )
                VerticalDivider(color = AppTheme.colors.outline)
                ShowcaseContent(
                    destination = destination,
                    onOpenDestination = { destination = it },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun NavigationPane(
    selected: ComponentDestination,
    onSelected: (ComponentDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppTheme.colors.surface)
            .padding(vertical = AppTheme.spacing.medium),
    ) {
        ComponentDestination.entries.forEach { destination ->
            ListItem(
                headlineContent = { Text(destination.title, fontWeight = FontWeight.Medium) },
                supportingContent = { Text(destination.description) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelected(destination) }
                    .background(
                        if (destination == selected) AppTheme.colors.surfaceVariant else Color.Transparent,
                    ),
            )
        }
    }
}

@Composable
private fun ShowcaseContent(
    destination: ComponentDestination,
    onOpenDestination: (ComponentDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppTheme.spacing.extraLarge),
    ) {
        when (destination) {
            ComponentDestination.Catalog -> ComponentCatalogScreen(onOpenDestination = onOpenDestination)
            ComponentDestination.Buttons -> ButtonsShowcaseScreen()
            ComponentDestination.Cards -> CardsShowcaseScreen()
            ComponentDestination.TextFields -> TextFieldsShowcaseScreen()
        }
    }
}

@Composable
fun ShowcaseSection(
    title: String,
    description: String? = null,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = AppTheme.spacing.extraLarge),
    ) {
        Text(title, style = AppTheme.typography.title)
        if (description != null) {
            Spacer(Modifier.height(AppTheme.spacing.extraSmall))
            Text(description, style = AppTheme.typography.body, color = AppTheme.colors.onSurfaceVariant)
        }
        Spacer(Modifier.height(AppTheme.spacing.medium))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = AppTheme.colors.surface,
            shape = RoundedCornerShape(8.dp),
            tonalElevation = 1.dp,
        ) {
            Column(
                modifier = Modifier.padding(AppTheme.spacing.large),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
            ) {
                content()
            }
        }
    }
}

@Composable
fun StateRow(content: @Composable () -> Unit) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
    ) {
        content()
    }
}

@Composable
fun DarkThemeSample(content: @Composable () -> Unit) {
    AppTheme(darkTheme = true) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = AppTheme.colors.background,
            shape = RoundedCornerShape(8.dp),
        ) {
            Column(
                modifier = Modifier.padding(AppTheme.spacing.large),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
            ) {
                Text("Dark theme", style = AppTheme.typography.label, color = AppTheme.colors.onBackground)
                content()
            }
        }
    }
}

@Composable
fun CatalogChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(text) },
    )
}

@Preview
@Composable
private fun ShowcaseAppPreview() {
    ShowcaseApp()
}
