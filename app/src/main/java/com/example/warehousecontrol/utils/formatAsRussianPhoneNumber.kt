package com.example.warehousecontrol.utils

fun String.formatAsRussianPhoneNumber(): String {
    val digitsOnly = this.replace(Regex("\\D"), "")

    if (digitsOnly.length == 11) {
        val country = "8"
        val region = digitsOnly.substring(1, 4)
        val part1 = digitsOnly.substring(4, 7)
        val part2 = digitsOnly.substring(7, 9)
        val part3 = digitsOnly.substring(9, 11)

        return "$country ($region) $part1-$part2-$part3"
    }

    if (digitsOnly.length == 10) {
        val region = digitsOnly.substring(0, 3)
        val part1 = digitsOnly.substring(3, 6)
        val part2 = digitsOnly.substring(6, 8)
        val part3 = digitsOnly.substring(8, 10)

        return "8 ($region) $part1-$part2-$part3"
    }

    return this
}