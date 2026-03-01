package com.housing.analysis.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record WhatIfRequest(
        @Valid @NotNull PropertyFeatures baseProperty,
        @NotBlank String varyFeature,
        double minValue,
        double maxValue,
        @Min(2) @Max(100) int steps
) {}
