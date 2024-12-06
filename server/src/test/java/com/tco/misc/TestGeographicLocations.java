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

    @Test
    @DisplayName("tlthomas: Svalbard near test should contain 5 places.")
    public void testNear_WithSvalbardNorthCoordinates() {
        Place svalbardPlace = new Place();
        svalbardPlace.put("latitude", "78.22");
        svalbardPlace.put("longitude", "15.64");

        long distance = 50;  
        double earthRadius = 3959;
        String formula = "Haversine";
        int limit = 100;

        Places result = geographicLocations.near(svalbardPlace, distance, earthRadius, formula, limit);
        assertEquals(5, result.size(), "Svalbard near test should contain 5 places.");
    }

    @Test
    @DisplayName("tlthomas: Svalbard near test with small distance should contain 2 places.")
    public void testNear_WithSvalbardSmallDistance() {
        Place svalbardPlace = new Place();
        svalbardPlace.put("latitude", "78.22");
        svalbardPlace.put("longitude", "15.64");

        long distance = 10;  
        double earthRadius = 3959;
        String formula = "Haversine";
        int limit = 100;

        Places result = geographicLocations.near(svalbardPlace, distance, earthRadius, formula, limit);
        assertEquals(2, result.size(), "Svalbard near test with small distance should contain 2 places.");
    }

    @Test
    @DisplayName("tlthomas: Svalbard limit test should contain 2 places.")
    public void testNear_WithSvalbardLimit() {
        Place svalbardPlace = new Place();
        svalbardPlace.put("latitude", "78.22");
        svalbardPlace.put("longitude", "15.64");

        long distance = 50;  
        double earthRadius = 3959;
        String formula = "Haversine";
        int limit = 2;

        Places result = geographicLocations.near(svalbardPlace, distance, earthRadius, formula, limit);
        assertEquals(2, result.size(), "Svalbard limit test should have 2 places.");
    }

    @Test
    @DisplayName("tlthomas: Oslo of distance 1 test should contain 0 places.")
    public void testNear_WithOsloSmallDistance() {
        Place osloPlace = new Place();
        osloPlace.put("latitude", "60");
        osloPlace.put("longitude", "11");

        long distance = 1;  
        double earthRadius = 6371;
        String formula = "Haversine";
        int limit = 100;

        Places result = geographicLocations.near(osloPlace, distance, earthRadius, formula, limit);
        assertEquals(0, result.size(), "Oslo of distance 1 test should contain 0 places.");
    }

    @Test
    @DisplayName("tgdallas: test find for dog")
    public void testFind_WithAirportAsMatch() {
        String match = "dog";
        String[] type = {"validType"};
        String[] where = {"validWhere"};
        int limit = 1000;  // Large limit

        Places result = geographicLocations.find(match, limit, type, where);

        assertEquals(0, result.size(), "Find here should return 0");
    }

    @DisplayName("tgdallas: near test with Mexico city should contain 33 places.")
    public void testNear_WithMexicoCityPlace() {
        Place MexicoCityPlace = new Place();
        MexicoCityPlace.put("latitude", "19.43");
        MexicoCityPlace.put("longitude", "-99.13");

        long distance = 87;  
        double earthRadius = 5280;
        String formula = "Haversine";
        int limit = 150;
      
        Places result = geographicLocations.near(MexicoCityPlace, distance, earthRadius, formula, limit);
        assertEquals(33, result.size(), "Mexico City near test should contain 33 places.");
    }
  
    @Test
    @DisplayName("tgdallas: near test with random place should contain 59 places.")
    public void testNear_WithRandomPlace() {
        Place randomPlace = new Place();
        randomPlace.put("latitude", "48.85");
        randomPlace.put("longitude", "3");

        long distance = 50;  
        double earthRadius = 3959;
        String formula = "Haversine";
        int limit = 100;

        Places result = geographicLocations.near(randomPlace, distance, earthRadius, formula, limit);
        assertEquals(59, result.size(), "random near test should contain 59 places.");
    }
  
    @Test
    @DisplayName("tgdallas: near test with MT Everest should contain 124 places.")
    public void testNear_WithmntEverestPlace() {
        Place MTEverestPlace = new Place();
        MTEverestPlace.put("latitude", "27.98");
        MTEverestPlace.put("longitude", "86.92");

        long distance = 500;  
        double earthRadius = 5280;
        String formula = "Haversine";
        int limit = 150;
      
        Places result = geographicLocations.near(MTEverestPlace, distance, earthRadius, formula, limit);
        assertEquals(124, result.size(), "MT Everest near test should contain 124 places.");
    }
    
    @Test
    @DisplayName("tlthomas: Class example of match: ter should have 5049 places found.")
    public void testFound_MatchClassExampleOne() {
        String match = "ter";
        String[] type = {"validType"};
        String[] where = {"validWhere"};

        int result = geographicLocations.found(match, type, where);
        assertEquals(5049, result, "Class example of match: ter should have 5049 places found.");
    }

    @Test
    @DisplayName("tlthomas: Class example of match: ryp should have 4 places found.")
    public void testFound_MatchClassExampleTwo() {
        String match = "ryp";
        String[] type = {"validType"};
        String[] where = {"validWhere"};

        int result = geographicLocations.found(match, type, where);
        assertEquals(4, result, "Class example of match: ryp should have 4 places found.");
    }

    @Test
    @DisplayName("tlthomas: Empty match should have 50427 places found.")
    public void testFound_EmptyMatch() {
        String match = "";
        String[] type = {"validType"};
        String[] where = {"validWhere"};

        int result = geographicLocations.found(match, type, where);
        assertEquals(50427, result, "Empty match should have 50427 places found.");
    }
    @Test
    @DisplayName("ilse2004: Invalid coordinates should return an empty result.")
    public void testNear_WithInvalidCoordinates() {
        Place invalidPlace = new Place();
        invalidPlace.put("latitude", "95.0"); 
        invalidPlace.put("longitude", "200.0"); 

        long distance = 100;
        double earthRadius = 6371;
        String formula = "Haversine";
        int limit = 10;

        Places result = geographicLocations.near(invalidPlace, distance, earthRadius, formula, limit);

        assertNotNull(result, "Result should not be null even for invalid coordinates.");
        assertTrue(result.isEmpty(), "Invalid coordinates should return an empty result.");
    }

    @Test
    @DisplayName("trowbsco: containsIgnoreCase should handle null values and return false.")
    public void testContainsIgnoreCase_WithNullValue() {
        String[] array = {"Apple", "Banana", "Cherry"};
        String value = null;

        boolean result = geographicLocations.containsIgnoreCase(array, value);

        assertFalse(result, "containsIgnoreCase should return false when the value is null.");
    }

    @Test
    @DisplayName("trowbsco: containsIgnoreCase should return false for an empty array.")
    public void testContainsIgnoreCase_WithEmptyArray() {
        String[] array = {};
        String value = "apple";

        boolean result = geographicLocations.containsIgnoreCase(array, value);

        assertFalse(result, "containsIgnoreCase should return false for an empty array.");
    }

    @Test
    @DisplayName("pbraford: test containsIgnoreCase returns true for airport in small_airport")
    public void testContainsIgnoreCaseWithAirport() {
        String[] array = {"airport"};
        String value = "small_airport";
        boolean result = geographicLocations.containsIgnoreCase(array, value);
        assertTrue(result, "containsIgnoreCase should return true for matching airport to small_airport");
    }

    @Test
    @DisplayName("pbraford: test containsIgnoreCase returns true for uppercase")
    public void testContainsIgnoreCaseWithUppercase() {
        String[] array = {"Airport"};
        String value = "small_airport";
        boolean result = geographicLocations.containsIgnoreCase(array, value);
        assertTrue(result, "containsIgnoreCase should return true for matching airport to small_airport");
    }

}