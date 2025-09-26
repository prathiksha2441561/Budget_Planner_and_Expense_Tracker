package com.example.lab910

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.lab910.R
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.ValueFormatter

class ReportsFragment : Fragment() {

    private lateinit var monthlySpendingChart: BarChart
    private lateinit var categoryBreakdownChart: PieChart
    private lateinit var spendingTrendChart: LineChart
    private lateinit var totalSpentTextView: TextView
    private lateinit var averageSpentTextView: TextView
    private lateinit var topCategoryTextView: TextView
    private lateinit var monthlyBudgetTextView: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reports, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        monthlySpendingChart = view.findViewById(R.id.monthly_spending_chart)
        categoryBreakdownChart = view.findViewById(R.id.category_breakdown_chart)
        spendingTrendChart = view.findViewById(R.id.spending_trend_chart)
        totalSpentTextView = view.findViewById(R.id.total_spent_text_view)
        averageSpentTextView = view.findViewById(R.id.average_spent_text_view)
        topCategoryTextView = view.findViewById(R.id.top_category_text_view)
        monthlyBudgetTextView = view.findViewById(R.id.monthly_budget_text_view)

        loadSampleData()
        updateReports()
    }

    private fun loadSampleData() {
        // This would typically load from a database
        // For now, we'll use sample data
    }

    private fun updateReports() {
        // Sample data for demonstration
        val monthlyData = mapOf(
            "Jan" to 1200.0,
            "Feb" to 1350.0,
            "Mar" to 1100.0,
            "Apr" to 1450.0,
            "May" to 1300.0,
            "Jun" to 1250.0
        )

        val categoryData = mapOf(
            "Food & Dining" to 450.0,
            "Transportation" to 300.0,
            "Entertainment" to 200.0,
            "Bills & Utilities" to 400.0,
            "Shopping" to 350.0,
            "Other" to 150.0
        )

        val totalSpent = categoryData.values.sum()
        val averageSpent = totalSpent / monthlyData.size
        val topCategory = categoryData.maxByOrNull { it.value }?.key ?: "N/A"

        // Update text views
        totalSpentTextView.text = "Total Spent: $${String.format("%.2f", totalSpent)}"
        averageSpentTextView.text = "Average Monthly: $${String.format("%.2f", averageSpent)}"
        topCategoryTextView.text = "Top Category: $topCategory"
        monthlyBudgetTextView.text = "Monthly Budget: $2,000.00"

        // Update charts
        updateMonthlySpendingChart(monthlyData)
        updateCategoryBreakdownChart(categoryData)
        updateSpendingTrendChart(monthlyData)
    }

    private fun updateMonthlySpendingChart(data: Map<String, Double>) {
        val entries = mutableListOf<BarEntry>()
        val labels = mutableListOf<String>()

        data.entries.forEachIndexed { index, entry ->
            entries.add(BarEntry(index.toFloat(), entry.value.toFloat()))
            labels.add(entry.key)
        }

        val dataSet = BarDataSet(entries, "Monthly Spending")
        dataSet.color = resources.getColor(android.R.color.holo_blue_light, null)

        val barData = BarData(dataSet)
        monthlySpendingChart.data = barData
        monthlySpendingChart.description.isEnabled = false
        monthlySpendingChart.legend.isEnabled = false
        monthlySpendingChart.setFitBars(true)
        monthlySpendingChart.invalidate()
    }

    private fun updateCategoryBreakdownChart(data: Map<String, Double>) {
        val entries = mutableListOf<PieEntry>()
        
        data.forEach { (category, amount) ->
            entries.add(PieEntry(amount.toFloat(), category))
        }

        val dataSet = PieDataSet(entries, "Spending by Category")
        dataSet.colors = listOf(
            resources.getColor(android.R.color.holo_blue_light, null),
            resources.getColor(android.R.color.holo_green_light, null),
            resources.getColor(android.R.color.holo_orange_light, null),
            resources.getColor(android.R.color.holo_red_light, null),
            resources.getColor(android.R.color.holo_purple, null),
            resources.getColor(android.R.color.holo_blue_bright, null)
        )
        dataSet.valueTextSize = 12f
        dataSet.valueTextColor = android.graphics.Color.BLACK

        val pieData = PieData(dataSet)
        categoryBreakdownChart.data = pieData
        categoryBreakdownChart.description.isEnabled = false
        categoryBreakdownChart.legend.isEnabled = true
        categoryBreakdownChart.setDrawEntryLabels(false)
        categoryBreakdownChart.invalidate()
    }

    private fun updateSpendingTrendChart(data: Map<String, Double>) {
        val entries = mutableListOf<Entry>()
        
        data.entries.forEachIndexed { index, entry ->
            entries.add(Entry(index.toFloat(), entry.value.toFloat()))
        }

        val dataSet = LineDataSet(entries, "Spending Trend")
        dataSet.color = resources.getColor(android.R.color.holo_green_dark, null)
        dataSet.setCircleColor(resources.getColor(android.R.color.holo_green_dark, null))
        dataSet.lineWidth = 3f
        dataSet.circleRadius = 5f
        dataSet.setDrawValues(false)

        val lineData = LineData(dataSet)
        spendingTrendChart.data = lineData
        spendingTrendChart.description.isEnabled = false
        spendingTrendChart.legend.isEnabled = false
        spendingTrendChart.setDrawGridBackground(false)
        spendingTrendChart.invalidate()
    }
}
