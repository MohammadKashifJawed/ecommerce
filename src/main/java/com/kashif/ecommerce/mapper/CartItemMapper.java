package com.kashif.ecommerce.mapper;

import com.kashif.ecommerce.domain.entity.CartItem;
import com.kashif.ecommerce.dto.request.CartItemRequest;
import com.kashif.ecommerce.dto.response.CartItemResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cart", ignore = true)
    @Mapping(target = "unitPrice", ignore = true)
    @Mapping(target = "totalPrice", ignore = true)
    CartItem cartItemRequestToCartItem(CartItemRequest item);

    CartItemResponse cartItemToCartItemResponse(CartItem cartItem);

    List<CartItem> cartItemRequestListToCartItemList(List<CartItemRequest> items);

    List<CartItemResponse> cartItemListToCartItemResponseList(List<CartItem> cartItems);
}
