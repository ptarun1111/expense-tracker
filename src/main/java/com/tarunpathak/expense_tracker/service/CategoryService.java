package com.tarunpathak.expense_tracker.service;

import com.tarunpathak.expense_tracker.dto.category.CategoryRequestDto;
import com.tarunpathak.expense_tracker.dto.category.CategoryResponseDto;
import com.tarunpathak.expense_tracker.entity.Category;
import com.tarunpathak.expense_tracker.exception.CategoryNotFoundException;
import com.tarunpathak.expense_tracker.mapper.CategoryMapper;
import com.tarunpathak.expense_tracker.repository.CategoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponseDto> getCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categories.stream().map(CategoryMapper::toDto).toList();
    }

    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
        Category newCategory = categoryRepository.save(CategoryMapper.toEntity(categoryRequestDto));

        return CategoryMapper.toDto(newCategory);
    }

    public CategoryResponseDto updateCategory(Integer categoryId, CategoryRequestDto categoryRequestDto) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + categoryId));

        log.info("category name inside category request dto " + categoryRequestDto.getCategoryName());

        category.setCategoryName(categoryRequestDto.getCategoryName());

        categoryRepository.save(category);

        return CategoryMapper.toDto(category);
    }
}
