package com.example.kalaseduh.screens.orderdetail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.components.OutlinedButtonIcon
import com.example.kalaseduh.ui.theme.OnBackgroundLight

@Composable
fun OrderDetailHeader(
    modifier: Modifier = Modifier,
    onClickLeft: () -> Unit = {},
    onClickRight: () -> Unit = {},
    label: String,
    leftIcon: ImageVector = Icons.Outlined.ArrowBack,
    rightIcon: ImageVector = Icons.Outlined.FavoriteBorder
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButtonIcon(
            onClick = {
                onClickLeft()
            },
            icon = leftIcon,
        )
        Text(
            label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = OnBackgroundLight
        )
        OutlinedButtonIcon(
            onClick = {
                onClickRight()
            },
            icon = rightIcon,
        )
    }
}

@Preview
@Composable
private fun OrderDetailHeaderPreview() {
    OrderDetailHeader(
        label = "Detail Minuman"
    )
}