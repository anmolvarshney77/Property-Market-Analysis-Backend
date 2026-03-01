package com.housing.analysis.model.dto;

import jakarta.validation.constraints.*;

public record PropertyFeatures(
        @Positive double squareFootage,
        @Min(0) int bedrooms,
        @Min(0) double bathrooms,
        @Min(1800) @Max(2030) int yearBuilt,
        @Positive double lotSize,
        @Min(0) double distanceToCityCenter,
        @Min(0) @Max(10) double schoolRating
) {}
