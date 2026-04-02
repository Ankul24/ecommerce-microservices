package com.ak.ecommerce.order_service.dto;

import lombok.Data;

@Data
public class PlaceOrderRequest {
    private String userId;
    private String address;
    private String orderDescription;
}

