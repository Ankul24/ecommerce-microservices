package com.ak.ecommerce.cart_service.repo;

import com.ak.ecommerce.cart_service.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserId(String userId);
    void deleteByUserId(String userId);
}

