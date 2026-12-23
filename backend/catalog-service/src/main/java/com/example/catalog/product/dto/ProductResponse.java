package com.example.catalog.product.dto;

import com.example.catalog.product.domain.Product;
import com.example.catalog.product.domain.ProductStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        String slug,
        String description,
        String categoryName,
        String categorySlug,
        BigDecimal startingPrice,
        int trialDays,
        boolean sealS2b,
        boolean exportsData,
        ProductStatus status,
        String logoKey,
        Instant createdAt,
        UUID supplierId
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getSlug(),
                product.getDescription(),
                product.getCategory().getName(),
                product.getCategory().getSlug(),
                product.getStartingPrice(),
                product.getTrialDays(),
                product.isSealS2b(),
                product.isExportsData(),
                product.getStatus(),
                product.getLogoKey(),
                product.getCreatedAt(),
                product.getSupplierId()
        );
    }
}
