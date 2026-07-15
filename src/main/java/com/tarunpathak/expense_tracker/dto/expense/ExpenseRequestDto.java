package com.tarunpathak.expense_tracker.dto.expense;

import com.tarunpathak.expense_tracker.dto.validators.CreateExpenseValidationGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseRequestDto {

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotNull(message = "Amount cannot be blank")
    @Positive(message = "Please enter a valid amount")
    private Double amount;

    @NotNull(message = "Category cannot be blank")
    private Integer categoryId;

    @NotBlank(message = "Expense Date cannot be blank")
    private String expenseDate;

    @NotBlank(groups = CreateExpenseValidationGroup.class, message = "Created at cannot be blank")
    private String createdAt;

}
