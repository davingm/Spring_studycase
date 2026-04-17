package com.kinna.demo.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransferRequest {

    @NotBlank(message = "SKU Code wajib diisi")
    @JsonProperty("sku_code")
    private String skuCode;

    @NotNull(message = "From warehouse id wajib diisi")
    @JsonProperty("from_warehouse_id")
    private Long fromWarehouseId;

    @NotNull(message = "To warehouse id wajib diisi")
    @JsonProperty("to_warehouse_id")
    private Long toWarehouseId;

    @NotNull(message = "Quantity wajib diisi")
    @Min(value = 1, message = "Quantity harus lebih dari 0")
    private Integer quantity;
}
