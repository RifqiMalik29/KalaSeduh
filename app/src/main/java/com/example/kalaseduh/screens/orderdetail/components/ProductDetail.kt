package com.example.kalaseduh.screens.orderdetail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalaseduh.ui.theme.OnBackgroundLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.utils.toRupiah

@Composable
fun ProductDetail(
    modifier: Modifier = Modifier,
    name: String,
    price: Int,
    desc: String,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                name,
                fontSize = 28.sp,
                color = OnBackgroundLight,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.width(16.dp))
            Text(
                price.toRupiah(),
                fontSize = 14.sp,
                color = PrimaryLight
            )
        }
        Text(
            desc,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = OnSurfaceVariantLight
        )
    }
}

@Preview
@Composable
private fun ProductDetailPreview() {
    ProductDetail(
        name = "Kopi Susu Kala",
        price = 32000,
        desc = "Espress double shot house blend Aceh-Floter dipadukan dengan susu oat lembut dan gula aren orgnaik"
    )
}