
package com.smartstock.backend.dto.response;

import java.time.OffsetDateTime;

public record SupplierResponse(
    Long id,
    String name,
    String phone,
    OffsetDateTime createdAt
) {
}
