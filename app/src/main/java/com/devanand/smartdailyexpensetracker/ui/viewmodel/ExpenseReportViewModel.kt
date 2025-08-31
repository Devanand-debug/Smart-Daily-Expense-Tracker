package com.devanand.smartdailyexpensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.viewModelScope
import com.devanand.smartdailyexpensetracker.domain.model.ReportUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class ExpenseReportViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(ReportUiState())
    val state: StateFlow<ReportUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            // Mock 7 days daily totals
            val today = LocalDate.now()
            val daily = (0..6).associate { offset ->
                today.minusDays(offset.toLong()) to (500L..5000L).random()
            }.toSortedMap()

            // Mock category totals
            val categories = mapOf(
                "Staff" to (2000L..8000L).random(),
                "Travel" to (1000L..4000L).random(),
                "Food" to (500L..3000L).random(),
                "Utility" to (1500L..6000L).random()
            )

            _state.value = ReportUiState(
                dailyTotals = daily,
                categoryTotals = categories
            )
        }
    }
}
