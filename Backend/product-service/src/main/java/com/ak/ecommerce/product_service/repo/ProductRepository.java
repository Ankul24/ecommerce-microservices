package com.ak.ecommerce.product_service.repo;

import com.ak.ecommerce.product_service.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long id);
    List<Product> findByNameContainingIgnoreCase(String title);
    List<Product> findAllByCategory_NameIgnoreCase(String name);
}
