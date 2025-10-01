package com.example.assignment1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    // EditText fields for user input
    private lateinit var etLoanAmount: EditText
    private lateinit var etInterestRate: EditText
    private lateinit var etLoanTenure: EditText
    private lateinit var etMonthlyIncome: EditText
    private lateinit var etExpense: EditText

    // TextViews to display results and lists
    private lateinit var tvMonthlyEmi: TextView
    private lateinit var tvYourSavings: TextView
    private lateinit var tvExpenseList: TextView

    // Buttons to trigger calculations and actions
    private lateinit var btnCalculateEmi: Button
    private lateinit var btnCalculateSavings: Button
    private lateinit var btnAddExpense: ImageButton
    private lateinit var btnRemoveLastExpense: ImageButton
    private lateinit var btnClear: Button

    // List to hold monthly expenses
    private val expenses = mutableListOf<Double>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components
        etLoanAmount = findViewById(R.id.etLoanAmount)
        etInterestRate = findViewById(R.id.etInterestRate)
        etLoanTenure = findViewById(R.id.etLoanTenure)
        etMonthlyIncome = findViewById(R.id.etMonthlyIncome)
        etExpense = findViewById(R.id.etExpense)
        tvMonthlyEmi = findViewById(R.id.tvMonthlyEmi)
        tvYourSavings = findViewById(R.id.tvYourSavings)
        tvExpenseList = findViewById(R.id.tvExpenseList)
        btnCalculateEmi = findViewById(R.id.btnCalculateEmi)
        btnCalculateSavings = findViewById(R.id.btnCalculateSavings)
        btnAddExpense = findViewById(R.id.btnAddExpense)
        btnRemoveLastExpense = findViewById(R.id.btnRemoveLastExpense)
        btnClear = findViewById(R.id.btnClear)

        // Set click listeners
        btnCalculateEmi.setOnClickListener { calculateEmi() }
        btnAddExpense.setOnClickListener { addExpense() }
        btnRemoveLastExpense.setOnClickListener { removeLastExpense() }
        btnCalculateSavings.setOnClickListener { calculateSavings() }
        btnClear.setOnClickListener { clearFields() }
    }

    /**
     * Calculates the monthly EMI based on user input.
     */
    private fun calculateEmi() {
        val loanAmountStr = etLoanAmount.text.toString()
        val interestRateStr = etInterestRate.text.toString()
        val loanTenureStr = etLoanTenure.text.toString()

        if (loanAmountStr.isNotEmpty() && interestRateStr.isNotEmpty() && loanTenureStr.isNotEmpty()) {
            val loanAmount = loanAmountStr.toDouble()
            val interestRate = interestRateStr.toDouble()
            val loanTenureYears = loanTenureStr.toInt()

            val monthlyInterestRate = interestRate / 12 / 100
            val loanTenureMonths = loanTenureYears * 12

            val emi = loanAmount * monthlyInterestRate * (1 + monthlyInterestRate).pow(loanTenureMonths) / ((1 + monthlyInterestRate).pow(loanTenureMonths) - 1)

            tvMonthlyEmi.text = "Monthly EMI: %.2f".format(emi)
        } else {
            Toast.makeText(this, "Please fill all EMI fields", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Adds an expense to the expenses list and updates the UI.
     */
    private fun addExpense() {
        val expenseStr = etExpense.text.toString()
        if (expenseStr.isNotEmpty()) {
            expenses.add(expenseStr.toDouble())
            updateExpenseListTextView()
            etExpense.text.clear()
        } else {
            Toast.makeText(this, "Please enter an expense amount", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Removes the last expense from the expenses list and updates the UI.
     */
    private fun removeLastExpense() {
        if (expenses.isNotEmpty()) {
            expenses.removeAt(expenses.size - 1)
            updateExpenseListTextView()
        } else {
            Toast.makeText(this, "No expenses to remove", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Updates the TextView that displays the list of expenses.
     */
    private fun updateExpenseListTextView() {
        val expenseListString = expenses.joinToString(separator = "\n") { "- $%.2f".format(it) }
        tvExpenseList.text = expenseListString
    }

    /**
     * Calculates the user'''s monthly savings.
     */
    private fun calculateSavings() {
        val monthlyIncomeStr = etMonthlyIncome.text.toString()

        if (etExpense.text.isNotEmpty()) {
            Toast.makeText(this, "Please click 'Add' to include the current expense in the calculation.", Toast.LENGTH_LONG).show()
            return
        }

        if (monthlyIncomeStr.isNotEmpty()) {
            val monthlyIncome = monthlyIncomeStr.toDouble()
            val totalExpenses = expenses.sum()
            val monthlyEmiStr = tvMonthlyEmi.text.toString()
            val savings: Double

            if (monthlyEmiStr == getString(R.string.monthly_emi)) {
                // EMI not calculated
                savings = monthlyIncome - totalExpenses
                Toast.makeText(this, "Warning: EMI not calculated. Savings are based on income and expenses only.", Toast.LENGTH_LONG).show()
            } else {
                // EMI is calculated
                val monthlyEmi = monthlyEmiStr.replace("Monthly EMI: ", "").toDouble()
                savings = monthlyIncome - (totalExpenses + monthlyEmi)
            }

            // Update UI
            if (savings >= 0) {
                tvYourSavings.text = "Your Savings: %.2f".format(savings)
                tvYourSavings.setTextColor(ContextCompat.getColor(this, R.color.black))
            } else {
                tvYourSavings.text = "Your Deficit: %.2f".format(savings)
                tvYourSavings.setTextColor(ContextCompat.getColor(this, R.color.red))
            }
        } else {
            Toast.makeText(this, "Please fill income first", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Clears all input fields and resets the results.
     */
    private fun clearFields() {
        etLoanAmount.text.clear()
        etInterestRate.text.clear()
        etLoanTenure.text.clear()
        etMonthlyIncome.text.clear()
        etExpense.text.clear()
        tvMonthlyEmi.text = getString(R.string.monthly_emi)
        tvYourSavings.text = getString(R.string.your_savings)
        tvYourSavings.setTextColor(ContextCompat.getColor(this, R.color.black))
        expenses.clear()
        updateExpenseListTextView()
    }
}
