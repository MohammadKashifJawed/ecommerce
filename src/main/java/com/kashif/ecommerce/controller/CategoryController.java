package com.kashif.ecommerce.controller;

import com.kashif.ecommerce.dto.request.CategoryRequest;
import com.kashif.ecommerce.dto.response.ApiResponse;
import com.kashif.ecommerce.dto.response.CategoryResponse;
import com.kashif.ecommerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAllCategories(){
        return ResponseEntity.status(HttpStatus.FOUND).body(
            new ApiResponse<>(
                true,
                "Categories fetched successfully",
                categoryService.getAllCategories()
            )
        );
    }

    @GetMapping("/{name}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategory(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.FOUND).body(
            new ApiResponse<>(
                true,
                "Category fetched successfully",
                categoryService.getCategory(name)
            )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory
    (@RequestBody CategoryRequest category){
        return ResponseEntity.status(HttpStatus.CREATED).body(
            new ApiResponse<>(
                true,
                "Category created successfully",
                categoryService.createCategory(category)
            )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory
    (@PathVariable Long id, @RequestBody CategoryRequest category){
        return ResponseEntity.status(HttpStatus.OK).body(
            new ApiResponse<>(
                true,
                "Category updated successfully",
                categoryService.updateCategory(id, category)
            )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>>deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
            new ApiResponse<>(
                true,
                "Category deleted",
                null
            )
        );
    }
}
