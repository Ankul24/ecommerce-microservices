package com.ak.ecommerce.cart_service.service;

import com.ak.ecommerce.cart_service.client.ProductClient;
import com.ak.ecommerce.cart_service.dto.CartResponseDto;
import com.ak.ecommerce.cart_service.entity.Cart;
import com.ak.ecommerce.cart_service.entity.CartItem;
import com.ak.ecommerce.cart_service.entity.Coupon;
import com.ak.ecommerce.cart_service.repo.CartRepository;
import com.ak.ecommerce.cart_service.repo.CouponRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CouponRepository couponRepository;
    private final ProductClient productClient;

    public CartService(CartRepository cartRepository,
                       CouponRepository couponRepository,
                       ProductClient productClient) {
        this.cartRepository = cartRepository;
        this.couponRepository = couponRepository;
        this.productClient = productClient;
    }

    @Transactional
    public CartResponseDto addToCart(String userId, Long productId) {
        Cart cart = cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart c = new Cart();
            c.setUserId(userId);
            return c;
        });

        CartItem item = cart.getItems().stream()
                .filter(i -> Objects.equals(i.getProductId(), productId))
                .findFirst()
                .orElse(null);

        if (item == null) {
            item = new CartItem();
            item.setCart(cart);
            item.setProductId(productId);
            item.setQuantity(1);
            cart.getItems().add(item);
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }

        Cart saved = cartRepository.save(cart);
        return toResponse(saved);
    }

    @Transactional
    public CartResponseDto increase(String userId, Long productId) {
        return addToCart(userId, productId);
    }

    @Transactional
    public CartResponseDto decrease(String userId, Long productId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> Objects.equals(i.getProductId(), productId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));

        int newQty = item.getQuantity() - 1;
        if (newQty <= 0) {
            cart.getItems().remove(item);
        } else {
            item.setQuantity(newQty);
        }

        Cart saved = cartRepository.save(cart);
        return toResponse(saved);
    }

    @Transactional
    public CartResponseDto getCart(String userId) {
        Cart cart = cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart c = new Cart();
            c.setUserId(userId);
            return cartRepository.save(c);
        });
        return toResponse(cart);
    }

    @Transactional
    public CartResponseDto applyCoupon(String userId, String code) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found"));

        Coupon coupon = couponRepository.findById(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid coupon"));

        if (coupon.getActive() == null || !coupon.getActive()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Coupon is inactive");
        }

        cart.setCouponCode(code);
        Cart saved = cartRepository.save(cart);
        return toResponse(saved);
    }

    @Transactional
    public void clearCart(String userId) {
        cartRepository.deleteByUserId(userId);
    }

    private CartResponseDto toResponse(Cart cart) {
        Coupon coupon = null;
        if (cart.getCouponCode() != null && !cart.getCouponCode().isBlank()) {
            coupon = couponRepository.findById(cart.getCouponCode()).orElse(null);
        }

        double amount = 0d;
        java.util.List<com.ak.ecommerce.cart_service.dto.CartItemDto> items = new java.util.ArrayList<>();
        for (CartItem ci : cart.getItems()) {
            ProductClient.ProductDto p = productClient.getProduct(ci.getProductId());
            double unitPrice = p != null && p.getPrice() != null ? p.getPrice() : 0d;
            amount += unitPrice * ci.getQuantity();

            items.add(com.ak.ecommerce.cart_service.dto.CartItemDto.builder()
                    .productId(ci.getProductId())
                    .productName(p != null ? p.getName() : null)
                    .price(unitPrice)
                    .quantity(ci.getQuantity())
                    .returnedImage(p != null ? p.getImage() : null)
                    .build());
        }

        double discount = 0d;
        if (coupon != null && coupon.getDiscountPercent() != null) {
            discount = amount * (coupon.getDiscountPercent() / 100.0);
        }
        double total = Math.max(0d, amount - discount);

        return CartResponseDto.builder()
                .id(cart.getId())
                .userId(cart.getUserId())
                .amount(amount)
                .totalAmount(total)
                .couponCode(cart.getCouponCode())
                .couponName(coupon != null ? coupon.getName() : null)
                .cartItems(items)
                .build();
    }
}

