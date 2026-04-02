package com.ak.ecommerce.order_service.service;

import com.ak.ecommerce.order_service.client.CartClient;
import com.ak.ecommerce.order_service.dto.OrderResponseDto;
import com.ak.ecommerce.order_service.dto.OrderedProductsResponseDto;
import com.ak.ecommerce.order_service.dto.PlaceOrderRequest;
import com.ak.ecommerce.order_service.entity.CustomerOrder;
import com.ak.ecommerce.order_service.entity.OrderItem;
import com.ak.ecommerce.order_service.entity.OrderStatus;
import com.ak.ecommerce.order_service.repo.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartClient cartClient;

    public OrderService(OrderRepository orderRepository, CartClient cartClient) {
        this.orderRepository = orderRepository;
        this.cartClient = cartClient;
    }

    public CustomerOrder placeOrder(PlaceOrderRequest req) {
        if (req.getUserId() == null || req.getUserId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }

        CartClient.CartDto cart = cartClient.getCart(req.getUserId());
        if (cart == null || cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");
        }

        CustomerOrder order = new CustomerOrder();
        order.setUserId(req.getUserId());
        order.setAddress(req.getAddress());
        order.setOrderDescription(req.getOrderDescription());
        order.setAmount(cart.getAmount());
        order.setTotalAmount(cart.getTotalAmount());
        order.setCouponCode(cart.getCouponCode());
        order.setCouponName(cart.getCouponName());
        order.setStatus(OrderStatus.PLACED);

        for (CartClient.CartItemDto ci : cart.getCartItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProductId(ci.getProductId());
            oi.setProductName(ci.getProductName());
            oi.setPrice(ci.getPrice());
            oi.setQuantity(ci.getQuantity());
            oi.setReturnedImage(ci.getReturnedImage());
            order.getItems().add(oi);
        }

        CustomerOrder saved = orderRepository.save(order);
        cartClient.clearCart(req.getUserId());
        return saved;
    }

    public List<OrderResponseDto> getMyOrders(String userId) {
        return orderRepository.findAllByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(this::toDto)
                .toList();
    }

    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll().stream().map(this::toDto).toList();
    }

    public OrderResponseDto changeStatus(Long orderId, OrderStatus status) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        order.setStatus(status);
        return toDto(orderRepository.save(order));
    }

    public Map<OrderStatus, Long> analytics() {
        Map<OrderStatus, Long> counts = new EnumMap<>(OrderStatus.class);
        for (OrderStatus s : OrderStatus.values()) {
            counts.put(s, 0L);
        }
        for (CustomerOrder o : orderRepository.findAll()) {
            OrderStatus s = o.getStatus() != null ? o.getStatus() : OrderStatus.PLACED;
            counts.put(s, counts.get(s) + 1);
        }
        return counts;
    }

    public OrderedProductsResponseDto getOrderedProducts(Long orderId) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        return OrderedProductsResponseDto.builder()
                .orderAmount(order.getTotalAmount() != null ? order.getTotalAmount() : order.getAmount())
                .productDtoList(order.getItems().stream().map(oi -> OrderedProductsResponseDto.OrderedProductDto.builder()
                        .id(oi.getProductId())
                        .productName(oi.getProductName())
                        .price(oi.getPrice())
                        .quantity(oi.getQuantity())
                        .byteImg(oi.getReturnedImage())
                        .build()).toList())
                .build();
    }

    public OrderResponseDto toDto(CustomerOrder order) {
        String status = order.getStatus() != null ? capitalize(order.getStatus().name()) : "Placed";
        return OrderResponseDto.builder()
                .id(order.getId())
                .trackingId(order.getId())
                .userName(order.getUserId())
                .amount(order.getAmount())
                .orderDescription(order.getOrderDescription())
                .address(order.getAddress())
                .date(order.getCreatedAt())
                .orderStatus(status)
                .build();
    }

    private String capitalize(String enumName) {
        String lower = enumName.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}

