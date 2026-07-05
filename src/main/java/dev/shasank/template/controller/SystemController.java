package dev.shasank.template.controller;

import dev.shasank.template.dto.ApiHealthResponse;
import dev.shasank.template.dto.ApiVersionResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SystemController {

    @GetMapping("/health")
    @SecurityRequirements
    @Operation(summary = "Application health", description = "Portfolio health endpoint for quick runtime checks.")
    @ApiResponse(responseCode = "200", description = "Application is reachable")
    public ResponseEntity<ApiHealthResponse> getHealth() {
        return ResponseEntity.ok(new ApiHealthResponse(
                "UP",
                "springboot-enterprise-template",
                "1.0.0"
        ));
    }

    @GetMapping("/version")
    @SecurityRequirements
    @Operation(summary = "Application version", description = "Returns starter version metadata used in demos and portfolio showcases.")
    @ApiResponse(responseCode = "200", description = "Version metadata returned")
    public ResponseEntity<ApiVersionResponse> getVersion() {
        return ResponseEntity.ok(new ApiVersionResponse(
                "springboot-enterprise-template",
                "1.0.0",
                "25",
                "4.x"
        ));
    }
}
