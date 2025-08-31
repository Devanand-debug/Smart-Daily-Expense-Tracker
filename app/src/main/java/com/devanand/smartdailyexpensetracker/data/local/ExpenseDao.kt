package com.devanand.smartdailyexpensetracker.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.devanand.smartdailyexpensetracker.domain.model.CategoryTotalRow
import com.devanand.smartdailyexpensetracker.domain.model.DailyTotalRow
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ExpenseEntity): Long


    @Query("DELETE FROM expenses WHERE id = :id")
    suspend fun delete(id: Long)


    @Query("SELECT * FROM expenses WHERE dateEpochDay = :epochDay ORDER BY createdAt DESC")
    fun observeByDay(epochDay: Long): Flow<List<ExpenseEntity>>


    @Query("SELECT SUM(amount) FROM expenses WHERE dateEpochDay = :epochDay")
    fun observeTotalForDay(epochDay: Long): Flow<Long?>


    @Query("SELECT * FROM expenses WHERE dateEpochDay BETWEEN :start AND :end ORDER BY dateEpochDay DESC, createdAt DESC")
    fun observeBetween(start: Long, end: Long): Flow<List<ExpenseEntity>>


    @Query("SELECT dateEpochDay as day, SUM(amount) as total FROM expenses WHERE dateEpochDay BETWEEN :start AND :end GROUP BY dateEpochDay ORDER BY day ASC")
    fun observeDailyTotals(start: Long, end: Long): Flow<List<DailyTotalRow>>


    @Query("SELECT category as category, SUM(amount) as total FROM expenses WHERE dateEpochDay BETWEEN :start AND :end GROUP BY category ORDER BY total DESC")
    fun observeCategoryTotals(start: Long, end: Long): Flow<List<CategoryTotalRow>>

    @Query("SELECT * FROM expenses ORDER BY dateEpochDay DESC, createdAt DESC")
    fun observeAllExpenses(): Flow<List<ExpenseEntity>>

}