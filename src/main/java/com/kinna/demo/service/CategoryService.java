package com.kinna.demo.service;

import org.springframework.stereotype.Service;
import com.kinna.demo.model.Category;
import com.kinna.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import com.kinna.demo.exception.NotFoundException;
import com.kinna.demo.request.CreateCategoryRequest;
import com.kinna.demo.request.UpdateCategoryRequest;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository categoryRepository;

    @Transactional
    public Category create(CreateCategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        return categoryRepository.save(category);
    }

    @Transactional
    public Category update(Long id, UpdateCategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category", id));
        category.setName(request.getName());
        return categoryRepository.save(category);
    }

    @Transactional
    public Category delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category", id));
        categoryRepository.delete(category);
        return category;
    }

    @Transactional
    public Category restore(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category", id));
        categoryRepository.save(category);
        return category;
    }

    @Transactional
    public Category softDelete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category", id));
        category.setIsActive(Boolean.FALSE);
        return categoryRepository.save(category);
    }
}
