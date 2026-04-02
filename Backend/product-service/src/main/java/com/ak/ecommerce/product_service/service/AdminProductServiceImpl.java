package com.ak.ecommerce.product_service.service;

import com.ak.ecommerce.product_service.dto.ProductDto;
import com.ak.ecommerce.product_service.entities.Category;
import com.ak.ecommerce.product_service.entities.Product;
import com.ak.ecommerce.product_service.repo.CategoryRepository;
import com.ak.ecommerce.product_service.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminProductServiceImpl implements AdminProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    @Override
    public Product create(ProductDto dto, MultipartFile file) throws IOException {

        Category category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(category);
        product.setImage(file.getBytes());

        return productRepo.save(product);
    }

    @Override
    public Product update(Long id, ProductDto dto, MultipartFile file) throws IOException {

        Product product = getById(id);

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());

        // Update category if categoryId is provided
        if (dto.getCategoryId() != null) {
            Category category = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        if (file != null && !file.isEmpty()) {
            product.setImage(file.getBytes());
        }

        return productRepo.save(product);
    }

    @Override
    public void delete(Long id) {
        productRepo.deleteById(id);
    }

    @Override
    public List<Product> getAll() {
        return productRepo.findAll();
    }

    @Override
    public Product getById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<Product> search(String title) {
        return productRepo.findByNameContainingIgnoreCase(title);
    }

    @Override
    public List<Product> getByCategory(Long id) {
        return productRepo.findByCategoryId(id);
    }

    @Override
    public List<Product> getByCategoryName(String name) {
        return productRepo.findAllByCategory_NameIgnoreCase(name);
    }


}

