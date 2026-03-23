package com.kashif.ecommerce.service;

import com.kashif.ecommerce.dto.request.CategoryRequest;
import com.kashif.ecommerce.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategory(String name);

    CategoryResponse createCategory(CategoryRequest category);

    CategoryResponse updateCategory(Long categoryId, CategoryRequest category);

    void deleteCategory(Long id);
}
