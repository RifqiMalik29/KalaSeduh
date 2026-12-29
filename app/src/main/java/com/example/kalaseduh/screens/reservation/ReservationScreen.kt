package com.example.kalaseduh.screens.reservation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiFoodBeverage
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.components.SelectableChip
import com.example.kalaseduh.screens.reservation.components.ReservationHeader
import com.example.kalaseduh.screens.reservation.data.areaData
import com.example.kalaseduh.screens.reservation.data.dates
import com.example.kalaseduh.screens.reservation.data.guestOptions
import com.example.kalaseduh.screens.reservation.data.tableList
import com.example.kalaseduh.screens.reservation.data.tableType
import com.example.kalaseduh.ui.theme.BackgroundLight
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnBackgroundLight
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SecondaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerHighestLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight
import com.example.kalaseduh.utils.toFormattedDate

@Composable
fun ReservationScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .background(
                color = BackgroundLight,
            )
            .verticalScroll(rememberScrollState()),
    ) {
        ReservationHeader(
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Text(
            "Tanggal & Jam Kedatangan",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        ListOfDate()
        ListOfTime()
        GuestTotal()
        CafeArea(
            modifier = Modifier.padding(vertical = 28.dp)
        )
        CafeAreaCard()
        ConfirmationCard(
            modifier = Modifier.padding(horizontal = 16.dp),
            table = "M3",
            spec = "Dekat Stopkontak",
            seats = 2,
            date = "2026-12-24T10:00:00+07:00"
        )
    }
}

@Composable
private fun ListOfDate() {
    var selectedDate by remember { mutableStateOf("2026-12-24T10:00:00+07:00") }
    LazyRow(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
    ) {
        items(dates) {
            val isSelected = selectedDate == it
            SelectableChip(
                label = it.toFormattedDate("EEE, dd MMM"),
                isSelected = isSelected,
                onClick = {
                    selectedDate = it
                },
                textStyle =
                    TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                    ),
            )
        }
    }
}

@Composable
private fun ListOfTime() {
    var selectedDate by remember { mutableStateOf("2026-12-24T10:00:00+07:00") }
    LazyRow(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
    ) {
        items(dates) {
            val isSelected = selectedDate == it
            SelectableChip(
                label = it.toFormattedDate("HH:mm"),
                isSelected = isSelected,
                onClick = {
                    selectedDate = it
                },
                textStyle =
                    TextStyle(
                        fontSize = 12.sp,
                    ),
                modifier = Modifier,
            )
        }
    }
}

@Composable
private fun GuestTotal() {
    var selectedGuest by remember { mutableStateOf(guestOptions.first()) }
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            "Jumlah Tamu",
        )
        Row {
            guestOptions.forEach {
                val isSelected = selectedGuest == it
                SelectableChip(
                    label = it,
                    isSelected = isSelected,
                    onClick = {
                        selectedGuest = it
                    },
                    textStyle =
                        TextStyle(
                            fontSize = 12.sp,
                        ),
                    modifier =
                        Modifier
                            .defaultMinSize(
                                minWidth = 40.dp,
                                minHeight = 40.dp,
                            ),
                    contentPadding =
                        PaddingValues(
                            horizontal = 12.dp,
                            vertical = 8.dp,
                        ),
                )
            }
        }
    }
}

@Composable
private fun CafeArea(
    modifier: Modifier = Modifier
) {
    var selectedArea by remember { mutableStateOf(areaData.first()) }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            "Pilih Area & Denah Meja",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(areaData) {
                val isSelected = selectedArea == it
                SelectableChip(
                    label = it.label,
                    icon = it.icon,
                    isSelected = isSelected,
                    onClick = {
                        selectedArea = it
                    },
                    textStyle =
                        TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        ),
                    modifier = Modifier,
                )
            }
        }
    }
}

