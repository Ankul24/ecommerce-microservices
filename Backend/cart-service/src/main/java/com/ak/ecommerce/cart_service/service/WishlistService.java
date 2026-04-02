package com.ak.ecommerce.cart_service.service;

import com.ak.ecommerce.cart_service.client.ProductClient;
import com.ak.ecommerce.cart_service.dto.WishlistItemDto;
import com.ak.ecommerce.cart_service.dto.WishlistResponseDto;
import com.ak.ecommerce.cart_service.entity.Wishlist;
import com.ak.ecommerce.cart_service.entity.WishlistItem;
import com.ak.ecommerce.cart_service.repo.WishlistRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final ProductClient productClient;

    public WishlistService(WishlistRepository wishlistRepository, ProductClient productClient) {
        this.wishlistRepository = wishlistRepository;
        this.productClient = productClient;
    }

    @Transactional
    public WishlistResponseDto addToWishlist(String userId, Long productId) {
        Wishlist wishlist = wishlistRepository.findByUserId(userId).orElseGet(() -> {
            Wishlist w = new Wishlist();
            w.setUserId(userId);
            return wishlistRepository.save(w);
        });

        // Check if product already exists in wishlist
        boolean exists = wishlist.getItems().stream()
                .anyMatch(item -> Objects.equals(item.getProductId(), productId));

        if (exists) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product already in wishlist");
        }

        WishlistItem item = new WishlistItem();
        item.setWishlist(wishlist);
        item.setProductId(productId);
        wishlist.getItems().add(item);

        Wishlist saved = wishlistRepository.save(wishlist);
        return toResponse(saved);
    }

    @Transactional
    public WishlistResponseDto getWishlist(String userId) {
        Wishlist wishlist = wishlistRepository.findByUserId(userId).orElseGet(() -> {
            Wishlist w = new Wishlist();
            w.setUserId(userId);
            return wishlistRepository.save(w);
        });
        return toResponse(wishlist);
    }

    @Transactional
    public void removeFromWishlist(String userId, Long productId) {
        Wishlist wishlist = wishlistRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Wishlist not found"));

        WishlistItem item = wishlist.getItems().stream()
                .filter(i -> Objects.equals(i.getProductId(), productId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found in wishlist"));

        wishlist.getItems().remove(item);
        wishlistRepository.save(wishlist);
    }

    private WishlistResponseDto toResponse(Wishlist wishlist) {
        List<WishlistItemDto> items = new ArrayList<>();
        for (WishlistItem wi : wishlist.getItems()) {
            ProductClient.ProductDto product = productClient.getProduct(wi.getProductId());
            if (product != null) {
                items.add(WishlistItemDto.builder()
                        .productId(wi.getProductId())
                        .productName(product.getName())
                        .productDescription(product.getDescription())
                        .price(product.getPrice())
                        .returnedImg(product.getImage() != null ? 
                            java.util.Base64.getEncoder().encodeToString(product.getImage()) : null)
                        .build());
            }
        }

        return WishlistResponseDto.builder()
                .id(wishlist.getId())
                .userId(wishlist.getUserId())
                .items(items)
                .build();
    }
}
