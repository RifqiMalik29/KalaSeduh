package com.example.kalaseduh.screens.cart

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.EventSeat
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.kalaseduh.components.BaseCard
import com.example.kalaseduh.components.HeaderWithIcon
import com.example.kalaseduh.data.ProductData
import com.example.kalaseduh.ui.theme.BackgroundLight
import com.example.kalaseduh.ui.theme.BorderColor
import com.example.kalaseduh.ui.theme.OnBackgroundLight
import com.example.kalaseduh.ui.theme.OnSurfaceLight
import com.example.kalaseduh.ui.theme.OnSurfaceVariantLight
import com.example.kalaseduh.ui.theme.OutlineVariantLight
import com.example.kalaseduh.ui.theme.PrimaryLight
import com.example.kalaseduh.ui.theme.SurfaceContainerLowLight
import com.example.kalaseduh.utils.toRupiah

@Composable
fun CartScreen(
    navController: NavController
) {
    val previewProducts = ProductData.products.take(2)
    var selectedPayment by remember { mutableStateOf("QRIS") }
    val subtotal = previewProducts.sumOf { it.price }
    val serviceFee = 2000
    val total = subtotal + serviceFee

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BackgroundLight)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HeaderWithIcon(
                label = "Keranjang & Bayar",
                leftIcon = Icons.Outlined.ArrowBack,
                onClickLeft = {
                    navController.popBackStack()
                }
            )

            // Info layanan & meja
            BaseCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.EventSeat,
                            contentDescription = null,
                            tint = PrimaryLight,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                "Dine-In · Meja M3",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = OnSurfaceLight
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Kam, 24 Des · 14:00 WIB",
                                fontSize = 12.sp,
                                color = OnSurfaceVariantLight
                            )
                        }
                    }
                    OutlinedButton(
                        onClick = {},
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.White,
                            contentColor = PrimaryLight
                        ),
                        border = BorderStroke(1.dp, BorderColor),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Text(
                            "Ubah",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            // Daftar pesanan
            Text(
                text = "Pesanan kamu",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = OnBackgroundLight
            )
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                previewProducts.forEach { product ->
                    CartItemCard(
                        image = product.image,
                        name = product.name,
                        variant = "Ice · Regular · Oat Milk · Normal",
                        price = product.price,
                        quantity = 1,
                        onDecrease = {},
                        onIncrease = {}
                    )
                }
            }

            // Metode pembayaran
            Text(
                text = "Metode pembayaran",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = OnBackgroundLight
            )
            BaseCard(color = Color.White) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PaymentOptionRow(
                        label = "QRIS",
                        subtitle = "Scan & bayar instan",
                        icon = Icons.Outlined.QrCode2,
                        selected = selectedPayment == "QRIS",
                        onClick = { selectedPayment = "QRIS" }
                    )
                    HorizontalDivider(color = BorderColor)
                    PaymentOptionRow(
                        label = "Tunai di Kasir",
                        subtitle = "Bayar saat pesanan diambil",
                        icon = Icons.Outlined.Payments,
                        selected = selectedPayment == "Tunai",
                        onClick = { selectedPayment = "Tunai" }
                    )
                    HorizontalDivider(color = BorderColor)
                    PaymentOptionRow(
                        label = "E-Wallet / Transfer",
                        subtitle = "GoPay, OVO, Virtual Account",
                        icon = Icons.Outlined.AccountBalanceWallet,
                        selected = selectedPayment == "Wallet",
                        onClick = { selectedPayment = "Wallet" }
                    )
                }
            }

            // Ringkasan pembayaran
            Text(
                text = "Ringkasan pembayaran",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = OnBackgroundLight
            )
            BaseCard(color = Color.White) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SummaryRow(label = "Subtotal", value = subtotal.toRupiah())
                    SummaryRow(label = "Biaya layanan", value = serviceFee.toRupiah())
                    HorizontalDivider(color = BorderColor)
                    SummaryRow(
                        label = "Total pembayaran",
                        value = total.toRupiah(),
                        isBold = true
                    )
                }
            }

            Spacer(Modifier.height(96.dp))
        }

        // Bottom sticky checkout bar
        CartBottomBar(
            totalPrice = total,
            onPayClick = {},
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun CartItemCard(
    image: String,
    name: String,
    variant: String,
    price: Int,
    quantity: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    modifier: Modifier = Modifier
) {
    BaseCard(
        modifier = modifier,
        color = Color.White
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = image,
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnSurfaceLight,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = variant,
                    fontSize = 12.sp,
                    color = OnSurfaceVariantLight,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = price.toRupiah(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnBackgroundLight
                    )
                    Row(
                        modifier = Modifier
                            .background(
                                color = SurfaceContainerLowLight,
                                shape = RoundedCornerShape(50.dp)
                            )
                            .border(1.dp, BorderColor, RoundedCornerShape(50.dp))
                            .padding(horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onDecrease,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Remove,
                                contentDescription = "decrease",
                                tint = OnSurfaceLight,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = "$quantity",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnSurfaceLight,
                            modifier = Modifier.padding(horizontal = 6.dp)
                        )
                        IconButton(
                            onClick = onIncrease,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Add,
                                contentDescription = "increase",
                                tint = OnSurfaceLight,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentOptionRow(
    label: String,
    subtitle: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = PrimaryLight,
                modifier = Modifier.size(22.dp)
            )
            Column {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnSurfaceLight
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = OnSurfaceVariantLight
                )
            }
        }
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = PrimaryLight,
                unselectedColor = OutlineVariantLight
            )
        )
    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: String,
    isBold: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = if (isBold) 15.sp else 13.sp,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
            color = if (isBold) OnBackgroundLight else OnSurfaceVariantLight
        )
        Text(
            text = value,
            fontSize = if (isBold) 15.sp else 13.sp,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium,
            color = OnBackgroundLight
        )
    }
}

@Composable
private fun CartBottomBar(
    totalPrice: Int,
    onPayClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        HorizontalDivider(thickness = 1.dp, color = BorderColor)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Total bayar",
                    fontSize = 12.sp,
                    color = OnSurfaceVariantLight
                )
                Text(
                    text = totalPrice.toRupiah(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnBackgroundLight
                )
            }
            Spacer(Modifier.width(16.dp))
            Button(
                onClick = onPayClick,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryLight,
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                Text(
                    text = "Bayar Sekarang",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CartScreenPreview() {
    CartScreen(rememberNavController())
}
