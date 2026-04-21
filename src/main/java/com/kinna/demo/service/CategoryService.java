package com.kinna.demo.service;

import org.springframework.stereotype.Service;
import com.kinna.demo.model.Category;
import com.kinna.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import com.kinna.demo.exception.NotFoundException;
import com.kinna.demo.request.CreateCategoryRequest;
import com.kinna.demo.request.UpdateCategoryRequest;
import java.util.List;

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

    @Transactional(readOnly = true)
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Transactional
    public void delete(long id){
        Category category = categoryRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Category", id));
        categoryRepository.delete(category);
    } 
}
