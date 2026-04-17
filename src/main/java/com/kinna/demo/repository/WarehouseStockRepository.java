package com.kinna.demo.repository;

import com.kinna.demo.model.WarehouseStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WarehouseStockRepository extends JpaRepository<WarehouseStock, Long> {
    Optional<WarehouseStock> findByProductIdAndWarehouseId(Long productId, Long warehouseId);
    
    @org.springframework.data.jpa.repository.Query("SELECT ws FROM WarehouseStock ws WHERE ws.stock < 10 AND ws.product.isActive = true")
    java.util.List<WarehouseStock> findLowStock();

    @org.springframework.data.jpa.repository.Query("SELECT SUM(ws.stock) FROM WarehouseStock ws WHERE ws.product.skuCode = :skuCode AND ws.product.isActive = true")
    Integer getStockSummary(@org.springframework.data.repository.query.Param("skuCode") String skuCode);
}
