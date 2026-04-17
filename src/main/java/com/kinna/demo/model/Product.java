package com.kinna.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;    

/** 
 * Product (Data Master Barang)
    id (Long, Primary Key)
    is_active (Boolean)
    sku_code (String, Unique)
    name (String)
    price (Double)
    category_id (Relasi Many-to-One ke Category)
    version (Long, gunakan anotasi @Version untuk Optimistic Locking)
 *  */ 


public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean isActive;
    private String skuCode;
    private String name;
    private Double price;
    private Long categoryId;
    private Long version;
}
