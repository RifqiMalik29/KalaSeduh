package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnSurfaceLight

@Composable
fun OutlinedButtonIcon(
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    onClick: () -> Unit,
    tint: Color = OnSurfaceLight
) {
    if (icon != null) {
        OutlinedIconButton(
            onClick = onClick,
            modifier = modifier
                .width(40.dp)
                .height(40.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.White
            ),
            border = BorderStroke(1.dp, BorderColor)
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = tint
            )
        }
    } else {
        OutlinedIconButton(
            onClick = onClick,
            modifier = modifier
                .width(40.dp)
                .height(40.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent
            ),
            border = BorderStroke(1.dp, Color.Transparent)
        ) {}
    }
}

@Preview
@Composable
private fun OutlinedButtonIconPreview() {
    OutlinedButtonIcon(
        onClick = {},
        icon = Icons.Outlined.ChevronRight
    )
}