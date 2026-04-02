package com.ak.ecommerce.order_service.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class OrderResponseDto {
    private Long id;
    private Long trackingId;

    private String userName;

    private Double amount;
    private String orderDescription;
    private String address;

    private Instant date;
    private String orderStatus;
}

