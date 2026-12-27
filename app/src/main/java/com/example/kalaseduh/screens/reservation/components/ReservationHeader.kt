package com.example.kalaseduh.screens.reservation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight

@Composable
fun ReservationHeader(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                "Kala Seduh · Kemang",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = OnSurfaceVariantLight
            )
            Text(
                "Reservasi Meja",
                fontSize = 28.sp,
                color = OnSurfaceLight
            )
        }
        Spacer(Modifier.width(12.dp))
        Row(
            modifier = Modifier
                .background(
                    color = SurfaceContainerLowLight,
                    shape = RoundedCornerShape(50.dp)
                )
                .border(
                    width = 1.dp,
                    color = OutlineVariantLight,
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.CheckCircle,
                contentDescription = "check circle",
                tint = PrimaryLight,
                modifier = Modifier.size(18.dp).padding(end = 4.dp)
            )
            Text(
                "Tanpa DP",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryLight
            )
        }
    }
}

@Preview
@Composable
private fun ReservationHeaderPreview() {
    ReservationHeader()
}