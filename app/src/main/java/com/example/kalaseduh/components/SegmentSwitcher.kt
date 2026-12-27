package com.example.kalaseduh.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.data.OrderType
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLight

@Composable
fun <T> SegmentSwitcher(
    items: List<T>,
    selectedItem: T,
    label: (T) -> String,
    onItemSelected: (T) -> Unit,
    deleteBottomText: Boolean = false,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(
                    color = SurfaceContainerLight,
                    shape = RoundedCornerShape(50.dp),
                ).border(
                    width = 1.dp,
                    color = OutlineVariantLight,
                    shape = RoundedCornerShape(50.dp),
                ).padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items.forEach { item ->
            val isActive: Boolean = selectedItem == item
            Button(
                onClick = {
                    onItemSelected(item)
                },
                shape = RoundedCornerShape(50.dp),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = if (isActive) PrimaryLight else Color.Transparent,
                        contentColor = if (isActive) Color.White else OnSurfaceLight,
                    ),
                contentPadding = PaddingValues(vertical = 13.dp),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = label(item),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                )
            }
        }
    }
    Spacer(Modifier.height(8.dp))
    if (!deleteBottomText) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "Pesan dari meja * Siap dalam 10 menit",
                fontSize = 12.sp,
                color = OnSurfaceVariantLight,
            )
            Text(
                "Buka 08:00 - 22:00",
                fontSize = 12.sp,
                color = PrimaryLight,
            )
        }
    }
}
