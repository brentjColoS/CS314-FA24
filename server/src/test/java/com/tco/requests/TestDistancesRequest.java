package com.tco.requests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.tco.misc.Places;
import com.tco.misc.Place;
import com.tco.misc.Distances;
import com.tco.misc.BadRequestException;

public class TestDistancesRequest {

    private DistancesRequest dist;
    private DistancesRequest request;
    Places places;

    @BeforeEach
    public void createConfigurationForTestCases() throws BadRequestException {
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
    @DisplayName("pbraford: Formula is null when none is given")
    public void testFormula() {
        assertEquals(null, dist.getFormula());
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

    @BeforeEach
    public void beforeEach() {
        places = new Places(); 
        request = new DistancesRequest(); 
    }

    @Test
    @DisplayName("tlthomas: No places")
    public void noPlace() {
        assertEquals(0, places.size());
    }

    @Test
    @DisplayName("tlthomas: One place list length")
    public void testOnePlace() {
        places.add(new Place("0", "90"));
        assertEquals(1, places.size()); 
    }

    @Test
    @DisplayName("tlthomas: Two place list length")
    public void testTwoPlaces() {
        places.add(new Place("0", "90"));
        places.add(new Place("0", "-90")); 
        assertEquals(2, places.size());
    }

    @Test
    @DisplayName("tlthomas: Five places list length")
    public void testFivePlaces() {
        places.add(new Place("0", "90"));
        places.add(new Place("0", "-90")); 
        places.add(new Place("0", "180"));
        places.add(new Place("0", "-180"));
        places.add(new Place("0", "45")); 
        assertEquals(5, places.size());
    }

    @Test
    @DisplayName("brentj: Ten places with duplicates")
    public void testTenPlaces() {
        places.add(new Place("0", "90"));
        places.add(new Place("0", "-90")); 
        places.add(new Place("0", "180"));
        places.add(new Place("0", "-180"));
        places.add(new Place("0", "45"));
        places.add(new Place("0", "-45"));
        places.add(new Place("0", "-180"));
        places.add(new Place("0", "180"));
        places.add(new Place("0", "-90"));
        places.add(new Place("0", "90"));
        assertEquals(10, places.size());
    }

    @Test
    @DisplayName("ilse2004: Another Five places list length")
    public void testFivePlaces2() {
        places.add(new Place("1", "90"));
        places.add(new Place("2", "-90")); 
        places.add(new Place("3", "180"));
        places.add(new Place("4", "-180"));
        places.add(new Place("5", "45")); 
        assertEquals(5, places.size());
    }

    
    
}
