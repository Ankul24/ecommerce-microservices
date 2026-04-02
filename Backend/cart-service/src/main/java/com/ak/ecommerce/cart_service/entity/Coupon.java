package com.ak.ecommerce.cart_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {

    @Id
    private String code;

    private String name;

    // 0..100
    private Integer discountPercent;

    private Boolean active;
}

