package com.splitwise.controller;

import com.splitwise.model.request.ExpenseRequest;
import com.splitwise.model.response.ExpenseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse addExpense(@RequestBody ExpenseRequest request) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @PutMapping("/{expenseId}")
    public ExpenseResponse updateExpense(@PathVariable Long expenseId,
                                         @RequestBody ExpenseRequest request) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @DeleteMapping("/{expenseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(@PathVariable Long expenseId) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @GetMapping
    public List<ExpenseResponse> getAllExpenses() {
        throw new UnsupportedOperationException("Not implemented");
    }

    @GetMapping("/group/{groupId}")
    public List<ExpenseResponse> getExpensesByGroup(@PathVariable Long groupId) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @GetMapping("/me")
    public List<ExpenseResponse> getMyExpenses(@RequestHeader("X-User-Id") Long userId) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
