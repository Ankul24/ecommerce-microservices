package com.ak.ecommerce.product_service.controller;

import com.ak.ecommerce.product_service.dto.ProductDto;
import com.ak.ecommerce.product_service.entities.Product;
import com.ak.ecommerce.product_service.service.AdminProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/product/admin")
@RequiredArgsConstructor
public class AdminProductController {

    private final AdminProductService adminproductService;

    @PostMapping(consumes = "multipart/form-data")
    public Product create(@RequestPart("productDto") ProductDto productDto,
                          @RequestPart("image") MultipartFile image) throws IOException {
        return adminproductService.create(productDto, image);
    }

    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public Product update(@PathVariable Long id,
                          @RequestPart("productDto") ProductDto productDto,
                          @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {
        return adminproductService.update(id, productDto, image);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        adminproductService.delete(id);
    }
}

