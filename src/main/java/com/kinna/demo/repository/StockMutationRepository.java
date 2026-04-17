package com.kinna.demo.repository;

import com.kinna.demo.model.StockMutation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockMutationRepository extends JpaRepository<StockMutation, Long> {
}
