package com.kinna.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.Product;
import com.kinna.demo.model.WarehouseStock;
import com.kinna.demo.request.CreateProductRequest;
import com.kinna.demo.request.UpdateProductRequest;
import com.kinna.demo.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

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

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<String>> hardDelete(@PathVariable Long id) {
        productService.hardDelete(id);
        return ResponseEntity.ok(WebResponse.<String>builder()
                .status("Success")
                .message("Produk berhasil dihapus permanen")
                .data("Product dengan ID " + id + " telah dihapus permanen")
                .build());
    }

    @GetMapping("/low-stock")
    public ResponseEntity<WebResponse<List<WarehouseStock>>> getLowStock() {
        List<WarehouseStock> lowStock = productService.getLowStock();
        return ResponseEntity.ok(WebResponse.<List<WarehouseStock>>builder()
                .status("Success")
                .message("Berhasil mengambil data produk low stock")
                .data(lowStock)
                .build());
    }

    @GetMapping("/{sku}/stock-summary")
    public ResponseEntity<WebResponse<Map<String, Object>>> getStockSummary(@PathVariable String sku) {
        Integer summary = productService.getStockSummary(sku);
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("skuCode", sku);
        responseData.put("totalStock", summary);
        return ResponseEntity.ok(WebResponse.<Map<String, Object>>builder()
                .status("Success")
                .message("Berhasil mengambil summary stok")
                .data(responseData)
                .build());
    }
}
