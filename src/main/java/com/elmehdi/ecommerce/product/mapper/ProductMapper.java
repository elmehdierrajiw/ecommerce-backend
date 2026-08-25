package com.elmehdi.ecommerce.product.mapper;

import com.elmehdi.ecommerce.product.dto.ProductRequest;
import com.elmehdi.ecommerce.product.dto.ProductResponse;
import com.elmehdi.ecommerce.product.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductRequest request) {
        return new Product(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock()
        );
    }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock()
        );
    }
}