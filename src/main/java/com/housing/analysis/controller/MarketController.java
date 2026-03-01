package com.housing.analysis.controller;

import com.housing.analysis.model.dto.ModelInfoResponse;
import com.housing.analysis.model.dto.PropertyDTO;
import com.housing.analysis.model.dto.StatisticsResponse;
import com.housing.analysis.service.MarketService;
import com.housing.analysis.service.MlModelClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/market")
@Tag(name = "Market Analysis")
public class MarketController {

    private final MarketService marketService;
    private final MlModelClient mlClient;

    public MarketController(MarketService marketService, MlModelClient mlClient) {
        this.marketService = marketService;
        this.mlClient = mlClient;
    }

    @GetMapping("/statistics")
    @Operation(summary = "Aggregate market statistics with caching")
    public StatisticsResponse getStatistics() {
        return marketService.getStatistics();
    }

    @GetMapping("/properties")
    @Operation(summary = "Paginated, sorted, filtered property listing")
    public Page<PropertyDTO> getProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer bedrooms,
            @RequestParam(required = false) Double minSqft,
            @RequestParam(required = false) Double maxSqft) {
        return marketService.getProperties(page, size, sortBy, sortDir,
                minPrice, maxPrice, bedrooms, minSqft, maxSqft);
    }

    @GetMapping("/model-info")
    @Operation(summary = "Proxy to ML model info endpoint")
    public ModelInfoResponse getModelInfo() {
        return mlClient.getModelInfo();
    }
}
