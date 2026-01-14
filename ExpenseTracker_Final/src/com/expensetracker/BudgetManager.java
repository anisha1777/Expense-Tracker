package com.expensetracker;

import java.util.HashMap;
import java.util.Map;

public class BudgetManager {
    private Map<String, Double> monthlyBudgets = new HashMap<>();
    private double alertThreshold = 80.0;

    public void setMonthlyBudget(String month, double budget) {
        monthlyBudgets.put(month, budget);
    }

    public double getMonthlyBudget(String month) {
        return monthlyBudgets.getOrDefault(month, 0.0);
    }

    public double getRemainingBalance(String month, double spent) {
        return getMonthlyBudget(month) - spent;
    }

    public boolean isThresholdExceeded(String month, double spent) {
        double budget = getMonthlyBudget(month);
        if (budget == 0) return false;
        return (spent / budget) * 100 >= alertThreshold;
    }
}