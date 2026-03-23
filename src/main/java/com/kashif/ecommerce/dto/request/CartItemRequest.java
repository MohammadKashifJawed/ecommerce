package com.kashif.ecommerce.dto.request;

import com.kashif.ecommerce.domain.entity.Product;
import lombok.Data;

@Data
public class CartItemRequest {
    private Product product;
    private Integer quantity;
}
