package com.example.catalog.category.repository;

import com.example.catalog.category.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    boolean existsByName(String name);
    boolean existsBySlug(String slug);

    List<Category> findAllByOrderByNameAsc();
}
