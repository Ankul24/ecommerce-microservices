package com.ak.ecommerce.order_service.controller;

import com.ak.ecommerce.order_service.dto.PlaceOrderRequest;
import com.ak.ecommerce.order_service.dto.OrderResponseDto;
import com.ak.ecommerce.order_service.dto.OrderedProductsResponseDto;
import com.ak.ecommerce.order_service.entity.CustomerOrder;
import com.ak.ecommerce.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerOrderController {

    private final OrderService orderService;

    public CustomerOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/placedOrder")
    public CustomerOrder placeOrder(@RequestBody PlaceOrderRequest req) {
        return orderService.placeOrder(req);
    }

    @GetMapping("/myOrders/{userId}")
    public List<OrderResponseDto> myOrders(@PathVariable String userId) {
        return orderService.getMyOrders(userId);
    }

    @GetMapping("/ordered-products/{orderId}")
    public OrderedProductsResponseDto orderedProducts(@PathVariable Long orderId) {
        return orderService.getOrderedProducts(orderId);
    }
}

