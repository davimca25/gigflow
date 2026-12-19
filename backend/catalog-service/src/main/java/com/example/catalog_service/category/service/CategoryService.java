package com.example.catalog_service.category.service;

import com.example.catalog_service.category.domain.Category;
import com.example.catalog_service.category.dto.CategoryRequest;
import com.example.catalog_service.category.dto.CategoryResponse;
import com.example.catalog_service.category.exception.CategoryAlreadyExistsException;
import com.example.catalog_service.category.exception.InvalidCategoryNameException;
import com.example.catalog_service.category.repository.CategoryRepository;
import com.example.catalog_service.shared.util.SlugUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional
    public CategoryResponse create(CategoryRequest categoryRequest) {
        String name = categoryRequest.name().trim();
        String slug = SlugUtils.toSlug(name);

        if (slug.isBlank()) {
            throw new InvalidCategoryNameException("Category name must contain letters or numbers");
        }

        if (categoryRepository.existsByName(name) || categoryRepository.existsBySlug(slug)){
            throw new CategoryAlreadyExistsException("Category Already Exists");
        }

        try {
            Category category = categoryRepository.saveAndFlush(Category.create(name, slug));
            return CategoryResponse.from(category);
        } catch (DataIntegrityViolationException e) {
            throw new CategoryAlreadyExistsException("Category Already Exists");
        }
    }

    public void findAll() {
    }

    public void update() {
    }

    public void delete() {

    }
}
