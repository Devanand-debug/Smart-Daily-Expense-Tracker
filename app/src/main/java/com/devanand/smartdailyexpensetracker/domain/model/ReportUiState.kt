package com.devanand.smartdailyexpensetracker.domain.model

import java.time.LocalDate

data class ReportUiState(
    val dailyTotals: Map<LocalDate, Long> = emptyMap(),
    val categoryTotals: Map<String, Long> = emptyMap()
)
