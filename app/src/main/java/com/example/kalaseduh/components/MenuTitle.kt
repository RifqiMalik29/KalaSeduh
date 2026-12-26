package com.example.kalaseduh.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.OnSurfaceLight

@Composable
fun MenuTitle(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        title,
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp,
        color = OnSurfaceLight,
        modifier = modifier
    )
}