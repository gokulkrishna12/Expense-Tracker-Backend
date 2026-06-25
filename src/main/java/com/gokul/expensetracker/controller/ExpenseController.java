package com.gokul.expensetracker.controller;

import com.gokul.expensetracker.dto.ExpenseRequest;
import com.gokul.expensetracker.entity.Expense;
import com.gokul.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public Expense addExpense(
            @RequestBody ExpenseRequest request,
            Authentication authentication
    ) {
        return expenseService.addExpense(
                request,
                authentication
        );
    }

    @GetMapping
    public List<Expense> getMyExpenses(
            Authentication authentication
    ) {
        return expenseService.getMyExpenses(
                authentication
        );
    }

    @PutMapping("/{id}")
    public Expense updateExpense(
            @PathVariable Long id,
            @RequestBody ExpenseRequest request,
            Authentication authentication
    ) {
        return expenseService.updateExpense(
                id,
                request,
                authentication
        );
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(
            @PathVariable Long id,
            Authentication authentication
    ) {
        return expenseService.deleteExpense(
                id,
                authentication
        );
    }
}