package com.devanand.smartdailyexpensetracker.ui.common

import android.annotation.SuppressLint

@SuppressLint("DefaultLocale")
fun Long?.rupees(): String {
    val paise = this ?: 0L
    return "₹" + String.format("%.2f", paise / 100.0)
}

val categories = listOf("Staff", "Travel", "Food", "Utility")