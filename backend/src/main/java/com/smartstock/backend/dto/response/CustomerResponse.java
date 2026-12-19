
package com.smartstock.backend.dto.response;

import java.time.OffsetDateTime;

public record CustomerResponse(
    Long id,
    String name,
    String email,
    String phone,
    String postalCode,
    String street,
    String number,
    String complement,
    String neighborhood,
    String city,
    String state,
    OffsetDateTime createdAt
) {
}
