package com.kashif.ecommerce.service;

import com.kashif.ecommerce.dto.request.UserRequest;
import com.kashif.ecommerce.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest userRequest);

    List<UserResponse> getAllUser();

    UserResponse getAdmin(String email);

    UserResponse getUser(String email);

    UserResponse udpateUser(UserRequest userRequest);

    void deleteUser(String email);
}
