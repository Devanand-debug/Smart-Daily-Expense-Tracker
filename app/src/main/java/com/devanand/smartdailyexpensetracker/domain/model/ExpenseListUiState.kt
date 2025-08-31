package com.devanand.smartdailyexpensetracker.domain.model

data class ExpenseListUiState(
    val expenses: List<Expense> = emptyList(),
    val totalCount: Int = 0,
    val totalAmount: Double = 0.0,
    val groupByCategory: Boolean = false
)