package com.kashif.ecommerce.service.impl;

import com.kashif.ecommerce.domain.entity.*;
import com.kashif.ecommerce.domain.enums.Status;
import com.kashif.ecommerce.dto.response.OrderResponse;
import com.kashif.ecommerce.exception.NotFoundException;
import com.kashif.ecommerce.mapper.OrderItemMapper;
import com.kashif.ecommerce.mapper.OrderMapper;
import com.kashif.ecommerce.repository.*;
import com.kashif.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Override
    public List<OrderResponse> getAllOrdersOfUser(Long userId) {
        return orderMapper.orderListToOrderResponseList(orderRepository.findByUserId(userId));
    }

    @Override
    public OrderResponse getOrder(Long userId, Long orderId) {
        Order order = orderRepository.findByUserIdAndOrderId(userId, orderId);
        return orderMapper.orderToOrderResponse(order);
    }

    @Override
    public OrderResponse createOrder(Long userId, Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));
        if(!Objects.equals(cart.getUser().getId(), userId))
            throw new NotFoundException("Cart is not found for this user");

        List<CartItem> cartItems = cartItemRepository.findByCartId(cartId)
                .orElseThrow(() -> new NotFoundException("No items found"));
        List<OrderItem> orderItems = orderItemMapper.cartItemListToOrderItemList(cartItems);

        Order order = createNewOrder(cart, orderItems);
        System.out.println(order);

        for(OrderItem item : orderItems){
            item.setOrder(order);
            orderItemRepository.save(item);
        }
        OrderResponse response = orderMapper.orderToOrderResponse(order);
        System.out.println(response);
        return response;
    }

    public Order createNewOrder(Cart cart, List<OrderItem> orderItems){
        Order order = new Order();
        order.setTotalAmount(cart.getTotalAmount());
        order.setUser(cart.getUser());
        order.setOrderItems(orderItems);
        order.setStatus(Status.CONFIRMED);

        for(OrderItem item : orderItems){
            Product product = item.getProduct();
            product.setStock(product.getStock() - item.getQuantity());
        }

        return orderRepository.save(order);
    }

    @Override
    public void cancelOrder(Long userId, Long orderId) {
        Order order = orderRepository.findByUserIdAndOrderId(userId, orderId);
        if(order == null)
            throw new NotFoundException("Order not found");
        orderRepository.delete(order);
    }
}
