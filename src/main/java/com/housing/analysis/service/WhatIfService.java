package com.housing.analysis.service;

import com.housing.analysis.model.dto.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class WhatIfService {

    private static final Set<String> VALID_FEATURES = Set.of(
            "squareFootage", "bedrooms", "bathrooms", "yearBuilt",
            "lotSize", "distanceToCityCenter", "schoolRating");

    private final MlModelClient mlClient;

    public WhatIfService(MlModelClient mlClient) {
        this.mlClient = mlClient;
    }

    public WhatIfResponse analyze(WhatIfRequest request) {
        if (!VALID_FEATURES.contains(request.varyFeature())) {
            throw new IllegalArgumentException("Invalid feature: " + request.varyFeature()
                    + ". Must be one of: " + VALID_FEATURES);
        }

        List<Map<String, Object>> instances = new ArrayList<>();
        List<Double> featureValues = new ArrayList<>();

        double step = (request.maxValue() - request.minValue()) / (request.steps() - 1);

        for (int i = 0; i < request.steps(); i++) {
            double value = request.minValue() + step * i;
            featureValues.add(Math.round(value * 100.0) / 100.0);

            Map<String, Object> instance = buildInstance(request.baseProperty());
            instance.put(toSnakeCase(request.varyFeature()), value);
            instances.add(instance);
        }

        List<Double> prices = mlClient.predictBatch(instances);

        List<WhatIfDataPoint> dataPoints = new ArrayList<>();
        for (int i = 0; i < featureValues.size(); i++) {
            dataPoints.add(new WhatIfDataPoint(featureValues.get(i), prices.get(i)));
        }

        return new WhatIfResponse(request.varyFeature(), dataPoints);
    }

    private Map<String, Object> buildInstance(PropertyFeatures f) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("square_footage", f.squareFootage());
        m.put("bedrooms", f.bedrooms());
        m.put("bathrooms", f.bathrooms());
        m.put("year_built", f.yearBuilt());
        m.put("lot_size", f.lotSize());
        m.put("distance_to_city_center", f.distanceToCityCenter());
        m.put("school_rating", f.schoolRating());
        return m;
    }

    private String toSnakeCase(String camelCase) {
        return switch (camelCase) {
            case "squareFootage" -> "square_footage";
            case "bedrooms" -> "bedrooms";
            case "bathrooms" -> "bathrooms";
            case "yearBuilt" -> "year_built";
            case "lotSize" -> "lot_size";
            case "distanceToCityCenter" -> "distance_to_city_center";
            case "schoolRating" -> "school_rating";
            default -> camelCase;
        };
    }
}
