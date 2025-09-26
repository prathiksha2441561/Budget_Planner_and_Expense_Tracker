package com.example.lab910

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BudgetPlannerFragmentSimple : Fragment() {

    private lateinit var budgetRecyclerView: RecyclerView
    private lateinit var addBudgetButton: Button
    private lateinit var totalBudgetTextView: TextView
    private lateinit var totalSpentTextView: TextView
    private lateinit var remainingBudgetTextView: TextView
    private lateinit var adapter: BudgetAdapter

    private val budgetsList = mutableListOf<Budget>()
    private val expensesList = mutableListOf<Expense>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_budget_planner_simple, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        budgetRecyclerView = view.findViewById(R.id.budget_recycler_view)
        addBudgetButton = view.findViewById(R.id.add_budget_button)
        totalBudgetTextView = view.findViewById(R.id.total_budget_text_view)
        totalSpentTextView = view.findViewById(R.id.total_spent_text_view)
        remainingBudgetTextView = view.findViewById(R.id.remaining_budget_text_view)

        setupRecyclerView()
        setupClickListeners()
        loadSampleData()
        updateBudgetSummary()
    }

    private fun setupRecyclerView() {
        budgetRecyclerView.layoutManager = LinearLayoutManager(context)
        adapter = BudgetAdapter(budgetsList, expensesList)
        budgetRecyclerView.adapter = adapter
    }

    private fun setupClickListeners() {
        addBudgetButton.setOnClickListener {
            showAddBudgetDialog()
        }
    }

    private fun loadSampleData() {
        // Sample budget data
        val sampleBudgets = listOf(
            Budget("Food & Dining", 500.0, 320.0, 2024, 1),
            Budget("Transportation", 300.0, 180.0, 2024, 1),
            Budget("Entertainment", 200.0, 150.0, 2024, 1),
            Budget("Bills & Utilities", 400.0, 400.0, 2024, 1),
            Budget("Shopping & Retail", 300.0, 450.0, 2024, 1) // Over budget example
        )
        
        budgetsList.clear()
        budgetsList.addAll(sampleBudgets)
        adapter.notifyDataSetChanged()
    }

    private fun updateBudgetSummary() {
        val totalBudget = budgetsList.sumOf { it.monthlyLimit }
        val totalSpent = budgetsList.sumOf { it.currentSpent }
        val remaining = totalBudget - totalSpent

        totalBudgetTextView.text = "Total Budget: $${String.format("%.2f", totalBudget)}"
        totalSpentTextView.text = "Total Spent: $${String.format("%.2f", totalSpent)}"
        remainingBudgetTextView.text = "Remaining: $${String.format("%.2f", remaining)}"
        
        // Change color based on remaining budget
        if (remaining < 0) {
            remainingBudgetTextView.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
        } else {
            remainingBudgetTextView.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
        }
    }

    private fun showAddBudgetDialog() {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_add_budget, null)
        val categorySpinner = dialogView.findViewById<Spinner>(R.id.category_spinner)
        val amountEditText = dialogView.findViewById<EditText>(R.id.amount_edit_text)

        // Setup category spinner
        val categories = resources.getStringArray(R.array.category_options)
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = spinnerAdapter

        val dialog = android.app.AlertDialog.Builder(requireContext())
            .setTitle("Add Budget Category")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val category = categorySpinner.selectedItem.toString()
                val amount = amountEditText.text.toString().toDoubleOrNull() ?: 0.0
                
                if (amount > 0) {
                    val newBudget = Budget(category, amount, 0.0, 2024, 1)
                    budgetsList.add(newBudget)
                    adapter.notifyDataSetChanged()
                    updateBudgetSummary()
                }
            }
            .setNegativeButton("Cancel", null)
            .create()

        dialog.show()
    }
}
