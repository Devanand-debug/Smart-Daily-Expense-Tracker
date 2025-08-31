package com.devanand.smartdailyexpensetracker.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.devanand.smartdailyexpensetracker.data.local.ExpenseDao
import com.devanand.smartdailyexpensetracker.data.local.ExpenseEntity
import com.devanand.smartdailyexpensetracker.domain.repository.ExpenseRepository
import com.devanand.smartdailyexpensetracker.domain.model.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
    private val dao: ExpenseDao
): ExpenseRepository {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeToday(today: LocalDate): Flow<List<Expense>> =
        dao.observeByDay(today.toEpochDay()).map { it.map(ExpenseEntity::toDomain) }


    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeTotalToday(today: LocalDate): Flow<Long> =
        dao.observeTotalForDay(today.toEpochDay()).map { it ?: 0L }


    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeBetween(start: LocalDate, end: LocalDate): Flow<List<Expense>> =
        dao.observeBetween(start.toEpochDay(), end.toEpochDay()).map { it.map(ExpenseEntity::toDomain) }


    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeDailyTotals(start: LocalDate, end: LocalDate): Flow<List<Pair<LocalDate, Long>>> =
        dao.observeDailyTotals(start.toEpochDay(), end.toEpochDay()).map { rows ->
            rows.map { LocalDate.ofEpochDay(it.day) to it.total }
        }


    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeCategoryTotals(start: LocalDate, end: LocalDate): Flow<List<Pair<String, Long>>> =
        dao.observeCategoryTotals(start.toEpochDay(), end.toEpochDay()).map { rows ->
            rows.map { it.category to it.total }
        }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeAllExpenses(): Flow<List<Expense>> =
        dao.observeAllExpenses().map { list ->
            list.map { it.toDomain() }
        }

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun add(expense: Expense): Long = dao.insert(expense.toEntity())
    override suspend fun delete(id: Long) = dao.delete(id)
}