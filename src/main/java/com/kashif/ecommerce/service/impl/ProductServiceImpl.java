package com.kashif.ecommerce.service.impl;

import com.kashif.ecommerce.domain.entity.Category;
import com.kashif.ecommerce.domain.entity.Product;
import com.kashif.ecommerce.dto.request.ProductRequest;
import com.kashif.ecommerce.dto.response.ProductResponse;
import com.kashif.ecommerce.exception.NotFoundException;
import com.kashif.ecommerce.mapper.ProductMapper;
import com.kashif.ecommerce.repository.CategoryRepository;
import com.kashif.ecommerce.repository.ProductRepository;
import com.kashif.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    @Override
    public List<ProductResponse> getProducts() {
        return mapper.productListToProductResponseList(repository.findAll());
    }

    @Override
    public ProductResponse getProduct(String name) {
        Product product = repository.findByName(name);
        if(product == null)
            throw new NotFoundException("Product with name " + name + " not found");
        ProductResponse response = mapper.productToProductResponse(product);
        response.setCategory(product.getCategory());
        return response;
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Category category = categoryRepository.findByName(request.getCategoryName().getName());
        if(category == null)
            throw new NotFoundException("Category not found");
        Product product = mapper.productRequestToProduct(request);
        product.setCategory(category);
        return mapper.productToProductResponse(repository.save(product));
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        mapper.updateProductFromProductRequest(product, request);
        return mapper.productToProductResponse(repository.save(product));
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        repository.delete(product);
    }

    @Override
    public List<ProductResponse> filterProducts(String category, Integer minPrice, Integer maxPrice) {
        return mapper.productListToProductResponseList(
                repository.filterProducts(category, minPrice, maxPrice)
        );
    }
}