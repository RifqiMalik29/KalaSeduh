package com.example.kalaseduh.screens.order.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EventSeat
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.screens.order.data.ReservationData
import com.example.kalaseduh.screens.order.data.ReservationSummary
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SecondaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight
import com.example.kalaseduh.utils.toFormattedDate

@Composable
fun ReservationActiveCard(
    modifier: Modifier = Modifier,
    reservation: ReservationSummary
) {
    val detail = reservation.reservationDetail

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = SurfaceContainerLowLight,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = OutlineVariantLight,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CardHeader(
            guest = detail.guest
        )
        ReservationDetail(
            detail.table,
            detail.area,
            detail.date
        )
        CardButton()
    }
}

@Composable
private fun CardHeader(
    guest: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                Icons.Outlined.EventSeat,
                contentDescription = "event seat",
                tint = SecondaryLight,
                modifier = Modifier.size(18.dp)
            )
            Text(
                "Reservasi Meja Aktif",
                fontSize = 12.sp,
                color = SecondaryLight

            )
        }
        Text(
            "$guest orang",
            fontSize = 12.sp,
            color = OnSurfaceVariantLight
        )
    }
}

@Composable
private fun ReservationDetail(
    table: String,
    area: String,
    date: String,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            "Meja $table · $area",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = OnSurfaceLight
        )
        Text(
            "${date.toFormattedDate("EEE, d MMM '·' HH:mm")} WIB",
            fontSize = 12.sp,
            color = OnSurfaceVariantLight
        )
    }
}

@Composable
private fun CardButton() {
    OutlinedButton(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonColors(
            containerColor = Color.White,
            contentColor = PrimaryLight,
            disabledContainerColor = Color.White,
            disabledContentColor = SecondaryLight
        ),
        border = BorderStroke(1.dp, BorderColor),
        contentPadding = PaddingValues(vertical = 8.dp, horizontal = 16.dp)
    ) {
        Text(
            "Ubah Jadwal",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

@Preview
@Composable
fun ReservationActiveCardPreview() {
    ReservationActiveCard(
        reservation = ReservationData.ticket.first()
    )
}