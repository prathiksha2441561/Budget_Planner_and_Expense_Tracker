package com.example.lab910

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.navigation.NavigationView
import com.example.lab910.DashboardFragment
import com.example.lab910.ViewExpensesFragment
import com.example.lab910.BudgetPlannerFragmentSimple
import com.example.lab910.SavingsGoalsFragmentSimple
import com.example.lab910.ReportsFragmentSimple
import com.example.lab910.Expense

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout

    private val startForResult = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
        if (result.resultCode == Activity.RESULT_OK) {
            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragment_container)
            if (currentFragment is ViewExpensesFragment) {
                // Get the data from the intent
                val title = result.data?.getStringExtra("title")
                val amount = result.data?.getDoubleExtra("amount", 0.0)
                val date = result.data?.getStringExtra("date")
                val category = result.data?.getStringExtra("category")
                val description = result.data?.getStringExtra("description")
                val paymentMethod = result.data?.getStringExtra("paymentMethod") ?: "Cash"
                val isRecurring = result.data?.getBooleanExtra("isRecurring", false) ?: false
                val recurringType = result.data?.getStringExtra("recurringType")

                if (title != null && amount != null && date != null && category != null && description != null) {
                    val newExpense = Expense(
                        title = title,
                        amount = amount,
                        date = date,
                        category = category,
                        description = description,
                        isRecurring = isRecurring,
                        recurringType = recurringType,
                        paymentMethod = paymentMethod
                    )
                    // Pass the new expense to the fragment
                    currentFragment.addExpense(newExpense)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navView: NavigationView = findViewById(R.id.nav_view)

        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        navView.setNavigationItemSelectedListener(this)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DashboardFragment())
                .commit()
            navView.setCheckedItem(R.id.nav_view_dashboard)
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        val addExpenseButton = findViewById<FloatingActionButton>(R.id.add_expense_button)
        addExpenseButton.setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java)
            startForResult.launch(intent)
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_view_dashboard -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, DashboardFragment())
                    .commit()
            }
            R.id.nav_view_expenses -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, ViewExpensesFragment())
                    .commit()
            }
            R.id.nav_budget_planner -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, BudgetPlannerFragmentSimple())
                    .commit()
            }
            R.id.nav_savings_goals -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, SavingsGoalsFragmentSimple())
                    .commit()
            }
            R.id.nav_reports -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, ReportsFragmentSimple())
                    .commit()
            }
        }
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}