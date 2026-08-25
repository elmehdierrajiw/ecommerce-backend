package com.elmehdi.ecommerce.product.repository;

import com.elmehdi.ecommerce.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}