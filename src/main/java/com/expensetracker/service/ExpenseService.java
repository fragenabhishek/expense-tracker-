package com.expensetracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.entity.Expense;

public interface ExpenseService {
    Expense createExpense(ExpenseRequest request);
   
    Expense updateExpense(Long id, ExpenseRequest request);
    void deleteExpense(Long id);
	Page<Expense> getAllExpenses(String category, Pageable pageable);
    


}
