package com.kinna.demo.repository;

import java.util.List;

import com.kinna.demo.model.StockMutation;

import jakarta.transaction.Transactional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface StockMutationRepository extends JpaRepository<StockMutation, Long> {

        
        
        // Ambil semua yang aktif
    @Query("""
            SELECT sm
            FROM StockMutation sm
            JOIN sm.product p
            WHERE p.isActive = true
            ORDER BY sm.timestamp DESC
            """)
    List<StockMutation> findLatestActiveProductMutations(Pageable pageable);

    // berdasarkan type (IN, OUT, TRANSFER) 
    @Query("""
            SELECT sm 
            FROM StockMutation sm
            JOIN sm.product p
            WHERE p.isActive = true
              AND UPPER(sm.type) = UPPER(:type)  
            ORDER BY sm.timestamp DESC
            """)
    List<StockMutation> findLatestActiveProductMutationsByType(@Param("type") String type, Pageable pageable);

    // ambil mutasi selain type in 
    @Query("""
            SELECT sm
            FROM StockMutation sm
            JOIN sm.product p
            WHERE p.isActive = true
              AND UPPER(sm.type) <> 'IN'
            ORDER BY sm.timestamp DESC
            """)
    List<StockMutation> findLatestActiveProductOutgoingMutations(Pageable pageable);

    
    // untuk mematikan product yang sudah di hapus 
    @Modifying
    @Transactional
    @Query("UPDATE StockMutation sm SET sm.product = null WHERE sm.product.id = :productId")
    void nullifyProductReference(@Param("productId") Long productId);
}
