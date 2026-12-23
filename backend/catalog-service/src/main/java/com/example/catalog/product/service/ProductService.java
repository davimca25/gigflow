package com.example.catalog.product.service;

import com.example.catalog.category.domain.Category;
import com.example.catalog.category.exception.CategoryNotFoundException;
import com.example.catalog.category.repository.CategoryRepository;
import com.example.catalog.product.domain.Product;
import com.example.catalog.product.dto.ProductRequest;
import com.example.catalog.product.dto.ProductResponse;
import com.example.catalog.product.exception.InvalidProductNameException;
import com.example.catalog.product.exception.ProductAlreadyExistsException;
import com.example.catalog.product.repository.ProductRepository;
import com.example.catalog.shared.util.SlugUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public ProductResponse create(ProductRequest productRequest, UUID supplierId) {

        String name = productRequest.name().trim();
        String slug = SlugUtils.toSlug(name);

        if (slug.isBlank()) {
            throw new InvalidProductNameException("Invalid product name.");
        }

        if (productRepository.existsBySlug(slug)) {
            throw new ProductAlreadyExistsException("Product already exists.");
        }

        Category category = categoryRepository.findById(productRequest.categoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found."));

        Product product = Product.create(
                name,
                slug,
                productRequest.description(),
                category,
                supplierId,
                productRequest.startingPrice(),
                productRequest.exportsData()
        );

        try {
            Product savedProduct = productRepository.saveAndFlush(product);
            return ProductResponse.from(savedProduct);
        } catch (DataIntegrityViolationException e) {
            throw new ProductAlreadyExistsException("Product already exists.");
        }
    }
}
