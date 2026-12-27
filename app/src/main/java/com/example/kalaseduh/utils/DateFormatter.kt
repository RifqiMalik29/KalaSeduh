package com.example.kalaseduh.utils

import java.time.Instant
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val indonesiaLocale = Locale.forLanguageTag("id-ID")
private val defaultZone = ZoneId.of("Asia/Jakarta")

fun String.toFormattedDate(
    pattern: String = "dd MMM yyyy, HH:mm"
): String {
    return try {
        val instant = Instant.parse(this)
        val formatter = DateTimeFormatter.ofPattern(pattern, indonesiaLocale)
        instant.atZone(defaultZone).format(formatter)
    } catch (e: Exception) {
        try {
            val offsetDateTime = OffsetDateTime.parse(this)
            val formatter = DateTimeFormatter.ofPattern(pattern, indonesiaLocale)
            offsetDateTime.atZoneSameInstant(defaultZone).format(formatter)
        } catch (e2: Exception) {
            this
        }
    }
}