package com.kashif.ecommerce.service;

import com.kashif.ecommerce.dto.response.CartResponse;

public interface CartItemService {

    public CartResponse addItemToCart(Long userId, Long productId, int quantity);
}
