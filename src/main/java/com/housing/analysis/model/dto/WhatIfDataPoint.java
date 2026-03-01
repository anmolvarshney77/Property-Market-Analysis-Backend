package com.housing.analysis.model.dto;

public record WhatIfDataPoint(
        double featureValue,
        double predictedPrice
) {}
