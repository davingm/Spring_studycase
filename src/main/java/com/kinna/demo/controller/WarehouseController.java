package com.kinna.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.Warehouse;
import com.kinna.demo.request.CreateWarehouseRequest;
import com.kinna.demo.request.UpdateWarehouseRequest;
import com.kinna.demo.service.WarehouseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<WebResponse<Warehouse>> create(@Valid @RequestBody CreateWarehouseRequest request) {
        Warehouse warehouse = warehouseService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(WebResponse.<Warehouse>builder()
                .status("Success")
                .message("Gudang berhasil ditambahkan")
                .data(warehouse)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<Warehouse>> update(@PathVariable Long id, 
            @Valid @RequestBody UpdateWarehouseRequest request) {
        Warehouse warehouse = warehouseService.update(id, request);
        return ResponseEntity.ok(WebResponse.<Warehouse>builder()
                .status("Success")
                .message("Gudang berhasil diperbarui")
                .data(warehouse)
                .build());
    }
}

