package dev.shasank.template.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "JWT authentication response")
public record LoginResponse(
		@Schema(example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTcyMDE3OTY4MCwiZXhwIjoxNzIwMTgzMjgwfQ.signature")
		String token,
		@Schema(example = "Bearer")
		String tokenType,
		@Schema(example = "3600000")
		long expiresInMillis
) {
}
