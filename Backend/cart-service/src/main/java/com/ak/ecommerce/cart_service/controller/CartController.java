package com.ak.ecommerce.cart_service.controller;

import com.ak.ecommerce.cart_service.dto.AddToCartRequest;
import com.ak.ecommerce.cart_service.dto.AddToWishlistRequest;
import com.ak.ecommerce.cart_service.dto.CartResponseDto;
import com.ak.ecommerce.cart_service.dto.WishlistResponseDto;
import com.ak.ecommerce.cart_service.service.CartService;
import com.ak.ecommerce.cart_service.service.WishlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CartController {

    private final CartService cartService;
    private final WishlistService wishlistService;

    public CartController(CartService cartService, WishlistService wishlistService) {
        this.cartService = cartService;
        this.wishlistService = wishlistService;
    }

    @PostMapping("/cart")
    public CartResponseDto addToCart(@RequestBody AddToCartRequest req) {
        return cartService.addToCart(req.getUserId(), req.getProductId());
    }

    @PostMapping("/addition")
    public CartResponseDto increase(@RequestBody AddToCartRequest req) {
        return cartService.increase(req.getUserId(), req.getProductId());
    }

    @PostMapping("/deduction")
    public CartResponseDto decrease(@RequestBody AddToCartRequest req) {
        return cartService.decrease(req.getUserId(), req.getProductId());
    }

    @GetMapping("/cart/{userId}")
    public CartResponseDto getCart(@PathVariable String userId) {
        return cartService.getCart(userId);
    }

    @GetMapping("/coupon/{userId}/{code}")
    public CartResponseDto applyCoupon(@PathVariable String userId, @PathVariable String code) {
        return cartService.applyCoupon(userId, code);
    }

    // Used by order-service checkout flow
    @DeleteMapping("/cart/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable String userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }

    // Wishlist endpoints
    @PostMapping("/wishlist")
    public WishlistResponseDto addToWishlist(@RequestBody AddToWishlistRequest req) {
        return wishlistService.addToWishlist(req.getUserId(), req.getProductId());
    }

    @GetMapping("/wishlist/{userId}")
    public WishlistResponseDto getWishlist(@PathVariable String userId) {
        return wishlistService.getWishlist(userId);
    }

    @DeleteMapping("/wishlist/{userId}/{productId}")
    public ResponseEntity<Void> removeFromWishlist(@PathVariable String userId, @PathVariable Long productId) {
        wishlistService.removeFromWishlist(userId, productId);
        return ResponseEntity.noContent().build();
    }
}

