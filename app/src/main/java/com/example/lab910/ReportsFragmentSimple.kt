package com.example.lab910

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ReportsFragmentSimple : Fragment() {

    private lateinit var totalSpentTextView: TextView
    private lateinit var averageSpentTextView: TextView
    private lateinit var topCategoryTextView: TextView
    private lateinit var monthlyBudgetTextView: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reports_simple, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        totalSpentTextView = view.findViewById(R.id.total_spent_text_view)
        averageSpentTextView = view.findViewById(R.id.average_spent_text_view)
        topCategoryTextView = view.findViewById(R.id.top_category_text_view)
        monthlyBudgetTextView = view.findViewById(R.id.monthly_budget_text_view)

        updateReports()
    }

    private fun updateReports() {
        // Sample data for demonstration
        val totalSpent = 7500.0
        val averageSpent = 1250.0
        val topCategory = "Food & Dining"

        // Update text views
        totalSpentTextView.text = "Total Spent: $${String.format("%.2f", totalSpent)}"
        averageSpentTextView.text = "Average Monthly: $${String.format("%.2f", averageSpent)}"
        topCategoryTextView.text = "Top Category: $topCategory"
        monthlyBudgetTextView.text = "Monthly Budget: $2,000.00"
    }
}
