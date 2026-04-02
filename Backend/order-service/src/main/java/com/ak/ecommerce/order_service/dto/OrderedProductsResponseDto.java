package com.ak.ecommerce.order_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderedProductsResponseDto {
    private Double orderAmount;
    private List<OrderedProductDto> productDtoList;

    @Data
    @Builder
    public static class OrderedProductDto {
        private Long id;
        private String productName;
        private Double price;
        private Integer quantity;
        private byte[] byteImg;
    }
}

