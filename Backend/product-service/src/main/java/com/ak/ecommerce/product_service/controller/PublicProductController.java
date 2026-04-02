package com.ak.ecommerce.product_service.controller;

import com.ak.ecommerce.product_service.entities.Product;
import com.ak.ecommerce.product_service.service.AdminProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class PublicProductController {

    private final AdminProductService adminproductService;

    @GetMapping
    public List<Product> getAll() {
        return adminproductService.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return adminproductService.getById(id);
    }

    @GetMapping("/search/{title}")
    public List<Product> search(@PathVariable String title) {
        return adminproductService.search(title);
    }

    @GetMapping("/category/{id}")
    public List<Product> byCategory(@PathVariable Long id) {
        return adminproductService.getByCategory(id);
    }

    // ✅ NEW API: Filter by category name
    @GetMapping("/category/name/{name}")
    public List<Product> byCategoryName(@PathVariable String name) {
        return adminproductService.getByCategoryName(name);
    }
}

