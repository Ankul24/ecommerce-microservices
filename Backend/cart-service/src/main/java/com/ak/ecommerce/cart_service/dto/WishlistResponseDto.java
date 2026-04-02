package com.ak.ecommerce.cart_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class WishlistResponseDto {
    private Long id;
    private String userId;
    private List<WishlistItemDto> items;
}
