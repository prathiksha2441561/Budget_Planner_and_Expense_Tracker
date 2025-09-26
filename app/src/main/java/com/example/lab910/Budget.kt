package com.example.lab910

import java.io.Serializable

data class Budget(
    val category: String,
    val monthlyLimit: Double,
    val currentSpent: Double = 0.0,
    val year: Int,
    val month: Int,
    val id: Long = System.currentTimeMillis()
) : Serializable {
    
    fun getRemainingBudget(): Double {
        return monthlyLimit - currentSpent
    }
    
    fun getSpentPercentage(): Double {
        return if (monthlyLimit > 0) (currentSpent / monthlyLimit) * 100 else 0.0
    }
    
    fun isOverBudget(): Boolean {
        return currentSpent > monthlyLimit
    }
    
    fun getFormattedLimit(): String {
        return String.format("$%.2f", monthlyLimit)
    }
    
    fun getFormattedSpent(): String {
        return String.format("$%.2f", currentSpent)
    }
    
    fun getFormattedRemaining(): String {
        return String.format("$%.2f", getRemainingBudget())
    }
    
    fun getFormattedPercentage(): String {
        return String.format("%.1f%%", getSpentPercentage())
    }
}

data class SavingsGoal(
    val title: String,
    val targetAmount: Double,
    val currentAmount: Double = 0.0,
    val targetDate: String,
    val description: String,
    val id: Long = System.currentTimeMillis()
) : Serializable {
    
    fun getProgressPercentage(): Double {
        return if (targetAmount > 0) (currentAmount / targetAmount) * 100 else 0.0
    }
    
    fun getRemainingAmount(): Double {
        return targetAmount - currentAmount
    }
    
    fun getFormattedTarget(): String {
        return String.format("$%.2f", targetAmount)
    }
    
    fun getFormattedCurrent(): String {
        return String.format("$%.2f", currentAmount)
    }
    
    fun getFormattedRemaining(): String {
        return String.format("$%.2f", getRemainingAmount())
    }
    
    fun getFormattedProgress(): String {
        return String.format("%.1f%%", getProgressPercentage())
    }
}
