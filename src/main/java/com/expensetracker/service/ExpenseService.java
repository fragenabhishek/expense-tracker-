package com.expensetracker.service;

import java.util.List;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.entity.Expense;

public interface ExpenseService {
    Expense createExpense(ExpenseRequest request);
    List<Expense> getAllExpenses();

}
