
package com.smartstock.backend.dto.response;

import java.time.OffsetDateTime;

public record CategoryResponse(
    Long id,
    String name,
    String description,
    OffsetDateTime createdAt
) {
}
