package com.ak.ecommerce.cart_service.dto;

import lombok.Data;

@Data
public class AddToCartRequest {
    private Long productId;
    private String userId;
}

