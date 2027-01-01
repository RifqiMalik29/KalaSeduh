package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight

@Composable
fun BaseCard(
    modifier: Modifier = Modifier,
    color: Color = SurfaceContainerLowLight,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        color = color,
        border = BorderStroke(1.dp, BorderColor),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            Modifier.padding(16.dp),
            content = content
        )
    }
}