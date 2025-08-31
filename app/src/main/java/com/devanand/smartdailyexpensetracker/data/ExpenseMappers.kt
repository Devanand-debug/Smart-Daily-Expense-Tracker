package com.devanand.smartdailyexpensetracker.data

import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import com.devanand.smartdailyexpensetracker.data.local.ExpenseEntity
import com.devanand.smartdailyexpensetracker.domain.model.Expense
import java.time.Instant
import java.time.LocalDate

    @RequiresApi(Build.VERSION_CODES.O)
    fun Expense.toEntity(): ExpenseEntity = ExpenseEntity(
        id = id,
        title = title,
        amount = amountPaise,
        category = category,
        notes = notes,
        dateEpochDay = date.toEpochDay(),
        createdAt = createdAt.toEpochMilli(),
        receiptUri = receiptUri?.toString()
    )


    @RequiresApi(Build.VERSION_CODES.O)
    fun ExpenseEntity.toDomain(): Expense = Expense(
        id = id,
        title = title,
        amountPaise = amount,
        category = category,
        notes = notes,
        date = LocalDate.ofEpochDay(dateEpochDay),
        createdAt = Instant.ofEpochMilli(createdAt),
        receiptUri = receiptUri?.let(Uri::parse)
    )