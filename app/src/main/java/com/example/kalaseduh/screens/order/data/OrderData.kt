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

object ReservationData {
    val ticket = listOf(
        ReservationSummary(
            reservationID = 1,
            reservationDetail = ReservationDetail(
                guest = 2,
                table = "M3",
                area = "Dekat Stopkontak",
                date = "2026-12-27T10:54:00Z"
            )
        )
    )
}
