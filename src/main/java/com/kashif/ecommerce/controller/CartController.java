package com.kashif.ecommerce.controller;

import com.kashif.ecommerce.dto.response.ApiResponse;
import com.kashif.ecommerce.dto.response.CartResponse;
import com.kashif.ecommerce.service.CartItemService;
import com.kashif.ecommerce.service.impl.CartServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartServiceImpl service;
    private final CartItemService cartItemService;

    @GetMapping("/{email}")
    public ResponseEntity<ApiResponse<CartResponse>> getCart(@PathVariable String email){
        return ResponseEntity.ok(new ApiResponse<>(true, "success", service.getCart(email)));
    }

    @PostMapping("/create/{userId}")
    public ResponseEntity<ApiResponse<CartResponse>> createCart(@PathVariable Long userId){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Cart created", service.createCart(userId)));
    }

    @PostMapping("/cart_items/{userId}&{productId}&{quantity}")
    public ResponseEntity<ApiResponse<CartResponse>> addToCart(@PathVariable Long userId, @PathVariable Long productId, @PathVariable int quantity){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(true, "Item added to cart", cartItemService.addItemToCart(userId, productId, quantity)));
    }

    @PutMapping("/cart_items/{cartId}&{productId}&{quantity}")
    public ResponseEntity<ApiResponse<CartResponse>> updateCart(@PathVariable Long cartId, @PathVariable Long productId, @PathVariable int quantity){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(true, "Cart updated", service.updateCart(cartId, productId, quantity)));
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<String> clearCart(@PathVariable Long cartId){
        service.clearCart(cartId);
        return new ResponseEntity<>("Cart cleared", HttpStatus.NO_CONTENT);
    }
}
