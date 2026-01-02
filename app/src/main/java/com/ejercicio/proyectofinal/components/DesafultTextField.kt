package com.ejercicio.proyectofinal.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun DefaultTextField(
    modifier: Modifier,
    value: String,
    onValueChange: (value: String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    hideText: Boolean = false
) {
    val textPrimary = Color(0xFFF2F2F3)
    val textSecondary = Color(0xFFB6B6C0)
    val fieldBg = Color(0xFF101015)
    val border = Color(0xFF2A2A33)
    val focusedBorder = Color(0xFF3B82F6) // azul sutil (puedes cambiarlo)

    OutlinedTextField(
        modifier = modifier,
        value = value,
        onValueChange = { onValueChange(it) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        label = { Text(text = label, color = textSecondary) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textSecondary
            )
        },
        visualTransformation = if (hideText) PasswordVisualTransformation() else VisualTransformation.None,
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            // Fondo del campo
            focusedContainerColor = fieldBg,
            unfocusedContainerColor = fieldBg,
            disabledContainerColor = fieldBg,

            // ✅ Color del texto que escribe el usuario
            focusedTextColor = textPrimary,
            unfocusedTextColor = textPrimary,
            disabledTextColor = textSecondary,

            // Cursor y selección
            cursorColor = textPrimary,
            selectionColors = androidx.compose.foundation.text.selection.TextSelectionColors(
                handleColor = textPrimary,
                backgroundColor = textPrimary.copy(alpha = 0.25f)
            ),

            // Label
            focusedLabelColor = textSecondary,
            unfocusedLabelColor = textSecondary,

            // Íconos
            focusedLeadingIconColor = textSecondary,
            unfocusedLeadingIconColor = textSecondary,

            // Bordes
            focusedBorderColor = focusedBorder,
            unfocusedBorderColor = border,
            disabledBorderColor = border
        )
    )
}
