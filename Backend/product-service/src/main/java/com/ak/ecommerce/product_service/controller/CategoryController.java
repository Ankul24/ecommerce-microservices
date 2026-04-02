package com.ak.ecommerce.product_service.controller;

import com.ak.ecommerce.product_service.dto.CategoryDto;
import com.ak.ecommerce.product_service.entities.Category;
import com.ak.ecommerce.product_service.repo.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product/admin/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository repo;

    @PostMapping
    public Category create(@RequestBody Category category) {
        return repo.save(category);
    }

    @GetMapping
    public List<Category> getAll() {
        return repo.findAll();
    }
}

