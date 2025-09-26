package com.example.lab910

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class SavingsGoalsAdapter(
    private val goals: List<SavingsGoal>
) : RecyclerView.Adapter<SavingsGoalsAdapter.GoalViewHolder>() {

    class GoalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTextView: TextView = itemView.findViewById(R.id.goal_title_text_view)
        val targetTextView: TextView = itemView.findViewById(R.id.target_amount_text_view)
        val currentTextView: TextView = itemView.findViewById(R.id.current_amount_text_view)
        val remainingTextView: TextView = itemView.findViewById(R.id.remaining_amount_text_view)
        val progressTextView: TextView = itemView.findViewById(R.id.progress_text_view)
        val targetDateTextView: TextView = itemView.findViewById(R.id.target_date_text_view)
        val descriptionTextView: TextView = itemView.findViewById(R.id.description_text_view)
        val progressBar: ProgressBar = itemView.findViewById(R.id.goal_progress_bar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GoalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_savings_goal, parent, false)
        return GoalViewHolder(view)
    }

    override fun onBindViewHolder(holder: GoalViewHolder, position: Int) {
        val goal = goals[position]
        
        holder.titleTextView.text = goal.title
        holder.targetTextView.text = "Target: ${goal.getFormattedTarget()}"
        holder.currentTextView.text = "Saved: ${goal.getFormattedCurrent()}"
        holder.remainingTextView.text = "Remaining: ${goal.getFormattedRemaining()}"
        holder.progressTextView.text = goal.getFormattedProgress()
        holder.targetDateTextView.text = "Target Date: ${goal.targetDate}"
        holder.descriptionTextView.text = goal.description
        
        // Set progress bar
        val percentage = goal.getProgressPercentage().toInt()
        holder.progressBar.progress = percentage
        
        // Change colors based on progress
        val context = holder.itemView.context
        when {
            percentage >= 100 -> {
                holder.progressTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark))
                holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_green_dark)
            }
            percentage >= 75 -> {
                holder.progressTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_blue_dark))
                holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_blue_dark)
            }
            percentage >= 50 -> {
                holder.progressTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_orange_dark))
                holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_orange_dark)
            }
            else -> {
                holder.progressTextView.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
                holder.progressBar.progressTintList = ContextCompat.getColorStateList(context, android.R.color.holo_red_dark)
            }
        }
    }

    override fun getItemCount(): Int = goals.size
}
