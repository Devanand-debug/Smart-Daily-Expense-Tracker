package com.devanand.smartdailyexpensetracker.domain.model

import android.net.Uri
import com.devanand.smartdailyexpensetracker.ui.common.categories

data class UiState(
    val title: String = "",
    val amountInput: String = "",
    val category: String = categories.first(),
    val notes: String = "",
    val receiptUri: Uri? = null,
    val totalToday: String = "₹0.00",
    val canSubmit: Boolean = false,
    val justSaved: Boolean = false
)
