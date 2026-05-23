package com.dadadadev.hellkit.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
fun AppCard(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    selected: Boolean = false,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit = {},
) {
    val clickableModifier = if (enabled && onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }

    Card(
        modifier = modifier.then(clickableModifier),
        shape = AppTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = if (selected) AppTheme.colors.surfaceVariant else AppTheme.colors.surface,
            contentColor = AppTheme.colors.onSurface,
            disabledContainerColor = AppTheme.colors.surfaceVariant,
            disabledContentColor = AppTheme.colors.onSurfaceVariant,
        ),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) AppTheme.colors.primary else AppTheme.colors.outline,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppTheme.spacing.large),
        ) {
            Text(text = title, style = AppTheme.typography.title)
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(AppTheme.spacing.extraSmall))
                Text(text = subtitle, style = AppTheme.typography.body, color = AppTheme.colors.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.height(AppTheme.spacing.medium))
            content()
        }
    }
}

@Preview
@Composable
private fun AppCardPreview() {
    AppTheme {
        AppCard(
            title = "Design system card",
            subtitle = "Composable content from the library",
            selected = true,
        ) {
            Text("Preview content", style = AppTheme.typography.body)
        }
    }
}
