package com.kinna.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kinna.demo.dto.WebResponse;
import com.kinna.demo.model.StockMutation;
import com.kinna.demo.model.WarehouseStock;
import com.kinna.demo.request.StockInRequest;
import com.kinna.demo.request.TransferRequest;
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

    @PostMapping("/transfer")
    public ResponseEntity<WebResponse<StockMutation>> transfer(@Valid @RequestBody TransferRequest request) {
        StockMutation mutation = stockService.transfer(request);
        return ResponseEntity.ok(WebResponse.<StockMutation>builder()
                .status("Success")
                .message("Transfer stok berhasil")
                .data(mutation)
                .build());
    }

    @GetMapping("/mutations")
    public ResponseEntity<WebResponse<List<StockMutation>>> getMutations(
            @RequestParam(defaultValue = "all") String filter) {
        List<StockMutation> mutations = stockService.getLatestMutations(filter);
        return ResponseEntity.ok(WebResponse.<List<StockMutation>>builder()
                .status("Success")
                .message("Berhasil mengambil data mutasi stok")
                .data(mutations)
                .build());
    }
}
