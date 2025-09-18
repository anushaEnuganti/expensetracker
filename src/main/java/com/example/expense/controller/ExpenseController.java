package com.example.expense.controller;
import com.example.expense.model.Expense;
import com.example.expense.service.ExpenseService;
import org.springframework.web.bind.annotation.*;
import  java.util.List;
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }
    // Get all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return service.getAllExpenses(); // returns list from service
    }

    // Create a new expense
    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return service.addExpense(expense); // saves in service
    }

}