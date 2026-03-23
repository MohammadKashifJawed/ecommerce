package com.kashif.ecommerce.mapper;

import com.kashif.ecommerce.domain.entity.CartItem;
import com.kashif.ecommerce.domain.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CartItemMapper.class, ProductMapper.class})
public interface OrderItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)
    OrderItem cartItemToOrderItem(CartItem cartItem);

    @Mapping(target = "id", ignore = true)
    List<OrderItem> cartItemListToOrderItemList(List<CartItem> cartItem);
}
