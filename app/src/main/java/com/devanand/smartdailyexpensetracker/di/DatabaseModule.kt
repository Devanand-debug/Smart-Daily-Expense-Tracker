package com.devanand.smartdailyexpensetracker.di

import android.content.Context
import androidx.room.Room
import com.devanand.smartdailyexpensetracker.data.ExpenseRepositoryImpl
import com.devanand.smartdailyexpensetracker.data.local.ExpenseDao
import com.devanand.smartdailyexpensetracker.data.local.ExpenseDb
import com.devanand.smartdailyexpensetracker.domain.repository.ExpenseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDb(@ApplicationContext context: Context): ExpenseDb =
        Room.databaseBuilder(context, ExpenseDb::class.java, "expense.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideDao(db: ExpenseDb) = db.exppenseDao()

    @Provides
    @Singleton
    fun provideRepo(dao: ExpenseDao): ExpenseRepository = ExpenseRepositoryImpl(dao)


//    @Provides
//    @Singleton
//    fun providePrefs(@ApplicationContext ctx: Context) = ctx.dataStore
}