package com.ak.ecommerce.product_service.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ProductDto {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Long categoryId;
}
