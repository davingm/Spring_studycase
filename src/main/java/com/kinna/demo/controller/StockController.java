package com.kinna.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.WarehouseStock;
import com.kinna.demo.request.StockInRequest;
import com.kinna.demo.service.StockService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @PostMapping("/in")
    public ResponseEntity<WebResponse<WarehouseStock>> stockIn(@Valid @RequestBody StockInRequest request) {
        WarehouseStock warehouseStock = stockService.stockIn(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(WebResponse.<WarehouseStock>builder()
                .status("Success")
                .message("Stok masuk berhasil dicatat")
                .data(warehouseStock)
                .build());
    }
}
