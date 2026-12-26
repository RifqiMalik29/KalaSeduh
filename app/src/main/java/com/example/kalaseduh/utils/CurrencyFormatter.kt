package com.example.kalaseduh.utils

import java.text.NumberFormat
import java.util.Locale

private val indonesiaLocale = Locale.forLanguageTag("id-ID")

// toRupiah is an extension that can be used for a value
// Number is a data type to make sure the extension is usable on Number type value
fun Number.toRupiah(withSpace: Boolean = true): String {
    val formatter = NumberFormat.getCurrencyInstance(indonesiaLocale).apply {
        maximumFractionDigits = 0 // this is for removing ,00 behind number
    }
    val formatted = formatter.format(this) // this is used to take the value that sent from extension usage for example price.toRupiah that price is the "this"
    return if (withSpace) formatted.replace("Rp", "Rp ") else formatted
}