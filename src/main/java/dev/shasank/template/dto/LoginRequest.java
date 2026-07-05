package dev.shasank.template.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Credentials used to request a JWT access token")
public record LoginRequest(
		@Schema(example = "admin")
		@NotBlank(message = "Username is required")
		@Size(max = 120, message = "Username must be at most 120 characters")
		String username,

		@Schema(example = "admin123")
		@NotBlank(message = "Password is required")
		@Size(max = 120, message = "Password must be at most 120 characters")
		String password
) {
}
