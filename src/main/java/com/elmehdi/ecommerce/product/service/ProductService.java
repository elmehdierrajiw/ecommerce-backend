package com.elmehdi.ecommerce.product.service;

import com.elmehdi.ecommerce.product.dto.ProductRequest;
import com.elmehdi.ecommerce.product.dto.ProductResponse;
import com.elmehdi.ecommerce.product.entity.Product;
import com.elmehdi.ecommerce.product.mapper.ProductMapper;
import com.elmehdi.ecommerce.product.repository.ProductRepository;
import com.elmehdi.ecommerce.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(ProductMapper::toResponse);
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return ProductMapper.toResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product product = ProductMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return ProductMapper.toResponse(savedProduct);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existingProduct.setName(request.getName());
        existingProduct.setDescription(request.getDescription());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setStock(request.getStock());

        Product updatedProduct = productRepository.save(existingProduct);

        return ProductMapper.toResponse(updatedProduct);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }

        productRepository.deleteById(id);
    }
    public Page<ProductResponse> searchProducts(
            String name,
            Pageable pageable
    ) {
        return productRepository
                .findByNameContainingIgnoreCase(name, pageable)
                .map(ProductMapper::toResponse);
    }
}