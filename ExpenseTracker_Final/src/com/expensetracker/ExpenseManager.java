package com.expensetracker;

import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void removeExpense(int index) {
        if (index < 0 || index >= expenses.size()) {
            throw new IndexOutOfBoundsException("Invalid expense index");
        }
        expenses.remove(index);
    }

    public double calculateMonthlyTotal(String month) {
        return expenses.stream()
                .filter(e -> e.getMonth().equalsIgnoreCase(month))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public Map<String, Double> monthTotals() {
        Map<String, Double> map = new HashMap<>();
        for (Expense e : expenses) {
            map.put(e.getMonth(),
                    map.getOrDefault(e.getMonth(), 0.0) + e.getAmount());
        }
        return map;
    }

    public List<Expense> getExpenses() {
        return expenses;
    }
}