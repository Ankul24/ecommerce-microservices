package com.ak.ecommerce.cart_service.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CouponDto {
    private String code;
    private String name;
    private Integer discountPercent;
    private Integer discount; // Frontend sends "discount" field
    private Boolean active;
    private LocalDate expirationDate; // Frontend sends expirationDate
}

