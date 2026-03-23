package com.kashif.ecommerce.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private boolean active;
    private CategoryRequest categoryName;
}
