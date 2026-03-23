package com.kashif.ecommerce.service;

import com.kashif.ecommerce.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {
    List<OrderResponse> getAllOrdersOfUser(Long userId);

    OrderResponse getOrder(Long userId, Long orderId);

    OrderResponse createOrder(Long userId, Long cartId);

    void cancelOrder(Long userId, Long orderId);
}
