package com.devanand.smartdailyexpensetracker.ui.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devanand.smartdailyexpensetracker.domain.repository.ExpenseRepository
import com.devanand.smartdailyexpensetracker.domain.model.Expense
import com.devanand.smartdailyexpensetracker.domain.model.ExpenseListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

//@HiltViewModel
//class ExpenseListViewModel @Inject constructor(
//    repo: ExpenseRepository
//) : ViewModel() {
//
//    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
//    val expenses: StateFlow<List<Expense>> = repo.observeToday(today = LocalDate.EPOCH)
//        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
//}

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class ExpenseListViewModel @Inject constructor(
    private val repo: ExpenseRepository
) : ViewModel() {

    val expenses: StateFlow<List<Expense>> = repo
        .observeAllExpenses()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _uiState = MutableStateFlow(ExpenseListUiState())
    val uiState: StateFlow<ExpenseListUiState> = _uiState.asStateFlow()

    init {
        loadToday() // Default = Today’s expenses
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun loadToday() {
        val today = LocalDate.now()
        viewModelScope.launch {
            repo.observeToday(today).collect { list ->
                _uiState.value = _uiState.value.copy(
                    expenses = list,
                    totalCount = list.size,
                    totalAmount = list.sumOf { it.amountPaise } / 100.0
                )
            }
        }
    }

    fun loadByDate(date: LocalDate) {
        viewModelScope.launch {
            repo.observeToday(date).collect { list ->
                _uiState.value = _uiState.value.copy(
                    expenses = list,
                    totalCount = list.size,
                    totalAmount = list.sumOf { it.amountPaise } / 100.0
                )
            }
        }
    }

    fun toggleGrouping() {
        val grouped = !_uiState.value.groupByCategory
        _uiState.value = _uiState.value.copy(groupByCategory = grouped)
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            repo.delete(expense.id)
        }
    }

}
