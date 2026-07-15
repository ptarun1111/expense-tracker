package com.tarunpathak.expense_tracker.repository;

import com.tarunpathak.expense_tracker.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {


}
