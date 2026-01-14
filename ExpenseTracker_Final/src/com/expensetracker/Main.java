package com.expensetracker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager expenseManager = new ExpenseManager();
        BudgetManager budgetManager = new BudgetManager();

        while (true) {
            System.out.println("\n--- Welcome to Expense Tracker ---");
            System.out.println("""
                \n1. Add Expense
                2. Remove Expense
                3. Monthly Report
                4. Month-to-Month Comparison
                5. Exit
                """);

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Month: ");
                        String month = sc.nextLine();

                        if (budgetManager.getMonthlyBudget(month) == 0) {
                            System.out.print("Enter Monthly Budget: ");
                            double budget = Double.parseDouble(sc.nextLine());
                            budgetManager.setMonthlyBudget(month, budget);
                        }

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        expenseManager.addExpense(
                                new Expense(month, category, amount));
                        System.out.println("Expense added successfully.");
                    }

                    case 2 -> {
                        System.out.print("Enter index to remove: ");
                        int idx = Integer.parseInt(sc.nextLine());
                        expenseManager.removeExpense(idx);
                        System.out.println("Expense removed.");
                    }

                    case 3 -> {
                        System.out.print("Enter Month: ");
                        String m = sc.nextLine();
                        ReportGenerator.monthlyReport(
                                expenseManager, budgetManager, m);
                    }

                    case 4 -> ReportGenerator.compareMonths(expenseManager);

                    case 5 -> {
                        System.out.println("Thank you!");
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}