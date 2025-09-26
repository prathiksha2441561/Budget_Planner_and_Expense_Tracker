package com.example.lab910

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab910.ExpenseRowAdapter
import com.example.lab910.R
import com.example.lab910.Expense
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ViewExpensesFragment : Fragment() {

    private lateinit var expensesRecyclerView: RecyclerView
    private lateinit var emptyStateTextView: TextView
    private lateinit var adapter: ExpenseRowAdapter
    private lateinit var sharedPreferences: SharedPreferences

    // In-memory list to store expenses.
    private val expensesList = mutableListOf<Expense>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view_expenses, container, false)
        expensesRecyclerView = view.findViewById(R.id.expenses_recycler_view)
        emptyStateTextView = view.findViewById(R.id.empty_state_text_view)

        // Initialize SharedPreferences
        sharedPreferences = requireContext().getSharedPreferences("expenses", Context.MODE_PRIVATE)
        
        // Load saved expenses
        loadExpenses()

        expensesRecyclerView.layoutManager = LinearLayoutManager(context)
        adapter = ExpenseRowAdapter(expensesList)
        expensesRecyclerView.adapter = adapter

        updateEmptyState()

        return view
    }

    // Method to add a new expense and update the UI
    fun addExpense(expense: Expense) {
        expensesList.add(expense)
        adapter.notifyItemInserted(expensesList.size - 1)
        saveExpenses() // Save to persistent storage
        updateEmptyState()
    }

    private fun loadExpenses() {
        val expensesJson = sharedPreferences.getString("expenses_list", null)
        if (expensesJson != null) {
            val gson = Gson()
            val type = object : TypeToken<List<Expense>>() {}.type
            val savedExpenses: List<Expense> = gson.fromJson(expensesJson, type)
            expensesList.clear()
            expensesList.addAll(savedExpenses)
        }
    }

    private fun saveExpenses() {
        val gson = Gson()
        val expensesJson = gson.toJson(expensesList)
        sharedPreferences.edit().putString("expenses_list", expensesJson).apply()
    }

    private fun updateEmptyState() {
        if (expensesList.isEmpty()) {
            emptyStateTextView.visibility = View.VISIBLE
        } else {
            emptyStateTextView.visibility = View.GONE
        }
    }
}