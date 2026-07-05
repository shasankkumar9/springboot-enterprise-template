package dev.shasank.template.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Account response payload")
public record AccountResponse(Long id, String name, String email, String displayName) {
}
