package com.example.expensesharing.controller;

import com.example.expensesharing.dto.ExpenseRequest;
import com.example.expensesharing.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public String addExpense(@RequestBody ExpenseRequest request) {

        expenseService.addExpense(
                request.getPaidById(),
                request.getAmount(),
                request.getUserIds()
        );

        return "Expense added successfully";
    }
}
