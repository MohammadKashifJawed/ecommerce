package com.kashif.ecommerce.mapper;

import com.kashif.ecommerce.domain.entity.Cart;
import com.kashif.ecommerce.dto.response.CartResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class, CartItemMapper.class})
public interface CartMapper {

    @Mapping(source = "user", target = "userResponse")
    CartResponse cartToCartResponse(Cart cart);
}
