package com.example.lab910

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.lab910.Expense
import java.text.SimpleDateFormat
import java.util.*

class AddExpenseActivity : AppCompatActivity() {

    private lateinit var titleEditText: EditText
    private lateinit var amountEditText: EditText
    private lateinit var dateButton: Button
    private lateinit var categorySpinner: Spinner
    private lateinit var descriptionEditText: EditText
    private lateinit var paymentMethodSpinner: Spinner
    private lateinit var recurringCheckBox: CheckBox
    private lateinit var recurringTypeSpinner: Spinner
    private lateinit var addButton: Button
    private lateinit var cancelButton: Button

    private var selectedDate: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val toolbar: Toolbar = findViewById(R.id.add_expense_toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Add New Expense"

        titleEditText = findViewById(R.id.title_edit_text)
        amountEditText = findViewById(R.id.amount_edit_text)
        dateButton = findViewById(R.id.date_button)
        categorySpinner = findViewById(R.id.category_spinner)
        descriptionEditText = findViewById(R.id.description_edit_text)
        paymentMethodSpinner = findViewById(R.id.payment_method_spinner)
        recurringCheckBox = findViewById(R.id.recurring_checkbox)
        recurringTypeSpinner = findViewById(R.id.recurring_type_spinner)
        addButton = findViewById(R.id.add_button)
        cancelButton = findViewById(R.id.cancel_button)

        // Setup category spinner
        ArrayAdapter.createFromResource(this, R.array.category_options, android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            categorySpinner.adapter = adapter
        }

        // Setup payment method spinner
        ArrayAdapter.createFromResource(this, R.array.payment_methods, android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            paymentMethodSpinner.adapter = adapter
        }

        // Setup recurring type spinner
        ArrayAdapter.createFromResource(this, R.array.recurring_types, android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            recurringTypeSpinner.adapter = adapter
        }

        // Initially hide recurring type spinner
        recurringTypeSpinner.visibility = View.GONE

        // Setup recurring checkbox listener
        recurringCheckBox.setOnCheckedChangeListener { _, isChecked ->
            recurringTypeSpinner.visibility = if (isChecked) View.VISIBLE else View.GONE
        }

        dateButton.setOnClickListener { showDatePickerDialog() }

        addButton.setOnClickListener {
            saveExpense()
        }

        cancelButton.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedCalendar = Calendar.getInstance().apply {
                    set(selectedYear, selectedMonth, selectedDay)
                }
                val formattedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(selectedCalendar.time)

                selectedDate = selectedCalendar.timeInMillis
                dateButton.text = formattedDate
            },
            year,
            month,
            day
        )
        datePickerDialog.show()
    }

    private fun saveExpense() {
        val title = titleEditText.text.toString()
        val amountText = amountEditText.text.toString()
        val category = categorySpinner.selectedItem.toString()
        val description = descriptionEditText.text.toString()

        if (title.isEmpty()) {
            Toast.makeText(this, "Title cannot be empty.", Toast.LENGTH_SHORT).show()
            return
        }

        if (amountText.isEmpty()) {
            Toast.makeText(this, "Amount cannot be empty.", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = try {
            amountText.toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Please enter a valid amount.", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedDate == 0L) {
            Toast.makeText(this, "Please select a date.", Toast.LENGTH_SHORT).show()
            return
        }

        val resultIntent = Intent().apply {
            putExtra("title", title)
            putExtra("amount", amount)
            putExtra("date", SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(selectedDate)))
            putExtra("category", category)
            putExtra("description", description)
            putExtra("paymentMethod", paymentMethodSpinner.selectedItem.toString())
            putExtra("isRecurring", recurringCheckBox.isChecked)
            putExtra("recurringType", if (recurringCheckBox.isChecked) recurringTypeSpinner.selectedItem.toString() else null)
        }

        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }
}