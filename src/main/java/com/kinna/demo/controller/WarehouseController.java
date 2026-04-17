package com.kinna.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.Warehouse;
import com.kinna.demo.request.CreateWarehouseRequest;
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
}

