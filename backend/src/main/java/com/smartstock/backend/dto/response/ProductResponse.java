
package com.smartstock.backend.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record ProductResponse(
    Long id,
    Long categoryId,
    String sku,
    String name,
    String description,
    BigDecimal price,
    Integer quantityOnHand,
    Integer quantityReserved,
    Boolean active,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {
}
