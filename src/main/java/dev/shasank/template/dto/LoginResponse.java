package dev.shasank.template.dto;

public record LoginResponse(String token, String tokenType, long expiresInMillis) {
}
