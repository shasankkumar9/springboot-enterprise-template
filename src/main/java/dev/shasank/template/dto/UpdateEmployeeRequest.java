package dev.shasank.template.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UpdateEmployeeRequest(
        @NotBlank(message = "Name is required") String name,
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required") String email,
        @NotBlank(message = "Department is required") String department
) {
}