@Composable
private fun CafeAreaCard() {
    var selectedTable by remember { mutableStateOf(tableList.first()) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .background(
                color = SurfaceContainerLowLight,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                color = BorderColor,
                shape = RoundedCornerShape(16.dp),
                width = 1.dp
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                tableType.forEach {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        when (it) {
                            "Tersedia" -> Box(
                                Modifier
                                    .width(10.dp)
                                    .height(10.dp)
                                    .background(
                                        color = Color.White,
                                        shape = RoundedCornerShape(50.dp)
                                    )
                            )

                            "Dipilih" -> Box(
                                Modifier
                                    .width(10.dp)
                                    .height(10.dp)
                                    .background(
                                        color = PrimaryLight,
                                        shape = RoundedCornerShape(50.dp)
                                    )
                            )

                            "Terisi" -> Box(
                                Modifier
                                    .width(10.dp)
                                    .height(10.dp)
                                    .background(
                                        color = SurfaceContainerHighestLight,
                                        shape = RoundedCornerShape(50.dp)
                                    )
                            )
                        }
                        Text(
                            it,
                            fontSize = 12.sp,
                            color = OnSurfaceVariantLight
                        )
                    }
                }
            }
            Text(
                "Lt. 1",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = OnSurfaceVariantLight
            )
        }
        HorizontalDivider(Modifier.padding(top = 8.dp, bottom = 12.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .background(
                    color = SurfaceContainerLight,
                    shape = RoundedCornerShape(8.dp)
                )
                .border(
                    width = 1.dp,
                    color = BorderColor,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 12.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Bar Espresso & Kasir",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = OnSurfaceVariantLight
            )
            Icon(
                Icons.Outlined.EmojiFoodBeverage,
                contentDescription = "Espresso",
                tint = OnSurfaceVariantLight,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            tableList.chunked(2).forEach { rowTables ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    rowTables.forEach { table ->
                        val isActive = table == selectedTable
                        CafeTableCard(
                            modifier = Modifier.weight(1f),
                            table.name,
                            table.spec,
                            isActive,
                            onClick = { selectedTable = table },
                            enabled = table.enabled,
                            icon = table.icon,
                        )
                    }
                    if (rowTables.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun CafeTableCard(
    modifier: Modifier = Modifier,
    tableName: String,
    tableSpec: String,
    active: Boolean,
    onClick: () -> Unit,
    enabled: Boolean = true,
    icon: ImageVector? = null,
) {
    val containerColor = when {
        !enabled -> SurfaceContainerHighestLight
        active -> PrimaryLight
        else -> Color.White
    }

    val titleColor = when {
        !enabled -> OnSurfaceVariantLight.copy(alpha = 0.6f)
        active -> Color.White
        else -> OnSurfaceLight
    }

    val subtitleColor = when {
        !enabled -> OnSurfaceVariantLight.copy(alpha = 0.5f)
        active -> Color.White.copy(alpha = 0.85f)
        else -> OnSurfaceVariantLight
    }

    val borderColor = when {
        !enabled -> Color.Transparent
        active -> PrimaryLight
        else -> OutlineVariantLight
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(containerColor)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(enabled) { onClick() }
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                tableName,
                fontSize = 14.sp,
                color = titleColor
            )
            if (!enabled) {
                Text(
                    text = "Terisi",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = titleColor
                )
            } else if (icon != null) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = titleColor,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Text(
            tableSpec,
            fontSize = 12.sp,
            color = subtitleColor
        )
    }
}

@Composable
private fun ConfirmationCard(
    modifier: Modifier = Modifier,
    table: String,
    spec: String,
    date: String,
    seats: Int,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, OutlineVariantLight),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    "Tempat Terpilih",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = SecondaryLight
                )
                Text(
                    "Meja $table - $spec - $seats kursi",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnBackgroundLight
                )
                Text(
                    date.toFormattedDate(),
                    fontSize = 12.sp,
                    color = OnSurfaceVariantLight
                )
            }
            Spacer(Modifier.height(12.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryLight,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Text(
                        "Konfirmasi Reservasi - Meja $table",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = PrimaryLight
                    ),
                    border = BorderStroke(1.dp, BorderColor)
                ) {
                    Text(
                        "Pesan Kopi Sekalian",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ReservationScreenPreview() {
    ReservationScreen()
}
