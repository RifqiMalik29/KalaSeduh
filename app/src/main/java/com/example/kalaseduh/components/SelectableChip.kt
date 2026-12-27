package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight

@Composable
fun SelectableChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(
        vertical = 10.dp,
        horizontal = 16.dp
    ),
    enabled: Boolean = true,
    active: Boolean,
    icon: ImageVector? = null,
    textStyle: TextStyle = LocalTextStyle.current
) {
    OutlinedButton(
        onClick = {
            onClick()
        },
        contentPadding = contentPadding,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (active) PrimaryLight else Color.White,
            contentColor = if (active) Color.White else OutlineVariantLight,
        ),
        enabled = enabled,
        border = BorderStroke(1.dp, if (active) PrimaryLight else BorderColor)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = "icon"
            )
        }
        Text(
            text = label,
            style = textStyle
        )
    }
}

@Preview
@Composable
private fun SelectableChipPreview() {
    SelectableChip(
        label = "Hari ini, 24 Des",
        isSelected = true,
        onClick = {},
        active = true,
        textStyle = TextStyle(
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    )
}