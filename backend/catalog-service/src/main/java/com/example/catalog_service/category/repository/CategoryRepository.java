package com.example.catalog_service.category.repository;

import com.example.catalog_service.category.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<UUID, Category> {
}
