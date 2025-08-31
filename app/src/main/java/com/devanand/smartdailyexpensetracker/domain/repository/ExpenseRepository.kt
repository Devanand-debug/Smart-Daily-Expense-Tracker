package com.devanand.smartdailyexpensetracker.domain.repository

import com.devanand.smartdailyexpensetracker.domain.model.Expense
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface ExpenseRepository {
    fun observeToday(today: LocalDate): Flow<List<Expense>>
    fun observeTotalToday(today: LocalDate): Flow<Long>
    fun observeBetween(start: LocalDate, end: LocalDate): Flow<List<Expense>>
    fun observeDailyTotals(start: LocalDate, end: LocalDate): Flow<List<Pair<LocalDate, Long>>>
    fun observeCategoryTotals(start: LocalDate, end: LocalDate): Flow<List<Pair<String, Long>>>
    fun observeAllExpenses(): Flow<List<Expense>>
    suspend fun add(expense: Expense): Long
    suspend fun delete(id: Long)
}