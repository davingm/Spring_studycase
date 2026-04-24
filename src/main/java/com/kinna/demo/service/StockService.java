package com.kinna.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kinna.demo.exception.NotFoundException;
import com.kinna.demo.exception.ValidasiException;
import com.kinna.demo.model.Product;
import com.kinna.demo.model.StockMutation;
import com.kinna.demo.model.Warehouse;
import com.kinna.demo.model.WarehouseStock;
import com.kinna.demo.repository.ProductRepository;
import com.kinna.demo.repository.StockMutationRepository;
import com.kinna.demo.repository.WarehouseRepository;
import com.kinna.demo.repository.WarehouseStockRepository;
import com.kinna.demo.request.StockInRequest;
import com.kinna.demo.request.TransferRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockService {
    // Membuat Limit
    private static final int DEFAULT_MUTATION_LIMIT = 5;

    private final WarehouseStockRepository warehouseStockRepository;
    private final StockMutationRepository stockMutationRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;

    @Transactional
    public WarehouseStock stockIn(StockInRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new NotFoundException("Product", request.getProductId()));

        if (Boolean.FALSE.equals(product.getIsActive())) {
            throw new ValidasiException("Produk yang sudah di-soft delete tidak boleh menerima stok");
        }

        Warehouse warehouse = warehouseRepository.findById(request.getWarehouseId())
                .orElseThrow(() -> new NotFoundException("Warehouse", request.getWarehouseId()));

        WarehouseStock warehouseStock = warehouseStockRepository
                .findByProductIdAndWarehouseId(product.getId(), warehouse.getId())
                .orElseGet(() -> {
                    WarehouseStock newStock = new WarehouseStock();
                    newStock.setProduct(product);
                    newStock.setWarehouse(warehouse);
                    newStock.setStock(0);
                    return newStock;
                });

        warehouseStock.setStock(warehouseStock.getStock() + request.getQuantity());
        WarehouseStock savedStock = warehouseStockRepository.save(warehouseStock);

        StockMutation mutation = new StockMutation();
        mutation.setProduct(product);
        mutation.setFromWarehouse(null);
        mutation.setToWarehouse(warehouse);
        mutation.setQuantity(request.getQuantity());
        mutation.setType("IN");
        mutation.setTimestamp(LocalDateTime.now());
        stockMutationRepository.save(mutation);

        return savedStock;
    }

    @Transactional
    public StockMutation transfer(TransferRequest request) {
        Product product = productRepository.findBySkuCode(request.getSkuCode())
                .orElseThrow(() -> new NotFoundException("Product dengan SKU", request.getSkuCode()));

        if (Boolean.FALSE.equals(product.getIsActive())) {
            throw new ValidasiException("Produk yang sudah di-soft delete tidak boleh ditransfer");
        }

        Warehouse fromWarehouse = warehouseRepository.findById(request.getFromWarehouseId())
                .orElseThrow(() -> new NotFoundException("Gudang Asal", request.getFromWarehouseId()));

        Warehouse toWarehouse = warehouseRepository.findById(request.getToWarehouseId())
                .orElseThrow(() -> new NotFoundException("Gudang Tujuan", request.getToWarehouseId()));

        WarehouseStock fromStock = warehouseStockRepository
                .findByProductIdAndWarehouseId(product.getId(), fromWarehouse.getId())
                .orElseThrow(() -> new ValidasiException("Stok tidak ditemukan di Gudang Asal"));

        if (fromStock.getStock() < request.getQuantity()) {
            throw new ValidasiException("Stok di Gudang Asal tidak mencukupi");
        }

        fromStock.setStock(fromStock.getStock() - request.getQuantity());
        warehouseStockRepository.save(fromStock);

        WarehouseStock toStock = warehouseStockRepository
                .findByProductIdAndWarehouseId(product.getId(), toWarehouse.getId())
                .orElseGet(() -> {
                    WarehouseStock newStock = new WarehouseStock();
                    newStock.setProduct(product);
                    newStock.setWarehouse(toWarehouse);
                    newStock.setStock(0);
                    return newStock;
                });

        toStock.setStock(toStock.getStock() + request.getQuantity());
        warehouseStockRepository.save(toStock);

        StockMutation mutation = new StockMutation();
        mutation.setProduct(product);
        mutation.setFromWarehouse(fromWarehouse);
        mutation.setToWarehouse(toWarehouse);
        mutation.setQuantity(request.getQuantity());
        mutation.setType("TRANSFER");
        mutation.setTimestamp(LocalDateTime.now());

        return stockMutationRepository.save(mutation);
    }

    // logic
    @Transactional(readOnly = true)
    public List<StockMutation> getLatestMutations(String filter) {
        String normalizedFilter = normalizeFilter(filter);
        PageRequest pageable = PageRequest.of(0, DEFAULT_MUTATION_LIMIT);

        return switch (normalizedFilter) {
            case "IN" -> stockMutationRepository.findLatestActiveProductMutationsByType("IN", pageable);
            case "OUT" -> stockMutationRepository.findLatestActiveProductOutgoingMutations(pageable);
            default -> stockMutationRepository.findLatestActiveProductMutations(pageable);
        };
    }

    private String normalizeFilter(String filter) {
        if (filter == null || filter.isBlank()) {
            return "ALL";
        }

        String normalized = filter.trim().toUpperCase(Locale.ROOT);
        if (!normalized.equals("ALL") && !normalized.equals("IN") && !normalized.equals("OUT")) {
            throw new ValidasiException("Filter mutation harus salah satu dari: in, out, atau all");
        }

        return normalized;
    }
}
