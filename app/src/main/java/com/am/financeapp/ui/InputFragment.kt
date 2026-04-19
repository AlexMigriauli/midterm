package com.am.financeapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.am.financeapp.R
import com.am.financeapp.manager.FinanceManager
import com.am.financeapp.model.FinanceModel

class InputFragment : Fragment() {

    private lateinit var etSalary: EditText
    private lateinit var etRent: EditText
    private lateinit var etFood: EditText
    private lateinit var btnCalculate: Button

    private val financeManager = FinanceManager()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.am_fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etSalary = view.findViewById(R.id.am_edit_salary)
        etRent = view.findViewById(R.id.am_edit_rent)
        etFood = view.findViewById(R.id.am_edit_food)
        btnCalculate = view.findViewById(R.id.am_btn_calculate)

        btnCalculate.setOnClickListener {
            handleCalculate()
        }
    }

    private fun handleCalculate() {
        val salaryStr = etSalary.text.toString().trim()
        val rentStr = etRent.text.toString().trim()
        val foodStr = etFood.text.toString().trim()

        if (salaryStr.isEmpty() || rentStr.isEmpty() || foodStr.isEmpty()) {
            Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val salary = salaryStr.toDoubleOrNull()
        val rent = rentStr.toDoubleOrNull()
        val food = foodStr.toDoubleOrNull()

        if (salary == null || rent == null || food == null) {
            Toast.makeText(requireContext(), "Please enter valid numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val model = FinanceModel(salary = salary, rent = rent, food = food)
        val result = financeManager.calculate(model)

        val bundle = Bundle().apply {
            putDouble("am_salary", result.salary)
            putDouble("am_rent", result.rent)
            putDouble("am_food", result.food)
            putDouble("am_total_expenses", result.totalExpenses)
            putDouble("am_net_balance", result.netBalance)
            putDouble("am_savings_percent", result.savingsPercent)
            putDouble("am_total_savings", result.totalSavings)
            putBoolean("am_is_over_budget", result.isOverBudget)
        }

        val resultFragment = ResultFragment().apply {
            arguments = bundle
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.am_fragment_container, resultFragment)
            .addToBackStack(null)
            .commit()
    }
}
