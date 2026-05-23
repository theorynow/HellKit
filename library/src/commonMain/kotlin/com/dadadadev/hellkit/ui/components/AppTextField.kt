package com.dadadadev.hellkit.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isError: Boolean = false,
    placeholder: String? = null,
    supportingText: String? = null,
    singleLine: Boolean = true,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        isError = isError,
        singleLine = singleLine,
        shape = AppTheme.shapes.small,
        label = { Text(label) },
        placeholder = placeholder?.let { { Text(it) } },
        supportingText = supportingText?.let { { Text(it) } },
        textStyle = AppTheme.typography.body,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = AppTheme.colors.primary,
            unfocusedIndicatorColor = AppTheme.colors.outline,
            errorIndicatorColor = AppTheme.colors.error,
            focusedContainerColor = AppTheme.colors.surface,
            unfocusedContainerColor = AppTheme.colors.surface,
            disabledContainerColor = AppTheme.colors.surfaceVariant,
            errorContainerColor = AppTheme.colors.surface,
        ),
    )
}

@Preview
@Composable
private fun AppTextFieldPreview() {
    AppTheme {
        val value = remember { mutableStateOf("Hello library") }
        Column {
            AppTextField(
                value = value.value,
                onValueChange = { value.value = it },
                label = "Name",
                modifier = Modifier.fillMaxWidth(),
                supportingText = "Reusable commonMain component",
            )
        }
    }
}
