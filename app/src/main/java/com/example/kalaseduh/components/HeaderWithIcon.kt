package com.example.kalaseduh.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.OnBackgroundLight

@Composable
fun HeaderWithIcon(
    modifier: Modifier = Modifier,
    onClickLeft: () -> Unit = {},
    onClickRight: () -> Unit = {},
    label: String,
    leftIcon: ImageVector? = null,
    rightIcon: ImageVector? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leftIcon != null) {
            OutlinedButtonIcon(
                onClick = onClickLeft,
                icon = leftIcon,
            )
        } else {
            Spacer(Modifier.size(40.dp))
        }
        Text(
            label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = OnBackgroundLight,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )
        if (rightIcon != null) {
            OutlinedButtonIcon(
                onClick = onClickRight,
                icon = rightIcon,
            )
        } else {
            Spacer(Modifier.size(40.dp))
        }
    }
}

@Preview
@Composable
private fun HeaderWithIconPreview() {
    HeaderWithIcon(
        label = "Detail Minuman"
    )
}