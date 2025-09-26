package com.example.lab910

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab910.R
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class SavingsGoalsFragment : Fragment() {

    private lateinit var goalsRecyclerView: RecyclerView
    private lateinit var addGoalButton: Button
    private lateinit var totalGoalsTextView: TextView
    private lateinit var totalSavedTextView: TextView
    private lateinit var goalsChart: PieChart
    private lateinit var adapter: SavingsGoalsAdapter

    private val goalsList = mutableListOf<SavingsGoal>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_savings_goals, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        goalsRecyclerView = view.findViewById(R.id.goals_recycler_view)
        addGoalButton = view.findViewById(R.id.add_goal_button)
        totalGoalsTextView = view.findViewById(R.id.total_goals_text_view)
        totalSavedTextView = view.findViewById(R.id.total_saved_text_view)
        goalsChart = view.findViewById(R.id.goals_chart)

        setupRecyclerView()
        setupClickListeners()
        loadSampleData()
        updateGoalsSummary()
        updateGoalsChart()
    }

    private fun setupRecyclerView() {
        goalsRecyclerView.layoutManager = LinearLayoutManager(context)
        adapter = SavingsGoalsAdapter(goalsList)
        goalsRecyclerView.adapter = adapter
    }

    private fun setupClickListeners() {
        addGoalButton.setOnClickListener {
            showAddGoalDialog()
        }
    }

    private fun loadSampleData() {
        val sampleGoals = listOf(
            SavingsGoal("Emergency Fund", 10000.0, 3500.0, "2024-12-31", "6 months of expenses"),
            SavingsGoal("Vacation Fund", 5000.0, 1200.0, "2024-06-30", "Europe trip"),
            SavingsGoal("New Car", 25000.0, 8000.0, "2025-03-31", "Down payment for new car"),
            SavingsGoal("Home Renovation", 15000.0, 500.0, "2024-08-31", "Kitchen remodel")
        )
        
        goalsList.clear()
        goalsList.addAll(sampleGoals)
        adapter.notifyDataSetChanged()
    }

    private fun updateGoalsSummary() {
        val totalTarget = goalsList.sumOf { it.targetAmount }
        val totalSaved = goalsList.sumOf { it.currentAmount }

        totalGoalsTextView.text = "Total Goals: $${String.format("%.2f", totalTarget)}"
        totalSavedTextView.text = "Total Saved: $${String.format("%.2f", totalSaved)}"
    }

    private fun updateGoalsChart() {
        val entries = mutableListOf<PieEntry>()
        
        goalsList.forEach { goal ->
            if (goal.currentAmount > 0) {
                entries.add(PieEntry(goal.currentAmount.toFloat(), goal.title))
            }
        }

        if (entries.isNotEmpty()) {
            val dataSet = PieDataSet(entries, "Savings Progress")
            dataSet.colors = listOf(
                resources.getColor(android.R.color.holo_blue_light, null),
                resources.getColor(android.R.color.holo_green_light, null),
                resources.getColor(android.R.color.holo_orange_light, null),
                resources.getColor(android.R.color.holo_red_light, null)
            )
            dataSet.valueTextSize = 12f
            dataSet.valueTextColor = android.graphics.Color.BLACK

            val data = PieData(dataSet)
            goalsChart.data = data
            goalsChart.description.isEnabled = false
            goalsChart.legend.isEnabled = true
            goalsChart.setDrawEntryLabels(false)
            goalsChart.invalidate()
        }
    }

    private fun showAddGoalDialog() {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_add_goal, null)
        val titleEditText = dialogView.findViewById<EditText>(R.id.title_edit_text)
        val targetAmountEditText = dialogView.findViewById<EditText>(R.id.target_amount_edit_text)
        val currentAmountEditText = dialogView.findViewById<EditText>(R.id.current_amount_edit_text)
        val targetDateEditText = dialogView.findViewById<EditText>(R.id.target_date_edit_text)
        val descriptionEditText = dialogView.findViewById<EditText>(R.id.description_edit_text)

        val dialog = android.app.AlertDialog.Builder(requireContext())
            .setTitle("Create Savings Goal")
            .setView(dialogView)
            .setPositiveButton("Create") { _, _ ->
                val title = titleEditText.text.toString()
                val targetAmount = targetAmountEditText.text.toString().toDoubleOrNull() ?: 0.0
                val currentAmount = currentAmountEditText.text.toString().toDoubleOrNull() ?: 0.0
                val targetDate = targetDateEditText.text.toString()
                val description = descriptionEditText.text.toString()
                
                if (title.isNotEmpty() && targetAmount > 0) {
                    val newGoal = SavingsGoal(title, targetAmount, currentAmount, targetDate, description)
                    goalsList.add(newGoal)
                    adapter.notifyItemInserted(goalsList.size - 1)
                    updateGoalsSummary()
                    updateGoalsChart()
                }
            }
            .setNegativeButton("Cancel", null)
            .create()

        dialog.show()
    }
}
