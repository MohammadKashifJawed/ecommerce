package com.kashif.ecommerce.controller;

import com.kashif.ecommerce.dto.request.ProductRequest;
import com.kashif.ecommerce.dto.response.ApiResponse;
import com.kashif.ecommerce.dto.response.ProductResponse;
import com.kashif.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Fetched all products successfully",
                service.getProducts()
        ));
    }

    @GetMapping("/{name}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Fetched product successfully",
                service.getProduct(name)
        ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct( @RequestBody ProductRequest product){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Product created successfully",
                service.createProduct(product)
        ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct
            (@PathVariable  Long id, @RequestBody ProductRequest product){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Product updated successfully",
                service.updateProduct(id, product)
        ));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<ApiResponse<String>> deleteProduct(@PathVariable Long id){
        service.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>(true, "Product deleted", null));
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> filterByCategory(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice
    ){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Product got successfully",
                service.filterProducts(category, minPrice, maxPrice)
        ));
    }
}