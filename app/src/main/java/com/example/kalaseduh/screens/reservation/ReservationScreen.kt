package com.example.kalaseduh.screens.reservation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kalaseduh.screens.reservation.components.ReservationHeader
import com.example.kalaseduh.ui.theme.BackgroundLight

@Composable
fun ReservationScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .background(
                color = BackgroundLight
            )
            .verticalScroll(rememberScrollState())
    ) {
        ReservationHeader()
    }
}

@Preview
@Composable
private fun ReservationScreenPreview() {
    ReservationScreen()
}