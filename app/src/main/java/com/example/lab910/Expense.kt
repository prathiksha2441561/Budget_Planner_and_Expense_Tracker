package com.example.lab910

import java.io.Serializable
import java.text.SimpleDateFormat
import java.util.*

data class Expense(
    val title: String,
    val amount: Double,
    val date: String,
    val category: String,
    val description: String,
    val isRecurring: Boolean = false,
    val recurringType: String? = null, // "weekly", "monthly", "yearly"
    val budgetCategory: String = category,
    val paymentMethod: String = "Cash", // "Cash", "Credit Card", "Debit Card", "Bank Transfer"
    val id: Long = System.currentTimeMillis()
) : Serializable {
    
    fun getFormattedDate(): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            val date = inputFormat.parse(this.date)
            outputFormat.format(date ?: Date())
        } catch (e: Exception) {
            this.date
        }
    }
    
    fun getFormattedAmount(): String {
        return String.format("$%.2f", amount)
    }
}