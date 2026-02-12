package com.ecommerce.auth_service.dto;

import com.ecommerce.auth_service.entity.Role;
import lombok.Data;


@Data
public class RegisterRequest {
    private String username;
    private String password;
    private Role role;
}
