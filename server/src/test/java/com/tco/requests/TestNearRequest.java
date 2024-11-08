package com.tco.requests;
import com.tco.misc.Places;
import com.tco.misc.Place;
import com.tco.misc.Distances;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;


import com.tco.misc.BadRequestException;

public class TestNearRequest {

    private NearRequest nearRequest;
    private Place testPlace;
    private Places testPlaces;
    private Distances testDistances;

    @BeforeEach
    public void setUp(){
        testPlace = new Place();
        testPlaces = new Places();
        testDistances = new Distances();
        nearRequest = new NearRequest(testPlace, 100, 6370.0, 5, testPlaces, testDistances, "Haversine");
    }

    @Test
    @DisplayName("ilse2004: test getPlace() method")
    public void testingGetPlace(){
        assertEquals(testPlace, nearRequest.getPlace());
    }
    @Test
    @DisplayName("ilse2004: Test getDistance() method")
    public void testingGetDistance() {
        assertEquals(100, nearRequest.getDistance());
    }

    @Test
    @DisplayName("ilse2004: Testing getEarthRadius() method")
    public void testingGetEarthRadius() {
        assertEquals(6370.0, nearRequest.getEarthRadius());
    }

    @Test
    @DisplayName("ilse2004: Testing getFormula() method")
    public void testingGetFormula() {
        assertEquals("Haversine", nearRequest.getFormula());
    }

    @Test
    @DisplayName("pbraford: Testing getLimit() method")
    public void testingGetLimit() {
        assertEquals(5, nearRequest.getLimit());
    }

    @Test
    @DisplayName("trowbsco: Testing getDistances() method")
    public void testingGetDistances(){
        testDistances.add(33L);
        ArrayList<Long> expected = new ArrayList<>();
        expected.add(33L);
        assertEquals(expected, nearRequest.getDistances());
    }

    @Test 
    @DisplayName("trowbsco: Test that there are 0 places in size")
    public void noPlace() {
        assertEquals(0, testPlaces.size());
    }
}

