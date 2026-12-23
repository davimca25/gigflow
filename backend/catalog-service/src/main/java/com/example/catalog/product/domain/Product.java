package com.example.catalog.product.domain;

import com.example.catalog.category.domain.Category;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "slug", nullable = false, unique = true, length = 180)
    private String slug;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "supplier_id", nullable = false)
    private UUID supplierId;

    @Column(name = "starting_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal startingPrice;

    @Column(name = "trial_days", nullable = false)
    private int trialDays = 14;

    @Column(name = "seal_s2b", nullable = false)
    private boolean sealS2b = false;

    @Column(name = "exports_data", nullable = false)
    private boolean exportsData = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProductStatus status;

    @Column(name = "logo_key", length = 255)
    private String logoKey;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public static Product create(
            String name,
            String slug,
            String description,
            Category category,
            UUID supplierId,
            BigDecimal startingPrice,
            boolean exportsData
    ) {
        Product product = new Product();
        product.name = name;
        product.slug = slug;
        product.description = description;
        product.category = category;
        product.supplierId = supplierId;
        product.startingPrice = startingPrice;
        product.exportsData = exportsData;
        product.status = ProductStatus.DRAFT;
        return product;
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
