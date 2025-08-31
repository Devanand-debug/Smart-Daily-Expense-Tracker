package com.devanand.smartdailyexpensetracker.ui.viewmodel

import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devanand.smartdailyexpensetracker.domain.repository.ExpenseRepository
import com.devanand.smartdailyexpensetracker.domain.model.Expense
import com.devanand.smartdailyexpensetracker.domain.model.UiState
import com.devanand.smartdailyexpensetracker.ui.common.categories
import com.devanand.smartdailyexpensetracker.ui.common.rupees
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class ExpenseEntryViewModel @Inject constructor(
    private val repo: ExpenseRepository
) : ViewModel() {

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repo.observeTotalToday(LocalDate.now())
                .collect { total -> _state.update { it.copy(totalToday = total.rupees()) } }
        }
    }

    fun onTitle(v: String) = _state.update { it.copy(title = v).eval() }
    fun onAmount(v: String) = _state.update { it.copy(amountInput = v.filter { ch -> ch.isDigit() }) .eval() }
    fun onCategory(v: String) = _state.update { it.copy(category = v).eval() }
    fun onNotes(v: String) = _state.update { it.copy(notes = v.take(100)).eval() }
    fun onReceipt(uri: Uri?) = _state.update { it.copy(receiptUri = uri) }

    private fun UiState.eval() = copy(
        canSubmit = title.isNotBlank() && amountInput.isNotBlank() && amountInput.toLongOrNull() != null
    )

    fun save() {
        val s = _state.value
        val amountPaise = s.amountInput.toLong() * 100
        val yesterday = LocalDate.now().minusDays(1)
        viewModelScope.launch {
            repo.add(
                Expense(
                    title = s.title.trim(),
                    amountPaise = amountPaise,
                    category = s.category,
                    notes = s.notes,
                    date = LocalDate.now(),
                    createdAt = Instant.now(),
                    receiptUri = s.receiptUri,
                    )
            )
            _state.value = UiState(
                justSaved = true
            )
        }
    }

    fun onToastShown() {
        _state.value = _state.value.copy(justSaved = false)
    }
}

