package com.example.kalaseduh.screens.reservation.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ElectricalServices
import androidx.compose.ui.graphics.vector.ImageVector

data class AreaModel(
    val label: String,
    val icon: ImageVector? = null,
)

data class TableModel(
    val name: String,
    val icon: ImageVector? = null,
    val spec: String,
    val enabled: Boolean = true
)

val dates =
    listOf(
        "2026-12-24T10:00:00+07:00",
        "2026-12-25T10:00:00+07:00",
        "2026-12-26T10:00:00+07:00",
    )

val guestOptions = listOf("1", "2", "3-4", "5+")

val areaData =
    listOf(
        AreaModel("Semua Area"),
        AreaModel("Detak Stopkontak", Icons.Outlined.ElectricalServices),
        AreaModel("Indoor Tenang")
    )

val tableType = listOf(
    "Tersedia",
    "Dipilih",
    "Terisi"
)

val tableList = listOf(
    TableModel("M1", Icons.Outlined.ElectricalServices, "Jendela - 2 org"),
    TableModel("M2", Icons.Outlined.ElectricalServices, "Jendela - 2 org", false),
    TableModel("M3", Icons.Outlined.ElectricalServices, "Jendela - 2 org"),
    TableModel("M4", Icons.Outlined.ElectricalServices, "Jendela - 2 org"),
)
