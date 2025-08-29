package com.expensetracker.service.impl;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.entity.Expense;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    


    @Override
    public Expense createExpense(ExpenseRequest request) {
        Expense expense = Expense.builder()
                .title(request.getTitle())
                .amount(request.getAmount())
                .category(request.getCategory())
                .description(request.getDescription())
                .date(request.getDate())
                .build();

        return expenseRepository.save(expense);
    }


	@Override
	public Page<Expense> getAllExpenses(String category, Pageable pageable) {
		
		if(category != null && !category.isBlank()) {
			return expenseRepository.findByCategory(category, pageable);
		}else {
			return expenseRepository.findAll(pageable);
		}
	
	
	}



	@Override
	public Expense updateExpense(Long id, ExpenseRequest request) {
	    Expense expense = expenseRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));

	    // Update fields
	    expense.setTitle(request.getTitle());
	    expense.setAmount(request.getAmount());
	    expense.setCategory(request.getCategory());
	    expense.setDescription(request.getDescription());
	    expense.setDate(request.getDate());

	    return expenseRepository.save(expense);
	}



	@Override
	public void deleteExpense(Long id) {
	    Expense expense = expenseRepository.findById(id)
	        .orElseThrow(() -> new ResourceNotFoundException("Expense with ID " + id + " not found"));
	    
	    expenseRepository.delete(expense);
	}



    
    
}
