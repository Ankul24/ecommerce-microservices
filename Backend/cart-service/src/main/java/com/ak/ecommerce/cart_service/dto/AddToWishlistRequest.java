package com.ak.ecommerce.cart_service.dto;

import lombok.Data;

@Data
public class AddToWishlistRequest {
    private String userId;
    private Long productId;
}
