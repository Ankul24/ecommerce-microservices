package com.ak.ecommerce.order_service.controller;

import com.ak.ecommerce.order_service.dto.OrderResponseDto;
import com.ak.ecommerce.order_service.entity.OrderStatus;
import com.ak.ecommerce.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminOrderController {

    private final OrderService orderService;

    public AdminOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/placedOrders")
    public List<OrderResponseDto> placedOrders() {
        return orderService.getAllOrders();
    }

    @PutMapping("/order/{orderId}/{status}")
    public OrderResponseDto changeStatus(@PathVariable Long orderId, @PathVariable String status) {
        return orderService.changeStatus(orderId, OrderStatus.valueOf(status.toUpperCase()));
    }

    @GetMapping("/order/analytics")
    public Map<OrderStatus, Long> analytics() {
        return orderService.analytics();
    }
}

