package com.ak.ecommerce.cart_service.repo;

import com.ak.ecommerce.cart_service.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    Optional<Wishlist> findByUserId(String userId);
}
