package com.am.financeapp.manager

import com.am.financeapp.model.FinanceModel

class FinanceManager {

    // Last name "Migriauli" = 9 letters, Birth month August = 8 → 9 + 8 = 17%
    private val savingsPercent: Double = 17.0

    fun calculate(model: FinanceModel): FinanceResult {
        val totalExpenses = model.totalExpenses
        val netBalance = model.netBalance
        val totalSavings = netBalance * (savingsPercent / 100.0)
        val isOverBudget = model.isOverBudget

        return FinanceResult(
            salary = model.salary,
            rent = model.rent,
            food = model.food,
            totalExpenses = totalExpenses,
            netBalance = netBalance,
            savingsPercent = savingsPercent,
            totalSavings = totalSavings,
            isOverBudget = isOverBudget
        )
    }
}

data class FinanceResult(
    val salary: Double,
    val rent: Double,
    val food: Double,
    val totalExpenses: Double,
    val netBalance: Double,
    val savingsPercent: Double,
    val totalSavings: Double,
    val isOverBudget: Boolean
)
