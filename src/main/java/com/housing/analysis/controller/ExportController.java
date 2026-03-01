package com.housing.analysis.controller;

import com.housing.analysis.model.Property;
import com.housing.analysis.service.ExportService;
import com.housing.analysis.service.MarketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/market/export")
@Tag(name = "Data Export")
public class ExportController {

    private final MarketService marketService;
    private final ExportService exportService;

    public ExportController(MarketService marketService, ExportService exportService) {
        this.marketService = marketService;
        this.exportService = exportService;
    }

    @GetMapping("/csv")
    @Operation(summary = "Export filtered properties as CSV download")
    public void exportCsv(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer bedrooms,
            @RequestParam(required = false) Double minSqft,
            @RequestParam(required = false) Double maxSqft,
            HttpServletResponse response) throws Exception {

        List<Property> data = marketService.getFilteredProperties(
                minPrice, maxPrice, bedrooms, minSqft, maxSqft);

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"properties.csv\"");
        exportService.writeCsv(data, response.getOutputStream());
    }

    @GetMapping("/pdf")
    @Operation(summary = "Export filtered properties as PDF download")
    public void exportPdf(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer bedrooms,
            @RequestParam(required = false) Double minSqft,
            @RequestParam(required = false) Double maxSqft,
            HttpServletResponse response) throws Exception {

        List<Property> data = marketService.getFilteredProperties(
                minPrice, maxPrice, bedrooms, minSqft, maxSqft);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"properties.pdf\"");
        exportService.writePdf(data, response.getOutputStream());
    }
}
