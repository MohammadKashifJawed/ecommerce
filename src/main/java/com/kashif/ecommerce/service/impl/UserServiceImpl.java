package com.kashif.ecommerce.service.impl;

import com.kashif.ecommerce.domain.entity.User;
import com.kashif.ecommerce.domain.enums.Role;
import com.kashif.ecommerce.dto.request.UserRequest;
import com.kashif.ecommerce.dto.response.UserResponse;
import com.kashif.ecommerce.exception.NotFoundException;
import com.kashif.ecommerce.exception.ResourceAlreadyExist;
import com.kashif.ecommerce.mapper.UserMapper;
import com.kashif.ecommerce.repository.UserRepository;
import com.kashif.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User checkUser = userRepository.findByEmail(userRequest.getEmail());
        if(checkUser != null){
            throw new ResourceAlreadyExist("Given email is already registered");
        }
        return userMapper.userToUserResponse(
                userRepository.save(
                        userMapper.userRequestToUser(userRequest)
                )
        );
    }

    @Override
    public List<UserResponse> getAllUser() {
        List<User> userList = userRepository.findByRole(Role.valueOf("USER"));
        List<UserResponse> responseList = userMapper.userListToUserResponseList(userList);
        return responseList;
    }

    @Override
    public UserResponse getAdmin(String email) {
        User admin = userRepository.findByRoleAndEmail(Role.valueOf("ADMIN"), email);
        if(admin == null)
            throw new NotFoundException("No such admin found with email: " + email);
        return userMapper.userToUserResponse(admin);
    }

    @Override
    public UserResponse getUser(String email) {
        User user = userRepository.findByRoleAndEmail(Role.valueOf("USER"), email);
        if(user == null)
            throw new NotFoundException("No such user found with email: " + email);
        return userMapper.userToUserResponse(user);
    }

    @Override
    public UserResponse udpateUser(UserRequest userRequest) {
        return userMapper.userToUserResponse(
                userRepository.save(
                        userMapper.userRequestToUser(userRequest)
                )
        );
    }

    @Override
    public void deleteUser(String email) {
        User user = userRepository.findByEmail(email);
        if(user == null)
            throw new NotFoundException("Specified user not found with email: " + email);
        userRepository.delete(user);
    }

}
