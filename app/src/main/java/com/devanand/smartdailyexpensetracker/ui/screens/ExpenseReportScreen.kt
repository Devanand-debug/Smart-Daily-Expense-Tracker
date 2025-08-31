package com.devanand.smartdailyexpensetracker.ui.screens

import android.content.Context
import android.graphics.pdf.PdfDocument
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.devanand.smartdailyexpensetracker.ui.viewmodel.ExpenseReportViewModel
import android.os.Build
import android.os.Environment
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ExpenseReportScreen(
    viewModel: ExpenseReportViewModel = hiltViewModel()
) {
    val uiState by viewModel.state.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Expense Reports (Last 7 Days)", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        // Daily totals chart
        Text("Daily Totals", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        DailyTotalsChart(uiState.dailyTotals)

        Spacer(Modifier.height(24.dp))

        // Category totals
        Text("Category Totals", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        uiState.categoryTotals.forEach { (category, amount) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(category)
                Text("₹$amount")
            }
        }

        Spacer(Modifier.height(24.dp))

        // Export mock buttons
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                exportPdf(context, uiState.dailyTotals)
            }) { Text("Export PDF") }
            Button(onClick = { /* TODO: CSV Export */ }) { Text("Export CSV") }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun exportPdf(context: Context, dailyTotals: Map<LocalDate, Long>) {

    val pdfDocument = PdfDocument()
    val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
    val page = pdfDocument.startPage(pageInfo)
    val canvas = page.canvas
    /*val paint = android.graphics.Paint()
    var y = 40
    var downloadsFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)

    paint.textSize = 12f
    paint.isFakeBoldText = true
    canvas.drawText("Expense Report", 40f, y.toFloat(), paint)
    paint.isFakeBoldText = false
    y += 30

    val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
    dailyTotals.forEach { expense ->
        val text = "${expense.title} | ₹${expense.amountPaise / 100.0} | ${expense.category} | ${expense.timestamp.format(dateFormatter)}"
        canvas.drawText(text, 40f, y.toFloat(), paint)
        y += 20
        if (y > 800) { // simple page break
            document.finishPage(page)
            val newPage = document.startPage(pageInfo)
            y = 40
        }
    }

    document.finishPage(page)

    val downloadsFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
    val reportFolder = File(downloadsFolder, "ExpenseReport")
    if (!reportFolder.exists()) reportFolder.mkdirs()

    val file = File(reportFolder, "ExpenseReport_${System.currentTimeMillis()}.pdf")

    try {
        val fos = FileOutputStream(file)
        document.writeTo(fos)
        document.close()
        fos.close()
        Log.d("ExpensePDF", "PDF saved to: ${file.absolutePath}")
    } catch (e: IOException) {
        e.printStackTrace()
        Log.e("ExpensePDF", "Error saving PDF: ${e.localizedMessage}")
    }*/

    //===============================================

    val paint = android.graphics.Paint().apply { textSize = 16f }
    var y = 50f

    canvas.drawText("Daily Totals Report", 40f, y, paint)
    y += 40f

    dailyTotals.forEach { (date, amount) ->
        canvas.drawText("${date.dayOfWeek.name.take(3)} : ₹${amount / 100.0}", 40f, y, paint)
        y += 30f
    }

    pdfDocument.finishPage(page)

    val downloadsFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
    val reportFolder = File(downloadsFolder, "ExpenseReport")
    if (!reportFolder.exists()) reportFolder.mkdirs()

    val file = File(reportFolder, "ExpenseReport_${System.currentTimeMillis()}.pdf")

    try {
        val fos = FileOutputStream(file)
        pdfDocument.writeTo(fos)
        pdfDocument.close()
        fos.close()
        Toast.makeText(context, "PDF saved successfully", Toast.LENGTH_LONG).show()
        Log.e("ExpensePDF", "PDF saved to: ${file.absolutePath}")
    } catch (e: IOException) {
        e.printStackTrace()
        Log.e("ExpensePDF", "Error saving PDF: ${e.localizedMessage}")
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DailyTotalsChart(dailyTotals: Map<LocalDate, Long>) {
    val maxAmount = (dailyTotals.values.maxOrNull() ?: 1).toFloat()
    val barColors = listOf(Color(0xFF4CAF50), Color(0xFF2196F3), Color(0xFFFF9800))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        dailyTotals.entries.forEachIndexed { index, entry ->
            val fraction = entry.value / maxAmount
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(180.dp * fraction)
                        .background(barColors[index % barColors.size])
                )
                Spacer(Modifier.height(4.dp))
                Text(entry.key.dayOfWeek.name.take(3))
            }
        }
    }
}
