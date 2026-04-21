package com.kinna.demo.repository;

import com.kinna.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySkuCode(String skuCode);
    List<Product> findAllByIsActiveTrue();
    Optional<Product> findByIdAndIsActiveTrue(Long id);

    List<Product> findByIsActiveFalse();
}



