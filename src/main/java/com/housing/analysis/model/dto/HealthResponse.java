package com.housing.analysis.model.dto;

public record HealthResponse(
        String status,
        boolean mlModelConnected,
        boolean datasetLoaded,
        long propertyCount
) {}
