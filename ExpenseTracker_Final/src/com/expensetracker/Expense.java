package com.expensetracker;

public class Expense {
    private String month;
    private String category;
    private double amount;

    public Expense(String month, String category, double amount) {
        this.month = month;
        this.category = category;
        this.amount = amount;
    }

    public String getMonth() {
        return month;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }
}