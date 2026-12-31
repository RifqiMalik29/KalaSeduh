package com.example.kalaseduh.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.kalaseduh.data.Product
import com.example.kalaseduh.ui.theme.OnBackgroundLight
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight
import com.example.kalaseduh.utils.toRupiah

@Composable
fun ProductCardVertical(
    product: Product,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = OutlineVariantLight,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp),
    ) {
        AsyncImage(
            model = product.image,
            contentDescription = product.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
        )
        Text(
            product.name,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 22.sp,
            color = OnSurfaceLight,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            product.desc,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            color = OnSurfaceVariantLight,
            minLines = 2,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                product.price.toRupiah(),
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = OnBackgroundLight
            )
            AddToCartButton(
                onClick
            )
        }
    }
}

@Composable
fun ProductCardHorizontal(
    product: Product,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = OutlineVariantLight,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = product.image,
            contentDescription = product.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.width(12.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                product.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 22.sp,
                color = OnSurfaceLight,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                product.desc,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = OnSurfaceVariantLight,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                product.price.toRupiah(),
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = OnBackgroundLight
            )
        }
        Spacer(Modifier.width(12.dp))
        AddToCartButton(
            onClick
        )
    }
}

@Composable
fun AddToCartButton(
    onClick: () -> Unit
) {
    OutlinedIconButton(
        onClick = {
            onClick()
        },
        modifier = Modifier.size(32.dp),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = SurfaceContainerLowLight
        ),
        border = BorderStroke(1.dp, OutlineVariantLight)
    ) {
        Icon(
            Icons.Default.Add,
            contentDescription = "add-button",
            tint = PrimaryLight
        )
    }
}

@Preview
@Composable
fun ProductCardHorizontalPreview() {
    ProductCardHorizontal(
        product = Product(
            1,
            "https://assets.terradium.io/projects/a297a250-bbb0-5f55-bc32-b0bd9d6aa048/content/207488ca-fc38-4d9e-99ea-f8e189b66bce/featured.jpg",
            "Kopi Susu Kala",
            "Espresso blend, susu oat Espresso blend, susu oat Espresso blend, susu oat Espresso blend, susu oat Espresso blend, susu oat",
            32000
        ),
        {}
    )
}