
package com.smartstock.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerRequest(

    @NotBlank(message = "Customer name is required")
    @Size(max = 150, message = "Customer name must have at most 150 characters")
    String name,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 255, message = "Email must have at most 255 characters")
    String email,

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 255, message = "Password must have between 8 and 255 characters")
    String password,

    @NotBlank(message = "Phone is required")
    @Size(max = 30, message = "Phone must have at most 30 characters")
    String phone,

    @NotBlank(message = "Postal code is required")
    @Size(max = 10, message = "Postal code must have at most 10 characters")
    String postalCode,

    @NotBlank(message = "Street is required")
    @Size(max = 150, message = "Street must have at most 150 characters")
    String street,

    @NotBlank(message = "Number is required")
    @Size(max = 20, message = "Number must have at most 20 characters")
    String number,

    @Size(max = 100, message = "Complement must have at most 100 characters")
    String complement,

    @NotBlank(message = "Neighborhood is required")
    @Size(max = 100, message = "Neighborhood must have at most 100 characters")
    String neighborhood,

    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City must have at most 100 characters")
    String city,

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 2, message = "State must have exactly 2 characters")
    String state

) {
}
