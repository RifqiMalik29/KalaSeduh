package com.example.kalaseduh.screens.order

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.kalaseduh.components.SegmentSwitcher
import com.example.kalaseduh.data.OrderStatus
import com.example.kalaseduh.screens.order.components.OrderActiveCard
import com.example.kalaseduh.screens.order.components.OrderHeader
import com.example.kalaseduh.screens.order.components.ReservationActiveCard
import com.example.kalaseduh.screens.order.data.OrderData
import com.example.kalaseduh.screens.order.data.ReservationData
import com.example.kalaseduh.ui.theme.BackgroundLight

@Composable
fun OrderScreen(
    modifier: Modifier = Modifier,
    navController: NavController = rememberNavController(),
) {
    var orderStatus by remember { mutableStateOf(OrderStatus.ACTIVE) }
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(
                    color = BackgroundLight,
                ).verticalScroll(rememberScrollState())
                .padding(16.dp),
    ) {
        OrderHeader()
        Spacer(Modifier.height(12.dp))
        SegmentSwitcher(
            items = OrderStatus.entries,
            selectedItem = orderStatus,
            label = { it.label },
            onItemSelected = { orderStatus = it },
            deleteBottomText = true,
        )
        Spacer(Modifier.height(28.dp))
        OrderData.ticket.forEach { summary ->
            OrderActiveCard(summary)
            Spacer(Modifier.height(12.dp))
        }
        ReservationData.ticket.forEach { item ->
            ReservationActiveCard(reservation = item)
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Preview
@Composable
fun OrderScreenPreview() {
    OrderScreen()
}
