package com.tarunpathak.expense_tracker.dto.expense;

import com.tarunpathak.expense_tracker.dto.category.CategoryResponseDto;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class ExpenseResponseDto {

    private String id;

    private String title;

    private Double amount;

    @NotNull
    private CategoryResponseDto category;

    private String expenseDate;

    private String createdAt;

}
