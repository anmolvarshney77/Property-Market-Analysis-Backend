package com.housing.analysis.specification;

import com.housing.analysis.model.Property;
import org.springframework.data.jpa.domain.Specification;

public final class PropertySpecification {

    private PropertySpecification() {}

    public static Specification<Property> minPrice(Double minPrice) {
        return (root, query, cb) -> minPrice == null ? null : cb.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    public static Specification<Property> maxPrice(Double maxPrice) {
        return (root, query, cb) -> maxPrice == null ? null : cb.lessThanOrEqualTo(root.get("price"), maxPrice);
    }

    public static Specification<Property> bedroomCount(Integer bedrooms) {
        return (root, query, cb) -> bedrooms == null ? null : cb.equal(root.get("bedrooms"), bedrooms);
    }

    public static Specification<Property> minSqft(Double minSqft) {
        return (root, query, cb) -> minSqft == null ? null : cb.greaterThanOrEqualTo(root.get("squareFootage"), minSqft);
    }

    public static Specification<Property> maxSqft(Double maxSqft) {
        return (root, query, cb) -> maxSqft == null ? null : cb.lessThanOrEqualTo(root.get("squareFootage"), maxSqft);
    }

    public static Specification<Property> buildFilter(
            Double minPrice, Double maxPrice, Integer bedrooms, Double minSqft, Double maxSqft) {
        return Specification.where(minPrice(minPrice))
                .and(maxPrice(maxPrice))
                .and(bedroomCount(bedrooms))
                .and(minSqft(minSqft))
                .and(maxSqft(maxSqft));
    }
}
