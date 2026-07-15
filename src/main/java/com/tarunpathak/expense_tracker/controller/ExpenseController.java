package com.tarunpathak.expense_tracker.controller;

import com.tarunpathak.expense_tracker.dto.expense.ExpenseRequestDto;
import com.tarunpathak.expense_tracker.dto.expense.ExpenseResponseDto;
import com.tarunpathak.expense_tracker.dto.validators.CreateExpenseValidationGroup;
import com.tarunpathak.expense_tracker.entity.Expense;
import com.tarunpathak.expense_tracker.exception.DateNotValidException;
import com.tarunpathak.expense_tracker.service.ExpenseService;
import jakarta.validation.groups.Default;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/expenses")
    public ResponseEntity<Page<ExpenseResponseDto>> getExpenses(Principal principal, Pageable pageable) {
        Page<ExpenseResponseDto> expenses = expenseService.getExpenses(principal, pageable);

        return ResponseEntity.ok().body(expenses);
    }

    @GetMapping("/expenses/{id}")
    public ResponseEntity<ExpenseResponseDto> getExpense(@PathVariable UUID id, Principal principal) {
        ExpenseResponseDto expense = expenseService.getExpenseById(principal, id);

        return ResponseEntity.ok().body(expense);
    }

    @PostMapping("/expense")
    public ResponseEntity<ExpenseResponseDto> createExpense(@Validated({Default.class, CreateExpenseValidationGroup.class}) @RequestBody ExpenseRequestDto expenseRequestDto, Principal principal) {
        ExpenseResponseDto expenseResponseDto = expenseService.createExpense(principal, expenseRequestDto);

        return ResponseEntity.ok().body(expenseResponseDto);
    }

    @PutMapping("/expense/{id}")
    public ResponseEntity<ExpenseResponseDto> updateExpense(@PathVariable UUID id, @Validated({Default.class})@RequestBody ExpenseRequestDto expenseRequestDto, Principal principal) {
        ExpenseResponseDto expenseResponseDto = expenseService.updateExpense(principal, id, expenseRequestDto);

        return ResponseEntity.ok().body(expenseResponseDto);
    }

    @DeleteMapping("/expense/{id}")
    public ResponseEntity<Map<String, String>> deleteExpense(@PathVariable UUID id, Principal principal) {

        expenseService.deleteExpense(principal, id);

        Map<String, String> object = new HashMap<>();
        object.put("message", "Expense deleted successfully!");

        return ResponseEntity.ok().body(object);
    }

    @GetMapping("/expenses/category/{categoryId}")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesByCategory(@PathVariable Integer categoryId) {
        List<ExpenseResponseDto> expenses = expenseService.getExpensesByCategory(categoryId);

        return ResponseEntity.ok().body(expenses);
    }

    @GetMapping("/expenses/day/{date}")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesByDate(@PathVariable String date) {
        List<ExpenseResponseDto> expenses = expenseService.getExpensesByDate(date);

        return ResponseEntity.ok().body(expenses);
    }

    @GetMapping("/expenses/dates")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesBetweenDates(@RequestParam String from, @RequestParam String to) {
        List<ExpenseResponseDto> expenses = expenseService.getExpensesBetweenDates(from, to);

        return ResponseEntity.ok().body(expenses);
    }

    @GetMapping("/expenses/amount")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesByAmount(@RequestParam(required = false) Double minAmount, @RequestParam(required = false) Double maxAmount) {
        List<ExpenseResponseDto> expenses;

        if (minAmount != null && maxAmount != null) {
            expenses = expenseService.getExpensesBetweenMinMaxAmount(minAmount, maxAmount);
        } else if (minAmount != null) {
            expenses = expenseService.getExpensesGreaterThanEqualsAmount(minAmount);
        } else if (maxAmount != null) {
            expenses = expenseService.getExpensesLessThanAmount(maxAmount);
        } else {
            throw new DateNotValidException("Please enter a valid min or max amount");
        }

        return ResponseEntity.ok().body(expenses);
    }
}
