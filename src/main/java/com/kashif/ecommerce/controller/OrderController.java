package com.kashif.ecommerce.controller;

import com.kashif.ecommerce.dto.response.ApiResponse;
import com.kashif.ecommerce.dto.response.OrderResponse;
import com.kashif.ecommerce.service.impl.OrderServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderServiceImpl service;

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrdersOfUser(@PathVariable Long userId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        true,
                        "Fetched orders successfully",
                        service.getAllOrdersOfUser(userId)
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder
            (@RequestParam Long userId, @RequestParam Long orderId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        true,
                        "Fetched order successfully",
                        service.getOrder(userId, orderId)
                ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@RequestParam Long userId, @RequestParam Long cartId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        true,
                        "Order created successfully",
                        service.createOrder(userId, cartId)
                ));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<String>> cancelOrder(@RequestParam Long userId, @RequestParam Long orderId){
        service.cancelOrder(userId, orderId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>(
                        true,
                        "Order cancelled successfully",
                        null
                ));
    }
}
