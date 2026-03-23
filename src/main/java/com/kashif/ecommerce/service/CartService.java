package com.kashif.ecommerce.service;

import com.kashif.ecommerce.dto.response.CartResponse;


public interface CartService {
    CartResponse getCart(String email);

    CartResponse createCart(Long userId);

    CartResponse addItemToCart(Long cartId, Long productId, int quantity);

    CartResponse updateCart(Long cartId, Long productId, int quantity);

    void clearCart(Long cartId);
}
