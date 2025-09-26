package com.example.lab910

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.lab910.R
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class DashboardFragment : Fragment() {

    private lateinit var completedCountTextView: TextView
    private lateinit var pendingCountTextView: TextView
    private lateinit var pieChart: PieChart

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)
        completedCountTextView = view.findViewById(R.id.completed_count_text_view)
        pendingCountTextView = view.findViewById(R.id.pending_count_text_view)
        pieChart = view.findViewById(R.id.pie_chart)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Use hardcoded values since updates are not needed
        updateDashboard()
    }

    private fun updateDashboard() {
        val totalExpenses = 1250.50
        val monthlyBudget = 2000.00
        val remainingBudget = monthlyBudget - totalExpenses
        val budgetPercentage = (totalExpenses / monthlyBudget) * 100

        completedCountTextView.text = "Total Expenses: $${String.format("%.2f", totalExpenses)}"
        pendingCountTextView.text = "Remaining Budget: $${String.format("%.2f", remainingBudget)}"
        
        // Add budget status indicator
        if (remainingBudget < 0) {
            pendingCountTextView.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
        } else if (budgetPercentage > 80) {
            pendingCountTextView.setTextColor(resources.getColor(android.R.color.holo_orange_dark, null))
        } else {
            pendingCountTextView.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
        }

        updatePieChart(totalExpenses.toFloat(), remainingBudget.toFloat())
    }

    private fun updatePieChart(totalExpenses: Float, remainingBudget: Float) {
        val entries = ArrayList<PieEntry>()
        entries.add(PieEntry(totalExpenses, "Spent"))
        entries.add(PieEntry(remainingBudget, "Remaining"))

        val dataSet = PieDataSet(entries, "")
        dataSet.colors = listOf(
            android.graphics.Color.RED,
            android.graphics.Color.GREEN
        )
        dataSet.valueTextSize = 12f
        dataSet.valueTextColor = android.graphics.Color.BLACK

        val data = PieData(dataSet)
        pieChart.data = data
        pieChart.description.isEnabled = false
        pieChart.legend.isEnabled = false
        pieChart.setDrawEntryLabels(false)
        pieChart.setEntryLabelTextSize(12f)
        pieChart.invalidate()
    }
}