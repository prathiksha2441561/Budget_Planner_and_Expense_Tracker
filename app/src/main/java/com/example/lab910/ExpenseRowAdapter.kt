package com.example.lab910
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lab910.R
import com.example.lab910.Expense
import java.text.NumberFormat
import java.util.*

class ExpenseRowAdapter(private val expenses: List<Expense>) :
    RecyclerView.Adapter<ExpenseRowAdapter.ExpenseViewHolder>() {

    class ExpenseViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleTextView: TextView = view.findViewById(R.id.row_title_text_view)
        val amountTextView: TextView = view.findViewById(R.id.row_amount_text_view)
        val dateTextView: TextView = view.findViewById(R.id.row_date_text_view)
        val categoryTextView: TextView = view.findViewById(R.id.row_category_text_view)
        val descriptionTextView: TextView = view.findViewById(R.id.row_description_text_view)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.expense_row_item, parent, false)
        return ExpenseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = expenses[position]
        holder.titleTextView.text = expense.title
        holder.amountTextView.text = NumberFormat.getCurrencyInstance(Locale.getDefault()).format(expense.amount)
        holder.dateTextView.text = expense.date
        holder.categoryTextView.text = expense.category
        holder.descriptionTextView.text = expense.description
    }

    override fun getItemCount() = expenses.size
}