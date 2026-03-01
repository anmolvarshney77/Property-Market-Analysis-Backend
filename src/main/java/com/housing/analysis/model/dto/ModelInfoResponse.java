package com.housing.analysis.model.dto;

import java.util.List;
import java.util.Map;

public record ModelInfoResponse(
        String modelType,
        List<String> features,
        Map<String, Double> coefficients,
        Map<String, Object> metrics
) {}
