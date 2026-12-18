package com.example.catalog_service.category.service;

import com.example.catalog_service.category.domain.Category;
import com.example.catalog_service.category.dto.CategoryRequest;
import com.example.catalog_service.category.dto.CategoryResponse;
import com.example.catalog_service.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryResponse create(CategoryRequest categoryRequest) {
        return new CategoryResponse();
    }

    public CategoryResponse update() {
        return new CategoryResponse();
    }

    public void delete() {

    }
}
