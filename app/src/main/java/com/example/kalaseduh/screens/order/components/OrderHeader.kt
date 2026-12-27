package com.example.kalaseduh.screens.order.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight

@Composable
fun OrderHeader(modifier: Modifier = Modifier) {
    Column(
        modifier,
    ) {
        Text(
            "Kala Seduh - Kemang",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = OnSurfaceVariantLight,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            "Pesanan Saya",
            fontSize = 28.sp,
            color = OnSurfaceLight,
        )
    }
}
