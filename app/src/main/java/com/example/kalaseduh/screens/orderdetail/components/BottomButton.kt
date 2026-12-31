package com.example.kalaseduh.screens.orderdetail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight
import com.example.kalaseduh.utils.toRupiah

@Composable
fun BottomButton(
    modifier: Modifier = Modifier,
    totalPrice: Int,
    amount: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onClickAdd: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        HorizontalDivider(
            thickness = 1.dp,
            color = BorderColor
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White
                )
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .background(
                        color = SurfaceContainerLowLight,
                        shape = RoundedCornerShape(50.dp)
                    )
                    .border(
                        color = BorderColor,
                        shape = RoundedCornerShape(50.dp),
                        width = 1.dp
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                IconButton(
                    onClick = {
                        onDecrease()
                    },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        Icons.Outlined.Remove,
                        contentDescription = "add",
                        tint = OnSurfaceLight,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    amount.toString(),
                    fontSize = 14.sp,
                    color = OnSurfaceLight
                )
                IconButton(
                    onClick = {
                        onIncrease()
                    },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        Icons.Outlined.Add,
                        contentDescription = "decrease",
                        tint = OnSurfaceLight,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Button(
                onClick = {
                    onClickAdd()
                },
                modifier = Modifier
                    .weight(1f)
                    .size(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryLight,
                    contentColor = Color.White,
                ),
            ) {
                Icon(
                    Icons.Outlined.ShoppingBag,
                    contentDescription = "bag"
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "Tambah - ${totalPrice.toRupiah()}"
                )
            }
        }
    }
}

@Preview
@Composable
private fun BottomButtonPreview() {
    BottomButton(
        Modifier,
        320000000,
        1,
        {},
        {},
        {}
    )
}