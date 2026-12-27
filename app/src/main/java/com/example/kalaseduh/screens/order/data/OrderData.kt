package com.example.kalaseduh.screens.order.data

import com.example.kalaseduh.data.OrderType

object OrderData {
    val ticket =
        listOf(
            OrderSummary(
                items =
                    listOf<OrderItem>(
                        OrderItem("Kopi Susu Kala", 1, 33000),
                        OrderItem("Kopi Susu Kala", 1, 33000),
                    ),
                totalPrice = 66000,
                code = "KS-2412-M3",
                type = OrderType.DINE,
                eta = 8,
                status = "Sedang Disiapkan Barista",
                paymentMethod = "QRIS",
                ticketStatus = OrderTicket.PROCESS,
            ),
        )
}
