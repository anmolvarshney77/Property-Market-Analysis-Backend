package com.housing.analysis.service;

import com.housing.analysis.exception.MlModelUnavailableException;
import com.housing.analysis.model.dto.ModelInfoResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;
import java.util.Map;

@Service
public class MlModelClient {

    private final RestClient restClient;

    public MlModelClient(RestClient mlRestClient) {
        this.restClient = mlRestClient;
    }

    public boolean isHealthy() {
        try {
            restClient.get().uri("/health").retrieve().toBodilessEntity();
            return true;
        } catch (RestClientException e) {
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public List<Double> predictBatch(List<Map<String, Object>> instances) {
        try {
            Map<String, Object> request = Map.of("instances", instances);
            Map<String, Object> response = restClient.post()
                    .uri("/predict/batch")
                    .body(request)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            if (response == null || !response.containsKey("predictions")) {
                throw new MlModelUnavailableException("Invalid response from ML model");
            }

            List<Map<String, Object>> predictions = (List<Map<String, Object>>) response.get("predictions");
            return predictions.stream()
                    .map(p -> ((Number) p.get("predicted_price")).doubleValue())
                    .toList();
        } catch (RestClientException e) {
            throw new MlModelUnavailableException("ML model API unreachable", e);
        }
    }

    public ModelInfoResponse getModelInfo() {
        try {
            return restClient.get()
                    .uri("/model-info")
                    .retrieve()
                    .body(ModelInfoResponse.class);
        } catch (RestClientException e) {
            throw new MlModelUnavailableException("ML model API unreachable", e);
        }
    }
}
