package com.ak.ecommerce.order_service.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class CartClient {

    private final RestTemplate restTemplate;

    public CartClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CartDto getCart(String userId) {
        return restTemplate.getForObject("http://cart-service/api/customer/cart/{userId}", CartDto.class, userId);
    }

    public void clearCart(String userId) {
        restTemplate.exchange("http://cart-service/api/customer/cart/{userId}", HttpMethod.DELETE, null, Void.class, userId);
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CartItemDto {
        private Long productId;
        private String productName;
        private Double price;
        private Integer quantity;
        private byte[] returnedImage;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CartDto {
        private Long id;
        private String userId;
        private Double amount;
        private Double totalAmount;
        private String couponCode;
        private String couponName;
        private List<CartItemDto> cartItems;
    }
}

