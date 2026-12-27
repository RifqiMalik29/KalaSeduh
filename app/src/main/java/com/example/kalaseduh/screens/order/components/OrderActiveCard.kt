package com.example.kalaseduh.screens.order.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.screens.order.data.OrderTicket
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerHighLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight

@Composable
fun OrderActiveCard(modifier: Modifier = Modifier) {
    var currentStatus by remember { mutableStateOf(OrderTicket.ACCEPTED) }

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(16.dp),
                ).border(
                    border = BorderStroke(1.dp, OutlineVariantLight),
                    shape = RoundedCornerShape(16.dp),
                ).padding(16.dp),
    ) {
        OrderInformation()
        Spacer(Modifier.height(16.dp))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OrderTicket.entries.forEach { step ->
                val isActive = step.ordinal <= currentStatus.ordinal
                TicketStatus(
                    Modifier.weight(1f),
                    step.label,
                    isActive
                )
            }
        }
    }
}

@Composable
private fun OrderInformation() {
    Row(
        modifier =
            Modifier
                .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                "KS-2412-M3 * Dine-in",
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                "Sedang disiapkan barista",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = OnSurfaceLight,
            )
        }
        Spacer(Modifier.width(12.dp))
        Box(
            modifier =
                Modifier
                    .background(
                        color = SurfaceContainerLowLight,
                        shape = RoundedCornerShape(50.dp),
                    ).border(
                        1.dp,
                        color = BorderColor,
                        shape = RoundedCornerShape(50.dp),
                    ).padding(horizontal = 12.dp, vertical = 9.dp),
        ) {
            Text(
                "~8 mnt",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryLight,
            )
        }
    }
}

@Composable
private fun TicketStatus(
    modifier: Modifier = Modifier,
    status: String,
    isActive: Boolean
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(6.dp)
                .background(
                    color = if (isActive) PrimaryLight else SurfaceContainerHighLight,
                    shape = RoundedCornerShape(50.dp),
                ),
        )
        Text(
            status,
            fontSize = 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = PrimaryLight,
        )
    }
}

@Preview
@Composable
fun OrderActiveCardPreview() {
    OrderActiveCard()
}
