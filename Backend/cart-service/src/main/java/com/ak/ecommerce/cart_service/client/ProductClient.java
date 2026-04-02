package com.ak.ecommerce.cart_service.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductClient {

    private final RestTemplate restTemplate;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductDto getProduct(Long id) {
        // Uses service discovery via spring-cloud-loadbalancer
        return restTemplate.getForObject("http://product-service/product/{id}", ProductDto.class, id);
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ProductDto {
        private Long id;
        private String name;
        private String description;
        private Double price;
        private byte[] image;
    }
}

