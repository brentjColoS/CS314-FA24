package com.tco.requests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.tco.misc.Places;
import com.tco.misc.Distances;

public class TestDistancesRequest {

    private DistancesRequest dist;

    @BeforeEach
    public void createConfigurationForTestCases() {
        dist = new DistancesRequest();
        dist.buildResponse();
    }

    @Test
    @DisplayName("pbraford: Request type is \"distances\"")
    public void testType() {
        String type = dist.getRequestType();
        assertEquals("distances", type);
    }

    @Test
    @DisplayName("pbraford: Default formula is \"vincenty\"")
    public void testFormula() {
        assertEquals("vincenty", dist.getFormula());
    }

    @Test
    @DisplayName("pbraford: Earth radius is not null")
    public void testEarthRadius() {
        double earthRadius = dist.getEarthRadius();
        assertNotNull(earthRadius);
    }

    @Test
    @DisplayName("pbraford: Places is not null")
    public void testPlaces() {
        Places places = dist.getPlaces();
        assertNotNull(places);
    }

    @Test
    @DisplayName("pbraford: Distances is not null")
    public void testDistances() {
        Distances distances = dist.getDistances();
        assertNotNull(distances);
    }
    
}
