package com.kinna.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kinna.demo.exception.NotFoundException;
import com.kinna.demo.exception.ValidasiException;
import com.kinna.demo.model.Warehouse;
import com.kinna.demo.repository.WarehouseRepository;
import com.kinna.demo.request.CreateWarehouseRequest;
import com.kinna.demo.request.UpdateWarehouseRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    @Transactional
    public Warehouse create(CreateWarehouseRequest request) {
        warehouseRepository.findByCode(request.getCode())
                .ifPresent(warehouse -> {
                    throw new ValidasiException("Kode gudang " + request.getCode() + " sudah digunakan");
                });

        Warehouse warehouse = new Warehouse();
        warehouse.setCode(request.getCode());
        warehouse.setName(request.getName());
        return warehouseRepository.save(warehouse);
    }
    

    @Transactional
    public Warehouse update(Long id, UpdateWarehouseRequest request) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new com.kinna.demo.exception.NotFoundException("Warehouse", id));

        warehouseRepository.findByCode(request.getCode())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new ValidasiException("Kode gudang " + request.getCode() + " sudah digunakan");
                });

        warehouse.setCode(request.getCode());
        warehouse.setName(request.getName());
        return warehouseRepository.save(warehouse);
    }
}
