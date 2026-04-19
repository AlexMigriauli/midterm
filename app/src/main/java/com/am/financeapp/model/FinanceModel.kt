package com.am.financeapp.model

data class FinanceModel(
    val salary: Double,
    val rent: Double,
    val food: Double
) {
    val totalExpenses: Double get() = rent + food
    val netBalance: Double get() = salary - totalExpenses
    val isOverBudget: Boolean get() = totalExpenses > salary
}
