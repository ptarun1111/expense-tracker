package com.tarunpathak.expense_tracker.controller;

import com.tarunpathak.expense_tracker.dto.category.CategoryRequestDto;
import com.tarunpathak.expense_tracker.dto.category.CategoryResponseDto;
import com.tarunpathak.expense_tracker.entity.Category;
import com.tarunpathak.expense_tracker.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponseDto>> getCategories() {
        List<CategoryResponseDto> categories = categoryService.getCategories();

        return ResponseEntity.ok().body(categories);
    }

    @PostMapping("/category")
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryRequestDto categoryRequestDto) {
        CategoryResponseDto categoryResponseDto = categoryService.createCategory(categoryRequestDto);

        return ResponseEntity.ok().body(categoryResponseDto);
    }

    @PutMapping("/category/{categoryId}")
    public ResponseEntity<CategoryResponseDto> updateCategory(@PathVariable Integer categoryId, @RequestBody CategoryRequestDto categoryRequestDto) {
        CategoryResponseDto categoryResponseDto = categoryService.updateCategory(categoryId, categoryRequestDto);

        return ResponseEntity.ok().body(categoryResponseDto);
    }
}
