package com.kashif.ecommerce.mapper;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = OrderMapper.class)
public interface PaymentMapper {
}
