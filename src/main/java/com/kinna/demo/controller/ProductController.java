package com.kinna.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.Product;
import com.kinna.demo.request.CreateProductRequest;
import com.kinna.demo.request.UpdateProductRequest;
import com.kinna.demo.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<WebResponse<Product>> create(@Valid @RequestBody CreateProductRequest request) {
        Product product = productService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(WebResponse.<Product>builder()
                .status("Success")
                .message("Produk berhasil ditambahkan")
                .data(product)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<Product>> update(@PathVariable Long id,
            @Valid @RequestBody UpdateProductRequest request) {
        Product product = productService.update(id, request);
        return ResponseEntity.ok(WebResponse.<Product>builder()
                .status("Success")
                .message("Produk berhasil diperbarui")
                .data(product)
                .build());
    }

    @PutMapping("/restore/{id}")
    public ResponseEntity<WebResponse<Product>> restore(@PathVariable Long id) {
        Product product = productService.restore(id);
        return ResponseEntity.ok(WebResponse.<Product>builder()
                .status("Success")
                .message("Produk berhasil dipulihkan")
                .data(product)
                .build());
    }

    @PutMapping("/delete/{id}")
    public ResponseEntity<WebResponse<Product>> softDelete(@PathVariable Long id) {
        Product product = productService.softDelete(id);
        return ResponseEntity.ok(WebResponse.<Product>builder()
                .status("Success")
                .message("Produk berhasil di-soft delete")
                .data(product)
                .build());
    }
}
