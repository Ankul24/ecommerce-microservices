package com.ak.ecommerce.auth_service.repository;

import com.ak.ecommerce.auth_service.entity.User;
import com.ak.ecommerce.auth_service.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findFirstByEmail(String username);

    Optional<User> findByRole(UserRole userRole);
}
