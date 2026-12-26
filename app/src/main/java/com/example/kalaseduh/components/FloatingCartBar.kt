package com.example.kalaseduh.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.utils.toRupiah

@Composable
fun FloatingCartBar(
    itemAmount: Int,
    totalPrice: Int,
    onPressButton: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = {
            onPressButton()
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryLight,
            contentColor = Color.White
        ),
        modifier = modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Outlined.ShoppingBag,
                    contentDescription = "shopping-bag",
                    tint = Color.White
                )
                Text(
                    "$itemAmount item · ${totalPrice.toRupiah()}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Lanjut Bayar",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                )
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = "chevron-right",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun FloatingCartBarPreview() {
    FloatingCartBar(
        itemAmount = 2,
        totalPrice = 64000,
        onPressButton = {}
    )
}