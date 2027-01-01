package com.example.kalaseduh.screens.orderdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.kalaseduh.data.CartItem
import com.example.kalaseduh.data.MilkOption
import com.example.kalaseduh.data.ProductData
import com.example.kalaseduh.data.ProductSize
import com.example.kalaseduh.data.ProductTemperature
import com.example.kalaseduh.data.SweetLevel
import com.example.kalaseduh.screens.orderdetail.components.BottomButton
import com.example.kalaseduh.screens.orderdetail.components.OrderCustomization
import com.example.kalaseduh.components.HeaderWithIcon
import com.example.kalaseduh.screens.orderdetail.components.ProductDetail
import com.example.kalaseduh.ui.theme.BackgroundLight
import com.example.kalaseduh.ui.theme.OnBackgroundLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.viewmodel.CartViewModel

@Composable
fun OrderDetailScreen(
    navController: NavController,
    productId: Int,
    cartViewModel: CartViewModel
) {
    val productDetail =
        ProductData.products.find { it.id == productId } ?: ProductData.products.first()

    var selectedTemp by remember { mutableStateOf(ProductTemperature.ICE) }
    var selectedSize by remember { mutableStateOf(ProductSize.REGULAR) }
    var selectedMilk by remember { mutableStateOf(MilkOption.OAT) }
    var selectedSweet by remember { mutableStateOf(SweetLevel.NORMAL) }
    var note by remember { mutableStateOf("") }

    var quantity by remember { mutableStateOf(1) }
    val unitPrice = productDetail.price +
            selectedTemp.extraPrice +
            selectedSize.extraPrice +
            selectedMilk.extraPrice
    val totalPrice = unitPrice * quantity


    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = BackgroundLight
                )
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            HeaderWithIcon(
                label = "Detail Minuman",
                modifier = Modifier.padding(bottom = 12.dp),
                onClickLeft = {
                    navController.popBackStack()
                },
                leftIcon = Icons.Outlined.ArrowBack,
                rightIcon = Icons.Outlined.FavoriteBorder
            )
            AsyncImage(
                productDetail.image,
                contentDescription = "product image",
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .defaultMinSize(
                        minHeight = 254.dp
                    ),
                contentScale = ContentScale.Crop,
            )
            Spacer(Modifier.height(17.dp))
            ProductDetail(
                name = productDetail.name,
                price = productDetail.price,
                desc = productDetail.desc
            )
            Spacer(Modifier.height(28.dp))
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                OrderCustomization(
                    items = ProductTemperature.entries,
                    label = { it.label },
                    selectedItem = selectedTemp,
                    onItemClicked = { selectedTemp = it },
                    sectionTitle = "Suhu Penyajian",
                    equalWidth = true
                )
                OrderCustomization(
                    items = ProductSize.entries,
                    label = { size ->
                        if (size.extraPrice > 0) "${size.label} (+${size.extraPrice / 1000}rb)"
                        else size.label
                    },
                    selectedItem = selectedSize,
                    onItemClicked = { selectedSize = it },
                    sectionTitle = "Ukuran Gelas",
                    equalWidth = true
                )
                OrderCustomization(
                    items = MilkOption.entries,
                    label = { milk ->
                        if (milk.extraPrice > 0) "${milk.label} (+${milk.extraPrice / 1000}rb)"
                        else milk.label
                    },
                    selectedItem = selectedMilk,
                    onItemClicked = { selectedMilk = it },
                    sectionTitle = "Pilihan Susu"
                )
                OrderCustomization(
                    items = SweetLevel.entries,
                    label = { it.label },
                    selectedItem = selectedSweet,
                    onItemClicked = { selectedSweet = it },
                    sectionTitle = "Tingkat Manis"
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Catatan Untuk Barista",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = OnBackgroundLight
                    )
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = note,
                        onValueChange = { note = it },
                        placeholder = {
                            Text("Contoh: es batu dipisah atau ekstra hangat")
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = PrimaryLight,
                            unfocusedBorderColor = OutlineVariantLight,
                            cursorColor = PrimaryLight
                        ),
                        minLines = 1,
                        maxLines = 3,
                    )
                    Spacer(Modifier.height(96.dp))
                }
            }
        }
        BottomButton(
            modifier = Modifier.align(Alignment.BottomCenter),
            totalPrice,
            quantity,
            {
                quantity++
            },
            {
                if (quantity > 1) quantity--
            },
            {
                cartViewModel.addToCart(
                    CartItem(
                        product = productDetail,
                        temperature = selectedTemp,
                        size = selectedSize,
                        milkOption = selectedMilk,
                        sweetLevel = selectedSweet,
                        note = note,
                        quantity = quantity
                    )
                )
                navController.popBackStack()
            }
        )
    }
}

@Preview
@Composable
private fun OrderDetailScreenPreview() {
    OrderDetailScreen(
        rememberNavController(),
        1,
        cartViewModel = CartViewModel()
    )
}