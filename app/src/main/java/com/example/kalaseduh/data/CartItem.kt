package com.example.kalaseduh.data

data class CartItem(
    val product: Product,
    val temperature: ProductTemperature = ProductTemperature.ICE,
    val size: ProductSize = ProductSize.REGULAR,
    val milkOption: MilkOption = MilkOption.OAT,
    val sweetLevel: SweetLevel = SweetLevel.NORMAL,
    val note: String = "",
    val quantity: Int = 1
) {
    val unitPrice: Int
        get() = product.price +
                temperature.extraPrice +
                size.extraPrice +
                milkOption.extraPrice

    val totalPrice: Int
        get() = unitPrice * quantity
}
