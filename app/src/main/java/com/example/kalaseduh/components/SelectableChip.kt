package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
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
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight

@Composable
fun SelectableChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues =
        PaddingValues(
            vertical = 10.dp,
            horizontal = 16.dp,
        ),
    enabled: Boolean = true,
    icon: ImageVector? = null,
    textStyle: TextStyle = LocalTextStyle.current,
) {
    OutlinedButton(
        onClick = {
            onClick()
        },
        modifier = modifier,
        contentPadding = contentPadding,
        colors =
            ButtonDefaults.buttonColors(
                containerColor = if (isSelected) PrimaryLight else Color.White,
                contentColor = if (isSelected) Color.White else OnSurfaceVariantLight,
            ),
        enabled = enabled,
        border = BorderStroke(1.dp, if (isSelected) PrimaryLight else BorderColor),
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = "icon",
            )
            Spacer(Modifier.width(4.dp))
        }
        Text(
            text = label,
            style = textStyle,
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
        textStyle =
            TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
            ),
    )
}
