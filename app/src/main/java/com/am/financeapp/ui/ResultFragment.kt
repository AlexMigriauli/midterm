package com.am.financeapp.ui

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.am.financeapp.R

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.am_fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvIdentity: TextView = view.findViewById(R.id.am_tv_identity)
        val tvSalary: TextView = view.findViewById(R.id.am_tv_salary)
        val tvRent: TextView = view.findViewById(R.id.am_tv_rent)
        val tvFood: TextView = view.findViewById(R.id.am_tv_food)
        val tvTotalExpenses: TextView = view.findViewById(R.id.am_tv_total_expenses)
        val tvNetBalance: TextView = view.findViewById(R.id.am_tv_net_balance)
        val tvSavingsPercent: TextView = view.findViewById(R.id.am_tv_savings_percent)
        val tvTotalSavings: TextView = view.findViewById(R.id.am_tv_total_savings)
        val tvStatus: TextView = view.findViewById(R.id.am_tv_status)
        val btnBack: Button = view.findViewById(R.id.am_btn_back)

        // Set identity programmatically (not hardcoded in XML)
        val fullName = "Alex Migriauli"
        val yearOfBirth = 2004
        tvIdentity.text = "$fullName · Born $yearOfBirth"

        val args = arguments ?: return

        val salary = args.getDouble("am_salary")
        val rent = args.getDouble("am_rent")
        val food = args.getDouble("am_food")
        val totalExpenses = args.getDouble("am_total_expenses")
        val netBalance = args.getDouble("am_net_balance")
        val savingsPercent = args.getDouble("am_savings_percent")
        val totalSavings = args.getDouble("am_total_savings")
        val isOverBudget = args.getBoolean("am_is_over_budget")

        tvSalary.text = "Salary: $%.2f".format(salary)
        tvRent.text = "Rent: $%.2f".format(rent)
        tvFood.text = "Food: $%.2f".format(food)
        tvTotalExpenses.text = "Total Expenses: $%.2f".format(totalExpenses)
        tvNetBalance.text = "Net Balance: $%.2f".format(netBalance)
        tvSavingsPercent.text = "Savings Rate: %.0f%%".format(savingsPercent)
        tvTotalSavings.text = "Total Savings: $%.2f".format(totalSavings)

        if (isOverBudget) {
            tvStatus.text = "⚠ Expenses exceed salary!"
            tvStatus.setTextColor(Color.RED)
            tvTotalExpenses.setTextColor(Color.RED)
            tvNetBalance.setTextColor(Color.RED)
            tvTotalSavings.setTextColor(Color.RED)
        } else {
            tvStatus.text = "✓ Budget is healthy"
            tvStatus.setTextColor(Color.parseColor("#2E7D32"))
            tvTotalExpenses.setTextColor(Color.parseColor("#2E7D32"))
            tvNetBalance.setTextColor(Color.parseColor("#2E7D32"))
            tvTotalSavings.setTextColor(Color.parseColor("#2E7D32"))
        }

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
