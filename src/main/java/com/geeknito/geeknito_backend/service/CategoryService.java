package com.geeknito.geeknito_backend.service;

import java.util.List;

import com.geeknito.geeknito_backend.dto.request.CategoryRequestDto;
import com.geeknito.geeknito_backend.dto.response.CategoryResponseDto;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto request);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto getCategoryById(Long id);
    CategoryResponseDto updateCategory(Long id, CategoryRequestDto request);
    void deleteCategory(Long id);
}