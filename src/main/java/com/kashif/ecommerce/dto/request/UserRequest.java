package com.kashif.ecommerce.dto.request;

import com.kashif.ecommerce.domain.enums.Role;
import lombok.Data;

@Data
public class UserRequest {
    private String name;
    private String email;
    private String password;
    private String phone;
    private Role role;
}
