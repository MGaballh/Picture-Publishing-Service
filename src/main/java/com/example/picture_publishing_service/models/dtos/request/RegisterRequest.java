package com.example.picture_publishing_service.models.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest (

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 15, message = "username must be between 3 and 15")
        String username,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email formate")
        String email,

        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$",
                message = "Password must contain letters and numbers and be at least 6 characters"
        )
        String password
) {}
