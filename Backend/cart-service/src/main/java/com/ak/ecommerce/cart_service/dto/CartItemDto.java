package com.ak.ecommerce.cart_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItemDto {
    private Long productId;
    private String productName;
    private Double price;
    private Integer quantity;
    private byte[] returnedImage;
}

