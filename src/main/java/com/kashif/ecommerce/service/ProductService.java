package com.kashif.ecommerce.service;

import com.kashif.ecommerce.dto.request.ProductRequest;
import com.kashif.ecommerce.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getProducts();

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);

    ProductResponse getProduct(String name);

    List<ProductResponse> filterProducts(String category, Integer minPrice, Integer maxPrice);
}
