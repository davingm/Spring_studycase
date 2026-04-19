package com.kinna.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.Category;
import com.kinna.demo.service.CategoryService;
import com.kinna.demo.request.CreateCategoryRequest;
import com.kinna.demo.request.UpdateCategoryRequest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<WebResponse<Category>> create(@Valid @RequestBody CreateCategoryRequest request) {
        Category category = categoryService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(WebResponse.<Category>builder()
                .status("Success")
                .message("Kategori berhasil ditambahkan")
                .data(category)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<Category>> update(@PathVariable Long id,
            @Valid @RequestBody UpdateCategoryRequest request) {
        Category category = categoryService.update(id, request);
        return ResponseEntity.ok(WebResponse.<Category>builder()
                .status("Success")
                .message("Kategori berhasil diperbarui")
                .data(category)
                .build());
    }

    @GetMapping
    public ResponseEntity<WebResponse<List<Category>>> getAll() {
        List<Category> categories = categoryService.getAll();
        return ResponseEntity.ok(WebResponse.<List<Category>>builder()
                .status("Success")
                .message("Berhasil mengambil data kategori")
                .data(categories)
                .build());
    }
}
