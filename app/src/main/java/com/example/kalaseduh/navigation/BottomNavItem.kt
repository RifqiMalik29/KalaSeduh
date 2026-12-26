package com.example.kalaseduh.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventSeat
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.EventSeat
import androidx.compose.material.icons.outlined.LocalCafe
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector,
    val label: String,
) {
    object Home : BottomNavItem("home", Icons.Default.LocalCafe, Icons.Outlined.LocalCafe, "Menu")
    object Reservation :
        BottomNavItem("reservation", Icons.Default.EventSeat, Icons.Outlined.EventSeat, "Reservasi")

    object Order :
        BottomNavItem("order", Icons.Default.ReceiptLong, Icons.Outlined.ReceiptLong, "Pesanan")
}