package com.ak.ecommerce.cart_service.repo;

import com.ak.ecommerce.cart_service.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, String> {
}

