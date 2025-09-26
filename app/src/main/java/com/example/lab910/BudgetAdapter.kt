package com.example.lab910

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class BudgetAdapter(
    private val budgets: List<Budget>,
    private val expenses: List<Expense>
) : RecyclerView.Adapter<BudgetAdapter.BudgetViewHolder>() {

    class BudgetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val categoryTextView: TextView = itemView.findViewById(R.id.category_text_view)
        val budgetLimitTextView: TextView = itemView.findViewById(R.id.budget_limit_text_view)
        val spentTextView: TextView = itemView.findViewById(R.id.spent_text_view)
        val remainingTextView: TextView = itemView.findViewById(R.id.remaining_text_view)
        val percentageTextView: TextView = itemView.findViewById(R.id.percentage_text_view)
        val progressBar: ProgressBar = itemView.findViewById(R.id.budget_progress_bar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BudgetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_budget, parent, false)
        return BudgetViewHolder(view)
    }

    override fun onBindViewHolder(holder: BudgetViewHolder, position: Int) {
        val budget = budgets[position]
        
        holder.categoryTextView.text = budget.category
        holder.budgetLimitTextView.text = budget.getFormattedLimit()
        holder.spentTextView.text = budget.getFormattedSpent()
        holder.remainingTextView.text = budget.getFormattedRemaining()
        holder.percentageTextView.text = budget.getFormattedPercentage()
        
        // Set progress bar
        val percentage = budget.getSpentPercentage().toInt()
        holder.progressBar.progress = percentage
        
        // Change colors based on budget status
        val context = holder.itemView.context
        if (budget.isOverBudget()) {
            holder.remainingTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
            holder.percentageTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
            holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_red_dark)
        } else if (percentage > 80) {
            holder.remainingTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_orange_dark))
            holder.percentageTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_orange_dark))
            holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_orange_dark)
        } else {
            holder.remainingTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark))
            holder.percentageTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark))
            holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_green_dark)
        }
    }

    override fun getItemCount(): Int = budgets.size
}
