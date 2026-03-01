package com.housing.analysis.model.dto;

public record GroupStats(
        String group,
        double avg,
        double min,
        double max,
        long count
) {}
