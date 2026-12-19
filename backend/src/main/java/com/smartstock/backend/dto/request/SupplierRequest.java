
package com.smartstock.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SupplierRequest(

    @NotBlank(message = "Supplier name is required")
    @Size(max = 150, message = "Supplier name must have at most 150 characters")
    String name,

    @NotBlank(message = "Supplier phone is required")
    @Size(max = 30, message = "Supplier phone must have at most 30 characters")
    String phone

) {
}
