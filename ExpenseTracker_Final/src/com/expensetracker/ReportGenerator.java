package com.expensetracker;

import java.util.Map;

public class ReportGenerator {

    public static void monthlyReport(
            ExpenseManager em,
            BudgetManager bm,
            String month) {

        double spent = em.calculateMonthlyTotal(month);
        double budget = bm.getMonthlyBudget(month);

        System.out.println("\n--- Monthly Report for " + month + " ---");

        em.getExpenses().stream()
                .filter(e -> e.getMonth().equalsIgnoreCase(month))
                .forEach(e -> System.out.println(
                        e.getCategory() + " : " + e.getAmount()));

        System.out.println("Total Spent: " + spent);
        System.out.println("Monthly Budget: " + budget);
        System.out.println("Remaining Balance: "
                + bm.getRemainingBalance(month, spent));

        if (bm.isThresholdExceeded(month, spent)) {
            System.out.println("⚠ ALERT: Budget threshold exceeded!");
        }
    }

    public static void compareMonths(ExpenseManager em) {
        System.out.println("\n--- Month-to-Month Comparison ---");
        for (Map.Entry<String, Double> e : em.monthTotals().entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}