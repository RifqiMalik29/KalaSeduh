package com.example.kalaseduh.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.kalaseduh.components.FloatingCartBar
import com.example.kalaseduh.components.MenuFilter
import com.example.kalaseduh.components.MenuTitle
import com.example.kalaseduh.components.ProductCardHorizontal
import com.example.kalaseduh.components.ProductCardVertical
import com.example.kalaseduh.components.ReservationCard
import com.example.kalaseduh.components.SegmentSwitcher
import com.example.kalaseduh.data.MenuFilterType
import com.example.kalaseduh.data.OrderType
import com.example.kalaseduh.data.ProductData
import com.example.kalaseduh.ui.theme.BackgroundLight
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.viewmodel.CartViewModel

@Composable
fun HomeScreen(navController: NavController, cartViewModel: CartViewModel) {
    var orderType by remember { mutableStateOf(OrderType.DINE) }
    var filterType by remember { mutableStateOf(MenuFilterType.ALL) }
    val products = ProductData.products

    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .background(color = BackgroundLight)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp),
        ) {
            Column(
                modifier =
                    Modifier
                        .padding(horizontal = 16.dp),
            ) {
                HomeHeader(
                    cartViewModel.totalItems
                )
                Spacer(Modifier.height(12.dp))
                SegmentSwitcher(
                    items = OrderType.entries,
                    selectedItem = orderType,
                    label = { it.label },
                    onItemSelected = { orderType = it },
                )
                Spacer(Modifier.height(28.dp))
                ReservationCard(
                    availableSpace = 14,
                )
                Spacer(Modifier.height(28.dp))
                TodayFavorite()
            }
            Spacer(Modifier.height(12.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
            ) {
                items(products) { product ->
                    ProductCardVertical(
                        product,
                        modifier = Modifier.width(210.dp),
                        onClick = {
                            navController.navigate("product/${product.id}")
                        }
                    )
                }
            }
            Spacer(Modifier.height(28.dp))
            MenuTitle(
                "Menu lengkap",
                modifier = Modifier.padding(horizontal = 16.dp),
            )
            Spacer(Modifier.height(12.dp))
            MenuFilter(
                selectedFilter = filterType,
                onPressFilter = { filterType = it },
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                products.forEach { product ->
                    ProductCardHorizontal(
                        product = product,
                        onClick = {
                            navController.navigate("product/${product.id}")
                        }
                    )
                }
            }
            Spacer(Modifier.height(80.dp))
        }
        if (cartViewModel.totalItems > 0) {
            FloatingCartBar(
                cartViewModel.totalItems,
                cartViewModel.totalPrice,
                {

                },
                modifier =
                    Modifier
                        .align(Alignment.BottomCenter) // avoid using BottomEnd. even though it's same in UI but for contingency plan when device have big width it will stay in the middle. but if we use BottomEnd it will end up in right side.
                        .padding(vertical = 11.dp, horizontal = 16.dp),
            )
        }
    }
}

@Composable
fun HomeHeader(
    quantity: Int
) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    Icons.Default.AddLocation,
                    contentDescription = "location",
                    tint = PrimaryLight,
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Kemang, Jakarta Selatan",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnSurfaceLight,
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                "Kala Seduh",
                fontSize = 28.sp,
                color = OnSurfaceLight,
            )
        }
        BadgedBox(
            badge = {
                if (quantity > 0) {
                    Badge(
                        containerColor = PrimaryLight,
                        contentColor = Color.White,
                    ) {
                        Text(
                            text = "$quantity",
                            fontSize = 12.sp,
                        )
                    }
                }
            },
        ) {
            OutlinedIconButton(
                onClick = {},
                modifier = Modifier.size(40.dp),
                border =
                    BorderStroke(
                        width = 1.dp,
                        color = OutlineVariantLight,
                    ),
            ) {
                Icon(
                    Icons.Default.ShoppingBag,
                    contentDescription = "shopping-bag",
                    tint = Color.Black,
                )
            }
        }
    }
}

@Composable
fun TodayFavorite() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        MenuTitle(
            "Favorit hari ini",
        )
        Text(
            "Racikan barista",
            fontSize = 12.sp,
            color = OnSurfaceVariantLight,
        )
    }
}

@Preview
@Composable
fun GeneralPreview() {
    HomeScreen(
        navController = rememberNavController(),
        cartViewModel = viewModel()
    )
}
