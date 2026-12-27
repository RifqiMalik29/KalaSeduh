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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.data.OrderType
import com.example.kalaseduh.screens.order.data.OrderData
import com.example.kalaseduh.screens.order.data.OrderItem
import com.example.kalaseduh.screens.order.data.OrderSummary
import com.example.kalaseduh.screens.order.data.OrderTicket
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerHighLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight
import com.example.kalaseduh.utils.toRupiah

@Composable
fun OrderActiveCard(
    order: OrderSummary,
    modifier: Modifier = Modifier,
) {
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
        OrderInformation(
            order.code,
            order.type,
            order.status,
            order.eta,
        )
        Spacer(Modifier.height(16.dp))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OrderTicket.entries.forEach { step ->
                val isActive = step.ordinal <= order.ticketStatus.ordinal
                TicketStatus(
                    Modifier.weight(1f),
                    step.label,
                    isActive,
                )
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(bottom = 12.dp, top = 16.dp),
            thickness = 1.dp,
            color = BorderColor,
        )
        TicketItem(
            items = order.items,
            totalPrice = order.totalPrice,
            paymentMethod = order.paymentMethod,
        )
    }
}

@Composable
private fun OrderInformation(
    orderCode: String,
    orderType: OrderType,
    orderStatus: String,
    orderEta: Int,
) {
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
                "$orderCode · ${orderType.label}",
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                orderStatus,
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
                "~$orderEta mnt",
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
    isActive: Boolean,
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

@Composable
private fun TicketItem(
    modifier: Modifier = Modifier,
    items: List<OrderItem>,
    totalPrice: Int,
    paymentMethod: String,
) {
    val itemText = items.joinToString(", ") { "${it.amount}x ${it.item}" }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                itemText,
                fontSize = 14.sp,
                color = OnSurfaceLight,
                lineHeight = 20.sp,
            )
            Text(
                "${totalPrice.toRupiah()} · $paymentMethod",
                fontSize = 12.sp,
                color = OnSurfaceVariantLight,
            )
        }
        Spacer(Modifier.width(8.dp))
        Button(
            onClick = {},
            shape = RoundedCornerShape(50.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor = PrimaryLight,
                    contentColor = Color.White,
                ),
        ) {
            Text(
                "Lihat Tiket",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
            )
        }
    }
}

@Preview
@Composable
private fun OrderActiveCardPreview() {
    OrderActiveCard(
        order = OrderData.ticket.first(),
    )
}
