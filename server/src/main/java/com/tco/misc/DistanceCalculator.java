package com.tco.misc; 

public interface DistanceCalculator {
    public void between(GeographicCoordinate placeOne, GeographicCoordinate placeTwo, float earthRadius); 
}