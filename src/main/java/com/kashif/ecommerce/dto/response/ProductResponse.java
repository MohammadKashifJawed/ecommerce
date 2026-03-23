package com.kashif.ecommerce.dto.response;

import com.kashif.ecommerce.domain.entity.Category;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private boolean active;
    private Category category;
}
