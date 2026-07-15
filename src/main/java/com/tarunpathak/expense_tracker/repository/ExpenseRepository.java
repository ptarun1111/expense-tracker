package com.tarunpathak.expense_tracker.repository;

import com.tarunpathak.expense_tracker.entity.Expense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, UUID> {

    public Optional<Expense> findByIdAndUserEmail(UUID id, String email);

    public Page<Expense> findByUserEmail(String email, Pageable pageable);

    public List<Expense> findByCategoryCategoryId(Integer categoryId);

    public List<Expense> findByExpenseDate(LocalDate date);

    public List<Expense> findByAmountLessThan(Double amount);

    public List<Expense> findByAmountGreaterThanEqual(Double amount);

    public List<Expense> findByAmountBetween(Double minAmount, Double maxAmount);

    public List<Expense> findByExpenseDateBetween(LocalDate from, LocalDate to);
}
