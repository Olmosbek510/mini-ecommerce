package com.ventionteams.miniecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @Email(message = "Email must be valid") String email,
        @NotBlank(message = "Password is required") String password
) {
}