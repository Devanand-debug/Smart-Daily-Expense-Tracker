package com.devanand.smartdailyexpensetracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ExpenseEntity::class], version = 1)
abstract class ExpenseDb: RoomDatabase() {

    abstract fun exppenseDao(): ExpenseDao
}