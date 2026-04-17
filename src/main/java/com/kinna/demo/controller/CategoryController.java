package com.kinna.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.kinna.demo.model.Category;
import com.kinna.demo.service.CategoryService;
import lombok.RequiredArgsConstructor;
import com.kinna.demo.request.CreateCategoryRequest;
import com.kinna.demo.request.UpdateCategoryRequest;


@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody CreateCategoryRequest request) {
        Category category = categoryService.create(request);
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable Long id, @RequestBody UpdateCategoryRequest request) {
        Category category = categoryService.update(id, request);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Category> delete(@PathVariable Long id) {
        Category category = categoryService.delete(id);
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}/restore")
    public ResponseEntity<Category> restore(@PathVariable Long id) {
        Category category = categoryService.restore(id);
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}/soft-delete")
    public ResponseEntity<Category> softDelete(@PathVariable Long id) {
        Category category = categoryService.softDelete(id);
        return ResponseEntity.ok(category);
    }
}