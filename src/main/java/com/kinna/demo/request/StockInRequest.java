package com.kinna.demo.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StockInRequest {
    @NotNull(message = "Product id wajib diisi")
    private Long productId;

    @NotNull(message = "Warehouse id wajib diisi")
    private Long warehouseId;

    @NotNull(message = "Quantity wajib diisi")
    @Min(value = 1, message = "Quantity harus lebih dari 0")
    private Integer quantity;
}
