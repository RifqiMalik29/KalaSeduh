package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.R
import com.example.kalaseduh.ui.theme.OnBackgroundLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SecondaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLight

@Composable
fun ReservationCard(
    availableSpace: Int
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = SurfaceContainerLight,
                shape = RoundedCornerShape(16.dp),
            )
            .border(
                width = 1.dp,
                color = OutlineVariantLight,
                shape = RoundedCornerShape(16.dp)
            ),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.seat),
                        contentDescription = "seat",
                        tint = SecondaryLight,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        "Reservasi tempat",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = SecondaryLight
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    "Pesan meja untuk kerja",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnBackgroundLight
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "$availableSpace meja tersedia hari ini * Pilih denah & stopkontak",
                    fontSize = 12.sp,
                    color = OnSurfaceVariantLight
                )
            }
            Spacer(Modifier.width(24.dp))
            OutlinedIconButton(
                onClick = {},
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.White
                ),
                border = BorderStroke(1.dp, OutlineVariantLight)
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowForward,
                    contentDescription = "reservation",
                    tint = PrimaryLight,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

    }
}