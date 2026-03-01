package com.housing.analysis.controller;

import com.housing.analysis.model.dto.HealthResponse;
import com.housing.analysis.repository.PropertyRepository;
import com.housing.analysis.service.MlModelClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Health")
public class HealthController {

    private final MlModelClient mlClient;
    private final PropertyRepository repository;

    public HealthController(MlModelClient mlClient, PropertyRepository repository) {
        this.mlClient = mlClient;
        this.repository = repository;
    }

    @GetMapping("/health")
    @Operation(summary = "Service health check")
    public HealthResponse health() {
        long count = repository.count();
        return new HealthResponse(
                "healthy",
                mlClient.isHealthy(),
                count > 0,
                count
        );
    }
}
