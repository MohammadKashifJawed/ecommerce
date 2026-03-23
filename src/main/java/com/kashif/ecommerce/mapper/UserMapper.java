package com.kashif.ecommerce.mapper;

import com.kashif.ecommerce.domain.entity.User;
import com.kashif.ecommerce.dto.request.UserRequest;
import com.kashif.ecommerce.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = AddressMapper.class)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "cart", ignore = true)
    @Mapping(target = "orders", ignore = true)
    User userRequestToUser(UserRequest userRequest);

    UserResponse userToUserResponse(User user);

    List<UserResponse> userListToUserResponseList(List<User> user);
}
