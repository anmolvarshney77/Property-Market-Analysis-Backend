package com.housing.analysis.model;

import jakarta.persistence.*;

@Entity
@Table(name = "properties")
public class Property {

    @Id
    private Long id;

    @Column(name = "square_footage", nullable = false)
    private Double squareFootage;

    @Column(nullable = false)
    private Integer bedrooms;

    @Column(nullable = false)
    private Double bathrooms;

    @Column(name = "year_built", nullable = false)
    private Integer yearBuilt;

    @Column(name = "lot_size", nullable = false)
    private Double lotSize;

    @Column(name = "distance_to_city_center", nullable = false)
    private Double distanceToCityCenter;

    @Column(name = "school_rating", nullable = false)
    private Double schoolRating;

    @Column(nullable = false)
    private Double price;

    public Property() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getSquareFootage() { return squareFootage; }
    public void setSquareFootage(Double squareFootage) { this.squareFootage = squareFootage; }
    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    public Double getBathrooms() { return bathrooms; }
    public void setBathrooms(Double bathrooms) { this.bathrooms = bathrooms; }
    public Integer getYearBuilt() { return yearBuilt; }
    public void setYearBuilt(Integer yearBuilt) { this.yearBuilt = yearBuilt; }
    public Double getLotSize() { return lotSize; }
    public void setLotSize(Double lotSize) { this.lotSize = lotSize; }
    public Double getDistanceToCityCenter() { return distanceToCityCenter; }
    public void setDistanceToCityCenter(Double distanceToCityCenter) { this.distanceToCityCenter = distanceToCityCenter; }
    public Double getSchoolRating() { return schoolRating; }
    public void setSchoolRating(Double schoolRating) { this.schoolRating = schoolRating; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
