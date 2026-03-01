package com.housing.analysis.model.dto;

public record OverallStats(
        double avg,
        double min,
        double max,
        double median,
        long count
) {}
