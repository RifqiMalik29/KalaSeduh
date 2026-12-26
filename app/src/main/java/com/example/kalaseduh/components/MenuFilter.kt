package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.data.MenuFilterType
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight

@Composable
fun MenuFilter(
    selectedFilter: MenuFilterType,
    onPressFilter: (MenuFilterType) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        items(MenuFilterType.entries) { filter ->
            val isSelected = filter == selectedFilter

            Button(
                onClick = {
                    onPressFilter(filter)
                },
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) PrimaryLight else Color.White,
                    contentColor = if (isSelected) Color.White else OnSurfaceVariantLight
                ),
                border = if (isSelected) BorderStroke(1.dp, PrimaryLight) else BorderStroke(1.dp, BorderColor),
            ) {
                Text(
                    filter.label,
                    fontSize = 14.sp,
                )
            }
        }
    }
}

@Preview
@Composable
fun MenuFilterPreview() {
    MenuFilter(
        selectedFilter = MenuFilterType.ALL,
        onPressFilter = {}
    )
}