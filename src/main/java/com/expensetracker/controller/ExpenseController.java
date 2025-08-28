package com.expensetracker.controller;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.entity.Expense;
import com.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;
//    public ExpenseController(ExpenseService expenseService) {
//        this.expenseService = expenseService;
//    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody ExpenseRequest request) {
        Expense savedExpense = expenseService.createExpense(request);
        return ResponseEntity.ok(savedExpense);
    }
    
    @GetMapping
    public ResponseEntity<List<Expense>> getExpense(){
    	return ResponseEntity.ok(expenseService.getAllExpenses());
    }
}
