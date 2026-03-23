package com.kashif.ecommerce.controller;

import com.kashif.ecommerce.dto.request.UserRequest;
import com.kashif.ecommerce.dto.response.ApiResponse;
import com.kashif.ecommerce.dto.response.UserResponse;
import com.kashif.ecommerce.service.impl.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
@Tag(name="userDetails", description = "Perform CRUD operations for user")
public class UserController {

    private final UserServiceImpl userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(){
        return ResponseEntity.status(HttpStatus.FOUND).body(
            new ApiResponse<>(
                true,
                "All users fetched successfully",
                userService.getAllUser()
            )
        );
    }

    @GetMapping("/me/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable String email){
        return ResponseEntity.status(HttpStatus.FOUND).body(
            new ApiResponse<>(
                true,
                "User fetched successfully",
                userService.getUser(email)
            )
        );
    }

    @GetMapping("/{email}")
    @Operation(summary = "Get Admin", description = "get admin by providing email")
    public ResponseEntity<ApiResponse<UserResponse>> getAdmin(@PathVariable String email){
        return ResponseEntity.status(HttpStatus.FOUND).body(
            new ApiResponse<>(
                true,
                "Admin fetched successfully",
                userService.getAdmin(email)
            )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> addUser(@RequestBody UserRequest user){
        return ResponseEntity.status(HttpStatus.CREATED).body(
            new ApiResponse<>(
                true,
                "User creaated successfully",
                userService.createUser(user)
            )
        );
    }

    @PutMapping
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@RequestBody UserRequest user){
        return ResponseEntity.status(HttpStatus.OK).body(
            new ApiResponse<>(
                true,
                "User updated successfully",
                userService.udpateUser(user)
            )
        );
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable String email){
        userService.deleteUser(email);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
            new ApiResponse<>(
                true,
                "User deleted successfully",
                null
            )
        );
    }
}
