package com.example.logging.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank(message = "Task name is required")
        @Size(min = 3, max = 50, message = "Task name must be between 3 and 50 characters")
        String name
) {
}
