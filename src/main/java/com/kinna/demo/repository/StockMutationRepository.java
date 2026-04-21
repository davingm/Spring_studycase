package com.kinna.demo.repository;

import com.kinna.demo.model.StockMutation;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StockMutationRepository extends JpaRepository<StockMutation, Long> {
    
    
    @Modifying
    @Transactional
    @Query("UPDATE StockMutation sm SET sm.product = null WHERE sm.product.id = :productId")
    void nullifyProductReference(@Param("productId") Long productId);
}
