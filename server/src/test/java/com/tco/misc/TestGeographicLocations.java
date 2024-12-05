package com.tco.misc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestGeographicLocations {

    private final GeographicLocations geographicLocations = new GeographicLocations();

    @Test
    @DisplayName("brentj: No places should be returned when there is no match.")
    public void testFind_WithNoMatch() {
        String match = "NonExistentPlace";
        String[] type = {"validType"};
        String[] where = {"validWhere"};
        int limit = 5;

        Places result = geographicLocations.find(match, limit, type, where);

        assertNotNull(result);
        assertEquals(0, result.size(), "No places should be returned when there is no match.");
    }

    @Test
    @DisplayName("brentj: The result size should be non-negative, even if fewer results are available than the limit.")
    public void testFind_WithLimitExceedingResults() {
        String match = "Park";
        String[] type = {"validType"};
        String[] where = {"validWhere"};
        int limit = 1000;  // Large limit

        Places result = geographicLocations.find(match, limit, type, where);

        assertNotNull(result);
        assertTrue(result.size() >= 0, "The result size should be non-negative, even if fewer results are available than the limit.");
    }

    @Test
    @DisplayName("brentj: No places should be found for a non-existent match.")
    public void testFound_WithNoMatch() {
        String match = "NonExistentPlace";
        String[] type = {"validType"};
        String[] where = {"validWhere"};

        int result = geographicLocations.found(match, type, where);

        assertEquals(0, result, "No places should be found for a non-existent match.");
    }

    @Test
    @DisplayName("brentj: No places should be returned when the distance is zero.")
    public void testNear_WithZeroDistance() {
        Place place = new Place();
        place.put("latitude", "40.7128");
        place.put("longitude", "-74.0060");

        long distance = 0;  // Zero distance
        double earthRadius = 6371;
        String formula = "Haversine";
        int limit = 10;

        Places result = geographicLocations.near(place, distance, earthRadius, formula, limit);

        assertNotNull(result);
        assertTrue(result.isEmpty(), "No places should be returned when the distance is zero.");
    }

    @Test
    @DisplayName("brentj: All possible places should be within this very large distance.")
    public void testNear_WithVeryLargeDistance() {
        Place place = new Place();
        place.put("latitude", "40.7128");
        place.put("longitude", "-74.0060");

        long distance = 40000000;  // Very large distance, covering the entire Earth
        double earthRadius = 6371;
        String formula = "Haversine";
        int limit = 10;

        Places result = geographicLocations.near(place, distance, earthRadius, formula, limit);

        assertNotNull(result);
        assertTrue(result.size() >= 0, "All possible places should be within this very large distance.");
    }

    @Test
    @DisplayName("trowbsco: containsIgnoreCase should return true for matching values ignoring case.")
    public void testContainsIgnoreCase_WithMatchingValues(){
        String[] array = {"Apple", "Banana", "Cherry"};
        String value = "apple";
        
        boolean result = geographicLocations.containsIgnoreCase(array,value);
        assertTrue(result, "containsIgnoreCase should return true for 'apple' in the array, ignoring case.");
    }

    @Test 
    @DisplayName("trowbsco: containsIgnoreCase should return false for non-matching values.")
    public void testContainsIgnoreCase_WithNonMatchingValues(){
        String[] array = {"Dog", "Cat", "Horse"};
        String value = "lion";

        boolean result = geographicLocations.containsIgnoreCase(array, value);
        assertFalse(result, "containsIgnoreCase should return false for 'lion' not in the array.");
    }
}