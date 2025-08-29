package com.expensetracker.controller;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.entity.Expense;
import com.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;


    @PostMapping
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody ExpenseRequest request) {
        Expense savedExpense = expenseService.createExpense(request);
        return ResponseEntity.ok(savedExpense);
    }
    
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("date", "title", "amount");
    
    @GetMapping
    public ResponseEntity<Page<Expense>> getAllExpense(
    			@RequestParam(defaultValue = "0")int page,
    			@RequestParam(defaultValue = "5")int size,
    			@RequestParam(defaultValue = "date") String sortBy,
    			@RequestParam (defaultValue = "")String category) throws BadRequestException{
    	if(!ALLOWED_SORT_FIELDS.contains(sortBy)) {
    		throw new BadRequestException("Invalid sort field: " + sortBy);
    	}
    	PageRequest pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
    	return ResponseEntity.ok(expenseService.getAllExpenses(category,pageable));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @Valid @RequestBody ExpenseRequest request) {
        Expense updated = expenseService.updateExpense(id, request);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
       expenseService.deleteExpense(id);
    }


}
