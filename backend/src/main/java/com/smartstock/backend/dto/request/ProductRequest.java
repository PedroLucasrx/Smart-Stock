
package com.smartstock.backend.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequest(

    @NotNull(message = "Category ID is required")
    Long categoryId,

    @NotBlank(message = "Product SKU is required")
    @Size(max = 50, message = "SKU must have at most 50 characters")
    String sku,

    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name must have at most 150 characters")
    String name,

    String description,

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.00", message = "Price cannot be negative")
    BigDecimal price

) {
}
