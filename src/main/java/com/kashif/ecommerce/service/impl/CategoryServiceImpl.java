package com.kashif.ecommerce.service.impl;

import com.kashif.ecommerce.domain.entity.Category;
import com.kashif.ecommerce.dto.request.CategoryRequest;
import com.kashif.ecommerce.dto.response.CategoryResponse;
import com.kashif.ecommerce.exception.NotFoundException;
import com.kashif.ecommerce.mapper.CategoryMapper;
import com.kashif.ecommerce.repository.CategoryRepository;
import com.kashif.ecommerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    public List<CategoryResponse> getAllCategories() {
         return mapper.categoryListToCategoryResponseList(repository.findAll());
    }

    @Override
    public CategoryResponse getCategory(String name) {
        Category category = repository.findByName(name);
        if(category == null)
            throw new NotFoundException("Specified category not found with name: " + name);
        return mapper.categoryToCategoryResponse(category);
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest category) {
        return mapper.categoryToCategoryResponse(
                repository.save(
                        mapper.categoryRequestToCategory(category)));
    }

    @Override
    public CategoryResponse updateCategory(Long categoryId, CategoryRequest categoryRequest) {
        Category category = repository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        category.setName(categoryRequest.getName());

        return mapper.categoryToCategoryResponse(repository.save(category));
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = repository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Category not found"));
        repository.delete(category);
    }
}
