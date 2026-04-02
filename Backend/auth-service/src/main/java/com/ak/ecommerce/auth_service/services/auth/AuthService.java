package com.ak.ecommerce.auth_service.services.auth;

import com.ak.ecommerce.auth_service.dto.SignUpRequest;
import com.ak.ecommerce.auth_service.dto.UserDto;

public interface AuthService {

    UserDto createUser(SignUpRequest signUpRequest);

    Boolean hasUserWithEmail(String email);
}
