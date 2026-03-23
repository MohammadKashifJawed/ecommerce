package com.kashif.ecommerce.dto.response;

import com.kashif.ecommerce.domain.enums.Role;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private Role role;
    private LocalDateTime createdAt;
}
