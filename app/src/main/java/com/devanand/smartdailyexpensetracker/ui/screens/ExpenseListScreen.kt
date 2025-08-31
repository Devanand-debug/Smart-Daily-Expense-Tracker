package com.devanand.smartdailyexpensetracker.ui.screens

import android.app.DatePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.devanand.smartdailyexpensetracker.ui.viewmodel.ExpenseListViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import com.devanand.smartdailyexpensetracker.domain.model.Expense
import java.time.LocalDate

/*@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun ExpenseListScreen(
    viewModel: ExpenseListViewModel = hiltViewModel()
) {
    // Collect state from ViewModel
    val expenses by viewModel.expenses.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Expenses") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(expenses) { expense ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = expense.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "₹${expense.amountPaise / 100.0}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "Category: ${expense.category}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        if (expense.notes?.isNotBlank() == true) {
                            Text(
                                text = "Notes: ${expense.notes}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Text(
                            text = "Date: ${expense.date}",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}*/


@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ExpenseListScreen(
    viewModel: ExpenseListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Expenses") },
                actions = {
                    IconButton(onClick = { viewModel.toggleGrouping() }) {
                        Icon(Icons.Default.List, contentDescription = "Toggle Grouping")
                    }

                    IconButton(onClick = {
                        val selectedDate = LocalDate.now()
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                val pickedDate = LocalDate.of(year, month + 1, dayOfMonth)
                                viewModel.loadByDate(pickedDate)   // <-- call your ViewModel
                            },
                            selectedDate.year,
                            selectedDate.monthValue - 1,
                            selectedDate.dayOfMonth
                        ).show()
                    }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Filter by Date")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Show totals
            Text("Total Count: ${state.totalCount}", style = MaterialTheme.typography.bodyLarge)
            Text("Total Amount: ₹${state.totalAmount}", style = MaterialTheme.typography.bodyLarge)

            Spacer(Modifier.height(16.dp))

            if (state.expenses.isEmpty()) {
                // Empty state
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No expenses found", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                LazyColumn {
                    if (state.groupByCategory) {
                        val grouped = state.expenses.groupBy { it.category }
                        grouped.forEach { (category, list) ->
                            item {
                                Text(
                                    text = "Category: $category",
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                            items(list) { expense ->
                                ExpenseRowNew(
                                    expense = expense,
                                    onDelete = { viewModel.deleteExpense(expense) }
                                )
                            }
                        }
                    } else {
                        items(state.expenses) { expense ->
                            ExpenseRowNew(
                                expense = expense,
                                onDelete = { viewModel.deleteExpense(expense) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExpenseRowNew(
    expense: Expense,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(expense.title, style = MaterialTheme.typography.titleMedium)
                Text("₹${expense.amountPaise / 100.0}", style = MaterialTheme.typography.bodyLarge)
                Text("Category: ${expense.category}", style = MaterialTheme.typography.bodyMedium)
                if (expense.notes?.isNotBlank() == true) {
                    Text("Notes: ${expense.notes}", style = MaterialTheme.typography.bodySmall)
                }
                Text("Date: ${expense.date}", style = MaterialTheme.typography.labelSmall)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete Expense")
            }
        }
    }
}
