package com.splitwise.controller;

import com.splitwise.model.request.ExpenseRequest;
import com.splitwise.model.response.ExpenseResponse;
import com.splitwise.service.expense.ExpenseReadService;
import com.splitwise.service.expense.ExpenseWriteService;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseWriteService expenseWriteService;
    private final ExpenseReadService expenseReadService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse addExpense(@RequestBody ExpenseRequest request) {
        return expenseWriteService.addExpense(request);
    }

    @PutMapping("/{expenseId}")
    public ExpenseResponse updateExpense(@PathVariable Long expenseId, @RequestBody ExpenseRequest request) {
        return expenseWriteService.updateExpense(expenseId, request);
    }

    @DeleteMapping("/{expenseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(@PathVariable Long expenseId) {
        expenseWriteService.deleteExpense(expenseId);
    }

    @GetMapping
    public List<ExpenseResponse> getAllExpenses() {
        return expenseReadService.getAllExpenses();
    }

    @GetMapping("/group/{groupId}")
    public List<ExpenseResponse> getExpensesByGroup(@PathVariable Long groupId) {
        return expenseReadService.getExpensesByGroup(groupId);
    }

    @GetMapping("/me")
    public List<ExpenseResponse> getMyExpenses(@RequestHeader("X-User-Id") Long userId) {
        return expenseReadService.getMyExpenses(userId);
    }
}
