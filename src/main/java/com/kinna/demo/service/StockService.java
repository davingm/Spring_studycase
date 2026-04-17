package com.kinna.demo.service;

import java.time.LocalDateTime;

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

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockService {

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
}
