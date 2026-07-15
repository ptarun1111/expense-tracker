package com.tarunpathak.expense_tracker.mapper;

import com.tarunpathak.expense_tracker.dto.category.CategoryRequestDto;
import com.tarunpathak.expense_tracker.dto.category.CategoryResponseDto;
import com.tarunpathak.expense_tracker.entity.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryRequestDto categoryRequestDto) {
        Category newCategory = new Category();

        newCategory.setCategoryName(categoryRequestDto.getCategoryName());

        return newCategory;
    }

    public static CategoryResponseDto toDto(Category category) {
        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();

        categoryResponseDto.setCategoryId(category.getCategoryId());
        categoryResponseDto.setCategoryName(category.getCategoryName());

        return categoryResponseDto;
    }
}
