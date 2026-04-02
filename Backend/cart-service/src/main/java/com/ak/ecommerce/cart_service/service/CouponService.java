package com.ak.ecommerce.cart_service.service;

import com.ak.ecommerce.cart_service.dto.CouponDto;
import com.ak.ecommerce.cart_service.entity.Coupon;
import com.ak.ecommerce.cart_service.repo.CouponRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public Coupon create(CouponDto dto) {
        Coupon c = new Coupon();
        c.setCode(dto.getCode());
        c.setName(dto.getName());
        // Support both "discount" (from frontend) and "discountPercent" fields
        Integer discountValue = dto.getDiscountPercent() != null ? dto.getDiscountPercent() : dto.getDiscount();
        c.setDiscountPercent(discountValue);
        c.setActive(dto.getActive() != null ? dto.getActive() : Boolean.TRUE);
        return couponRepository.save(c);
    }

    public List<Coupon> getAll() {
        return couponRepository.findAll();
    }
}

