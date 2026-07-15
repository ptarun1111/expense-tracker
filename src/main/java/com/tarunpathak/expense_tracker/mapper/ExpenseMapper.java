package com.tarunpathak.expense_tracker.mapper;

import com.tarunpathak.expense_tracker.dto.category.CategoryResponseDto;
import com.tarunpathak.expense_tracker.dto.expense.ExpenseRequestDto;
import com.tarunpathak.expense_tracker.dto.expense.ExpenseResponseDto;
import com.tarunpathak.expense_tracker.entity.Category;
import com.tarunpathak.expense_tracker.entity.Expense;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;

@Slf4j
public class ExpenseMapper {

    public static ExpenseResponseDto toDto(Expense expense) {
        ExpenseResponseDto expenseDto = new ExpenseResponseDto();
        expenseDto.setId(expense.getId().toString());
        expenseDto.setTitle(expense.getTitle());
        expenseDto.setAmount(expense.getAmount());
        expenseDto.setCategory(CategoryMapper.toDto(expense.getCategory()));
        expenseDto.setExpenseDate(expense.getExpenseDate().toString());
        expenseDto.setCreatedAt(expense.getCreatedAt().toString());

        return expenseDto;
    }

    public static Expense toEntity(ExpenseRequestDto expenseRequestDto, Category category) {
        Expense expense = new Expense();

        expense.setTitle(expenseRequestDto.getTitle());
        expense.setAmount(expenseRequestDto.getAmount());
        expense.setCategory(category);
        expense.setExpenseDate(LocalDate.parse(expenseRequestDto.getExpenseDate()));
        expense.setCreatedAt(LocalDate.parse(expenseRequestDto.getCreatedAt()));

        return expense;
    }
}
