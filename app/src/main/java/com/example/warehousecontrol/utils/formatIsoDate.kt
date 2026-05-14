package com.example.warehousecontrol.utils

import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun formatIsoDate(isoString: String): String {
    return try {
        val zonedDateTime = ZonedDateTime.parse(isoString)

        val locale = Locale.forLanguageTag("ru")
        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", locale)

        zonedDateTime.format(formatter)
    } catch (e: Exception) {
        isoString
    }
}