package com.kashif.ecommerce.mapper;

import com.kashif.ecommerce.domain.entity.Order;
import com.kashif.ecommerce.dto.response.OrderResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class, OrderItemMapper.class})
public interface OrderMapper {

    OrderResponse orderToOrderResponse(Order order);

    List<OrderResponse> orderListToOrderResponseList(List<Order> orders);
}
