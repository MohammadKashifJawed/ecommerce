package com.kashif.ecommerce.dto.response;

import com.kashif.ecommerce.domain.enums.Status;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long  id;
    private BigDecimal totalAmount;
    private LocalDateTime orderDate;
    private Status status;
    private UserResponse user;
    private List<OrderItemResponse> orderItems;
}
