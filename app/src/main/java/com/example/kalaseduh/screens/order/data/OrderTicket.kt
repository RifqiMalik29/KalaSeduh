package com.example.kalaseduh.screens.order.data

import com.example.kalaseduh.data.OrderType

enum class OrderTicket(
    val label: String,
) {
    ACCEPTED("Diterima"),
    PROCESS("Diseduh"),
    READY("Siap di meja"),
}

data class OrderItem(
    val item: String,
    val amount: Int,
    val price: Int,
)

data class OrderSummary(
    val items: List<OrderItem>,
    val totalPrice: Int,
    val code: String,
    val status: String,
    val eta: Int,
    val type: OrderType,
    val paymentMethod: String,
    val ticketStatus: OrderTicket,
)

data class ReservationDetail(
    val guest: Int,
    val table: String,
    val area: String,
    val date: String
)

data class ReservationSummary(
    val reservationDetail: ReservationDetail,
    val reservationID: Int
)
