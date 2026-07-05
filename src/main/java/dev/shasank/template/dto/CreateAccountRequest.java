package dev.shasank.template.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Payload to create an account")
public record CreateAccountRequest(
        @Schema(example = "admin")
        @NotBlank(message = "Name is required")
        @Size(max = 120, message = "Name must be at most 120 characters")
        String name,

        @Schema(example = "admin@example.com")
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        @Size(max = 320, message = "Email must be at most 320 characters")
        String email,

        @Schema(example = "Admin User")
        @NotBlank(message = "Display name is required")
        @Size(max = 120, message = "Display name must be at most 120 characters")
        String displayName
) {
}
