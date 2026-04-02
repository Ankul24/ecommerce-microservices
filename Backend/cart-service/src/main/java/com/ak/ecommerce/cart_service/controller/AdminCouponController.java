package com.ak.ecommerce.cart_service.controller;

import com.ak.ecommerce.cart_service.dto.CouponDto;
import com.ak.ecommerce.cart_service.entity.Coupon;
import com.ak.ecommerce.cart_service.service.CouponService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/coupons")
public class AdminCouponController {

    private final CouponService couponService;

    public AdminCouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @PostMapping
    public Coupon create(@RequestBody CouponDto dto) {
        return couponService.create(dto);
    }

    @GetMapping
    public List<Coupon> getAll() {
        return couponService.getAll();
    }
}

