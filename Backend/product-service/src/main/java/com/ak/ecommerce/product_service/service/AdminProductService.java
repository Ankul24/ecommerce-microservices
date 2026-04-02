package com.ak.ecommerce.product_service.service;

import com.ak.ecommerce.product_service.dto.ProductDto;
import com.ak.ecommerce.product_service.entities.Product;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface AdminProductService {

    Product create(ProductDto dto, MultipartFile file) throws IOException;
    Product update(Long id, ProductDto dto, MultipartFile file) throws IOException;
    void delete(Long id);

    List<Product> getAll();
    Product getById(Long id);
    List<Product> search(String title);
    List<Product> getByCategory(Long id);
    // ✅ new
    List<Product> getByCategoryName(String name);
}
