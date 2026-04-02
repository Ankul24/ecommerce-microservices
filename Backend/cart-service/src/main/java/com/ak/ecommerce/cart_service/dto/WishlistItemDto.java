package com.ak.ecommerce.cart_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WishlistItemDto {
    private Long productId;
    private String productName;
    private Double price;
    private String returnedImg;
    private String productDescription;
}
