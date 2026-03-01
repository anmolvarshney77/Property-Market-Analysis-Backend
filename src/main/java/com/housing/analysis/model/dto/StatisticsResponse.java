package com.housing.analysis.model.dto;

import java.util.List;

public record StatisticsResponse(
        OverallStats overall,
        List<GroupStats> byBedrooms,
        List<GroupStats> byDecade
) {}
