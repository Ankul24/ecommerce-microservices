package com.ak.ecommerce.auth_service.controller;


import com.ak.ecommerce.auth_service.Utils.JwtUtils;
import com.ak.ecommerce.auth_service.dto.AuthenticationRequest;
import com.ak.ecommerce.auth_service.dto.SignUpRequest;
import com.ak.ecommerce.auth_service.entity.User;
import com.ak.ecommerce.auth_service.repository.UserRepository;
import com.ak.ecommerce.auth_service.services.auth.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final AuthService authService;

    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody AuthenticationRequest request,
                                          HttpServletResponse response) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()
                )
        );

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.getUsername());

        User user = userRepository.findFirstByEmail(userDetails.getUsername())
                .orElseThrow();

        String jwt = jwtUtils.generateToken(userDetails.getUsername());

        response.addHeader("Authorization", "Bearer " + jwt);

        return ResponseEntity.ok(
                Map.of(
                        "userId", user.getId(),
                        "role", user.getRole()
                )
        );
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequest request) {

        if (authService.hasUserWithEmail(request.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("User already exists");
        }

        return ResponseEntity.ok(authService.createUser(request));
    }
}

