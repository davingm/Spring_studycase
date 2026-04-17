package com.kinna.demo.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class CreateCategoryRequest {
    @NotBlank(message = "Nama kategori wajib diisi")
    private String name;
    
}
