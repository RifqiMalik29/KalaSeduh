package com.example.kalaseduh.data

enum class ProductTemperature(
    val label: String,
    val extraPrice: Int = 0
) {
    ICE("Ice"),
    HOT("Hot"),
}

enum class ProductSize(
    val label: String,
    val extraPrice: Int = 0
) {
    REGULAR("Regular", 0),
    LARGE("Large", 5000),
    VENTI("Venti", 10000)
}

enum class MilkOption(
    val label: String,
    val extraPrice: Int = 0
) {
    OAT("Oat Milk", 0),
    FRESH("Fresh Milk", 0),
    ALMOND("Almond Milk", 5000),
}

enum class SweetLevel(
    val label: String,
    val extraPrice: Int = 0
) {
    NORMAL("Normal"),
    LESS("Less Sugar"),
    FREE("Sugar Free")
}

enum class ProductCardLandscape{
    HORIZONTAL,
    VERTICAL
}

data class Product(
    val id: Int,
    val image: String,
    val name: String,
    val desc: String,
    val price: Int,
)

data class ProductVariation(
    val product: Product,
    val temperature: ProductTemperature = ProductTemperature.ICE,
    val size: ProductSize = ProductSize.REGULAR,
    val milkOptions: MilkOption = MilkOption.OAT,
    val sweetLevel: SweetLevel = SweetLevel.NORMAL
)