package com.ak.ecommerce.auth_service.dto;

import com.ak.ecommerce.auth_service.enums.UserRole;
import lombok.Data;

@Data
public class UserDto {

    private Long id;

    private String email;

    private String name;

    private UserRole userRole;
}
