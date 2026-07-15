package com.tarunpathak.expense_tracker.service;

import com.tarunpathak.expense_tracker.dto.expense.ExpenseRequestDto;
import com.tarunpathak.expense_tracker.dto.expense.ExpenseResponseDto;
import com.tarunpathak.expense_tracker.entity.Category;
import com.tarunpathak.expense_tracker.entity.Expense;
import com.tarunpathak.expense_tracker.entity.User;
import com.tarunpathak.expense_tracker.exception.CategoryNotFoundException;
import com.tarunpathak.expense_tracker.exception.DateNotValidException;
import com.tarunpathak.expense_tracker.exception.ExpenseNotFoundException;
import com.tarunpathak.expense_tracker.exception.UserAlreadyExistsException;
import com.tarunpathak.expense_tracker.mapper.CategoryMapper;
import com.tarunpathak.expense_tracker.mapper.ExpenseMapper;
import com.tarunpathak.expense_tracker.repository.CategoryRepository;
import com.tarunpathak.expense_tracker.repository.ExpenseRepository;
import com.tarunpathak.expense_tracker.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public Page<ExpenseResponseDto> getExpenses(Principal principal, Pageable pageable) {
        Page<Expense> expenses = expenseRepository.findByUserEmail(principal.getName(), pageable);

        return expenses.map(ExpenseMapper::toDto);
    }

    public ExpenseResponseDto getExpenseById(Principal principal, UUID id) {

        String email = principal.getName();

        Expense expense = expenseRepository.findByIdAndUserEmail(id, email).orElseThrow(() -> new ExpenseNotFoundException("Expense with id: " + id + "not found"));

        return ExpenseMapper.toDto(expense);
    }

    public ExpenseResponseDto createExpense(Principal principal, ExpenseRequestDto expenseRequestDto) {
        Category category = categoryRepository.findById(expenseRequestDto.getCategoryId()).orElseThrow(() -> new CategoryNotFoundException("Please enter valid category. Catgory not valid with id: " + expenseRequestDto.getCategoryId()));

        String email = principal.getName();

        User user;

        try {
            user = userRepository.findByEmail(email);
        } catch (Exception e) {
            throw new UserAlreadyExistsException("User not found with email " + email);
        }

        Expense newExpense = ExpenseMapper.toEntity(expenseRequestDto, category);

        newExpense.setUser(user);

        expenseRepository.save(newExpense);

        return ExpenseMapper.toDto(newExpense);
    }

    public ExpenseResponseDto updateExpense(Principal principal, UUID id, ExpenseRequestDto expenseRequestDto) {
        Category category = categoryRepository.findById(expenseRequestDto.getCategoryId()).orElseThrow(() -> new CategoryNotFoundException("Please enter valid category. Category not valid with id: " + expenseRequestDto.getCategoryId()));

        String email = principal.getName();

        Expense expense = expenseRepository.findByIdAndUserEmail(id, email).orElseThrow(() -> new ExpenseNotFoundException("Expense not found with id: " + id));

        expense.setTitle(expenseRequestDto.getTitle());
        expense.setAmount(expenseRequestDto.getAmount());
        expense.setCategory(category);
        expense.setExpenseDate(LocalDate.parse(expenseRequestDto.getExpenseDate()));

        expenseRepository.save(expense);

        return ExpenseMapper.toDto(expense);
    }

    public void deleteExpense(Principal principal, UUID id) {
        String email = principal.getName();
        Expense expense = expenseRepository.findByIdAndUserEmail(id, email).orElseThrow(() -> new ExpenseNotFoundException("Expense with id: " + id + " not found"));

        expenseRepository.deleteById(expense.getId());
    }

    public List<ExpenseResponseDto> getExpensesByCategory(Integer categoryId) {
        List<Expense> expenses = expenseRepository.findByCategoryCategoryId(categoryId);

        return expenses.stream().map(ExpenseMapper::toDto).toList();
    }

    public List<ExpenseResponseDto> getExpensesByDate(String date) {
        LocalDate expenseDate;

        try {
            expenseDate = LocalDate.parse(date);
        } catch(Exception ex) {
            throw new DateNotValidException("Entered date is not valid. Please enter a valid date");
        }

        List<Expense> expenses = expenseRepository.findByExpenseDate(expenseDate);

        return expenses.stream().map(ExpenseMapper::toDto).toList();
    }

    public List<ExpenseResponseDto> getExpensesLessThanAmount(Double maxAmount) {
        List<Expense> expenses = expenseRepository.findByAmountLessThan(maxAmount);

        return expenses.stream().map(ExpenseMapper::toDto).toList();
    }

    public List<ExpenseResponseDto> getExpensesGreaterThanEqualsAmount(Double minAmount) {
        List<Expense> expenses = expenseRepository.findByAmountGreaterThanEqual(minAmount);

        return expenses.stream().map(ExpenseMapper::toDto).toList();
    }

    public List<ExpenseResponseDto> getExpensesBetweenMinMaxAmount(Double minAmount, Double maxAmount) {
        if (minAmount > maxAmount) {
            throw new DateNotValidException("Min amount cannot be greater than max amount");
        }

        List<Expense> expenses = expenseRepository.findByAmountBetween(minAmount, maxAmount);

        return expenses.stream().map(ExpenseMapper::toDto).toList();
    }

    public List<ExpenseResponseDto> getExpensesBetweenDates(String from, String to) {
        LocalDate fromDate;
        LocalDate toDate;

        try {
            fromDate = LocalDate.parse(from);
            toDate = LocalDate.parse(to);
        } catch(Exception ex) {
            throw new DateNotValidException("Please enter valid from and to dates" + ex.getMessage());
        }

        if (fromDate.isAfter(toDate)) {
            throw new DateNotValidException("From date cannot be after to date");
        }

        List<Expense> expenses = expenseRepository.findByExpenseDateBetween(fromDate, toDate);

        return expenses.stream().map(ExpenseMapper::toDto).toList();
    }
}
