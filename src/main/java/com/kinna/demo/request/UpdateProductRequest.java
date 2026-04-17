package com.kinna.demo.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateProductRequest {
    @NotBlank(message = "SKU code tidak boleh kosong")
    private String skuCode;

    @NotBlank(message = "Nama produk tidak boleh kosong")
    private String name;

    @NotNull(message = "Harga wajib diisi")
    @DecimalMin(value = "1000.0", message = "Harga minimal 1000")
    private Double price;

    @NotNull(message = "Category id wajib diisi")
    private Long categoryId;
}
