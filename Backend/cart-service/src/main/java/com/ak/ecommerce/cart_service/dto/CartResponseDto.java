package com.ak.ecommerce.cart_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CartResponseDto {
    private Long id;
    private String userId;

    private Double amount;
    private Double totalAmount;

    private String couponCode;
    private String couponName;

    private List<CartItemDto> cartItems;
}

