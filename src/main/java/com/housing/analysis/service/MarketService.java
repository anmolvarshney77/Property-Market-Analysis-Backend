package com.housing.analysis.service;

import com.housing.analysis.model.Property;
import com.housing.analysis.model.dto.*;
import com.housing.analysis.repository.PropertyRepository;
import com.housing.analysis.specification.PropertySpecification;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MarketService {

    private final PropertyRepository repository;

    public MarketService(PropertyRepository repository) {
        this.repository = repository;
    }

    @Cacheable("marketStats")
    public StatisticsResponse getStatistics() {
        List<Property> all = repository.findAll();
        OverallStats overall = computeOverall(all);
        List<GroupStats> byBedrooms = computeGroupStats(all, p -> String.valueOf(p.getBedrooms()));
        List<GroupStats> byDecade = computeGroupStats(all, p -> {
            int decade = (p.getYearBuilt() / 10) * 10;
            return decade + "s";
        });
        return new StatisticsResponse(overall, byBedrooms, byDecade);
    }

    public Page<PropertyDTO> getProperties(
            int page, int size, String sortBy, String sortDir,
            Double minPrice, Double maxPrice, Integer bedrooms,
            Double minSqft, Double maxSqft) {

        Sort sort = "desc".equalsIgnoreCase(sortDir)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Specification<Property> spec = PropertySpecification.buildFilter(
                minPrice, maxPrice, bedrooms, minSqft, maxSqft);

        return repository.findAll(spec, PageRequest.of(page, size, sort))
                .map(this::toDTO);
    }

    public List<Property> getFilteredProperties(
            Double minPrice, Double maxPrice, Integer bedrooms,
            Double minSqft, Double maxSqft) {

        Specification<Property> spec = PropertySpecification.buildFilter(
                minPrice, maxPrice, bedrooms, minSqft, maxSqft);
        return repository.findAll(spec, Sort.by("id"));
    }

    private OverallStats computeOverall(List<Property> properties) {
        if (properties.isEmpty()) {
            return new OverallStats(0, 0, 0, 0, 0);
        }
        DoubleSummaryStatistics stats = properties.stream()
                .mapToDouble(Property::getPrice)
                .summaryStatistics();
        double median = computeMedian(properties.stream().map(Property::getPrice).sorted().toList());
        return new OverallStats(
                Math.round(stats.getAverage() * 100.0) / 100.0,
                stats.getMin(), stats.getMax(), median, stats.getCount());
    }

    private List<GroupStats> computeGroupStats(List<Property> properties, java.util.function.Function<Property, String> classifier) {
        return properties.stream()
                .collect(Collectors.groupingBy(classifier))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> {
                    DoubleSummaryStatistics s = e.getValue().stream()
                            .mapToDouble(Property::getPrice).summaryStatistics();
                    return new GroupStats(e.getKey(),
                            Math.round(s.getAverage() * 100.0) / 100.0,
                            s.getMin(), s.getMax(), s.getCount());
                })
                .toList();
    }

    private double computeMedian(List<Double> sorted) {
        int n = sorted.size();
        if (n == 0) return 0;
        return n % 2 == 0
                ? (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0
                : sorted.get(n / 2);
    }

    private PropertyDTO toDTO(Property p) {
        return new PropertyDTO(p.getId(), p.getSquareFootage(), p.getBedrooms(),
                p.getBathrooms(), p.getYearBuilt(), p.getLotSize(),
                p.getDistanceToCityCenter(), p.getSchoolRating(), p.getPrice());
    }
}
