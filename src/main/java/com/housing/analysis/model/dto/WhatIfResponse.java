package com.housing.analysis.model.dto;

import java.util.List;

public record WhatIfResponse(
        String featureName,
        List<WhatIfDataPoint> dataPoints
) {}
