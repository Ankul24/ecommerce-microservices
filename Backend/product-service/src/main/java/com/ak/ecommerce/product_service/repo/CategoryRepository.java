package com.ak.ecommerce.product_service.repo;

import com.ak.ecommerce.product_service.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
