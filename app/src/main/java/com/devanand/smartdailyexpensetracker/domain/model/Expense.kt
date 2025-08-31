package com.devanand.smartdailyexpensetracker.domain.model

import android.net.Uri
import java.time.Instant
import java.time.LocalDate

data class Expense(
    val id: Long = 0,
    val title: String,
    val amountPaise: Long,
    val category: String,
    val notes: String?,
    val date: LocalDate,
    val createdAt: Instant,   //Instant repplace by
    val receiptUri: Uri?
)
