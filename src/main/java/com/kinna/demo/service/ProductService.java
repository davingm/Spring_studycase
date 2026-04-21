package com.kinna.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kinna.demo.exception.NotFoundException;
import com.kinna.demo.exception.ValidasiException;
import com.kinna.demo.model.Category;
import com.kinna.demo.model.Product;
import com.kinna.demo.repository.CategoryRepository;
import com.kinna.demo.repository.ProductRepository;
import com.kinna.demo.request.CreateProductRequest;
import com.kinna.demo.request.UpdateProductRequest;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final com.kinna.demo.repository.WarehouseStockRepository warehouseStockRepository;
    private final com.kinna.demo.repository.StockMutationRepository stockMutationRepository;

    @Transactional
    public Product create(CreateProductRequest request) {
        productRepository.findBySkuCode(request.getSkuCode())
                .ifPresent(product -> {
                    throw new ValidasiException("SKU code " + request.getSkuCode() + " sudah digunakan");
                });

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category", request.getCategoryId()));

        Product product = new Product();
        product.setSkuCode(request.getSkuCode());
        product.setName(request.getName().toLowerCase());
        product.setPrice(request.getPrice());
        product.setCategory(category);
        product.setIsActive(true);

        return productRepository.save(product);
    }

    @Transactional
    public Product update(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product", id));

        productRepository.findBySkuCode(request.getSkuCode())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new ValidasiException("SKU code " + request.getSkuCode() + " sudah digunakan");
                });

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category", request.getCategoryId()));

        product.setSkuCode(request.getSkuCode());
        product.setName(request.getName().toLowerCase());
        product.setPrice(request.getPrice());
        product.setCategory(category);

        return productRepository.save(product);
    }

    @Transactional
    public Product restore(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product", id));

        product.setIsActive(true);
        return productRepository.save(product);
    }

    @Transactional
    public Product softDelete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product", id));

        product.setIsActive(false);
        return productRepository.save(product);
    }

    @Transactional(readOnly = true)
    public List<com.kinna.demo.model.WarehouseStock> getLowStock() {
        return warehouseStockRepository.findLowStock();
    }

    @Transactional(readOnly = true)
    public Integer getStockSummary(String skuCode) {
        Product product = productRepository.findBySkuCode(skuCode)
                .orElseThrow(() -> new NotFoundException("Product", skuCode));
        if (!product.getIsActive()) {
            throw new ValidasiException("Produk dengan SKU " + skuCode + " sudah tidak aktif (soft deleted)");
        }
        
        Integer summary = warehouseStockRepository.getStockSummary(skuCode);
        return summary != null ? summary : 0;
    }

    // Hard Delete 
    @Transactional
    public void hardDelete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product", id));

        if (product.getIsActive()) {
            throw new ValidasiException("Produk harus di-soft delete terlebih dahulu sebelum dapat dihapus permanen");
        }

        stockMutationRepository.nullifyProductReference(product.getId());
        warehouseStockRepository.deleteByProductId(product.getId());
        productRepository.delete(product);
    }
}

      