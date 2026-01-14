
# 📊 Java Expense Tracker Application

## 📌 Project Overview
The **Java Expense Tracker** is a console-based application developed using **Object-Oriented Programming (OOP)** principles.
It helps users manage **monthly budgets**, track **categorized expenses**, monitor **remaining balances**, receive **threshold alerts**, and perform **month-to-month expense comparisons**.

---

## 🎯 Features

### ✅ Monthly Budget Management
- Set a **monthly budget** per month
- Budget is asked **only once per month**
- Supports different budgets for different months

### ✅ Categorized Expense Tracking
- Add expenses with:
  - Month
  - Category
  - Amount

### ✅ Remaining Balance Calculation
- Automatically calculates:
  Remaining Balance = Monthly Budget − Total Expenses

### ✅ Threshold Alerts
- Default threshold: **80% of monthly budget**
- Displays warning when crossed

### ✅ Monthly Reports
- Category-wise expenses
- Total spent
- Monthly budget
- Remaining balance
- Threshold alert

### ✅ Month-to-Month Comparison
- Compares total expenses across months

### ✅ Exception Handling
- Handles invalid input
- Prevents application crashes

---

## 🏗️ Project Structure

```
ExpenseTracker_Final/
 └─ src/
    └─ com/
       └─ expensetracker/
          ├─ Expense.java
          ├─ BudgetManager.java
          ├─ ExpenseManager.java
          ├─ ReportGenerator.java
          └─ Main.java
```

---

## 🧠 Class Description

### Expense
Stores month, category, and amount.

### BudgetManager
Manages monthly budgets, remaining balance, and threshold alerts.

### ExpenseManager
Handles expense storage and monthly calculations.

### ReportGenerator
Generates reports and month comparisons.

### Main
Menu-driven application flow.

---

## ▶ How to Compile and Run

### Prerequisites
- Java JDK 17

### Commands
```bash
javac --release 17 com/expensetracker/*.java
java com.expensetracker.Main
```

---

## 🧪 Sample Menu
```
1. Add Expense
2. Remove Expense
3. Monthly Report
4. Month-to-Month Comparison
5. Exit
```

---

## 🛠 Technologies Used
- Java 17
- OOP Concepts
- Java Collections
- Exception Handling

---

## 🎓 Academic Use
- Java Mini Project
- Lab Submission
- Resume Project
- Viva Examination

---

## 🚀 Future Enhancements
- File persistence
- JavaFX GUI
- Charts and graphs
- Maven structure
- Unit testing

---

## 👤 Author
Java Expense Tracker Project
