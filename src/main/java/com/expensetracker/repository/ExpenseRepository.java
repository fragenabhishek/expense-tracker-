package com.expensetracker.repository;

import com.expensetracker.entity.Expense;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	Page<Expense> findByCategory(String category, Pageable pageable);
}
