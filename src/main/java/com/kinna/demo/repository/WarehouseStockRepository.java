package com.kinna.demo.repository;

import com.kinna.demo.model.WarehouseStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseStockRepository extends JpaRepository<WarehouseStock, Long> {
    Optional<WarehouseStock> findByProductIdAndWarehouseId(Long productId, Long warehouseId);
    
    @Query("SELECT ws FROM WarehouseStock ws WHERE ws.stock < 10 AND ws.product.isActive = true")
    List<WarehouseStock> findLowStock();

    @Query("SELECT SUM(ws.stock) FROM WarehouseStock ws WHERE ws.product.id = :productId")
    Integer getTotalStockByProductId(@Param("productId") Long productId);

    @Query("SELECT SUM(ws.stock) FROM WarehouseStock ws WHERE ws.product.skuCode = :skuCode AND ws.product.isActive = true")
    Integer getStockSummary(@Param("skuCode") String skuCode);
    
    void deleteByProductId(Long productId);
}