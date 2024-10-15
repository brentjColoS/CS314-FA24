package com.tco.requests;
import com.tco.misc.Places;
import com.tco.misc.Place;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;


import com.tco.misc.BadRequestException;

public class TestTourRequest {

    private TourRequest tour;
    private TourRequest request;

    @BeforeEach
    public void createConfigurationForTestCases() throws BadRequestException {
        Places places=new Places();
        places.add(new Place("40.5706567", "-105.0853995"));
    
        tour = new TourRequest("vincenty", places, 1.0, 1.0);
        tour.buildResponse();
    }

    @Test
    @DisplayName("ilse2004: Test buildResponse.")
    public void testBuildResponse() throws BadRequestException{
    Places places= new Places();
    places.add(new Place("40.5706567", "-105.0853995"));
    tour = new TourRequest("vincenty", places, 1.0,1.0);
    tour.buildResponse();
    assertNotNull(tour.getPlaces(), "Places should update after buildResponse().");
    }

    @Test
    @DisplayName("ilse2004: Test Getters")
    public void testingGetters() {
        assertEquals("vincenty", tour.getFormula(), "Formula should be 'vincenty'");
        assertNotNull(tour.getPlaces(), "Places should not be null");
        assertEquals(1.0, tour.getEarthRadius(), "Radius should be 1.0");
        assertEquals(1.0, tour.getResponse(), "Response should be 1.0");
    }
    @Test
    @DisplayName("ilse2004: Testing buildResponse Throws BadRequestException")
    public void testBRThrowsException() {
        tour = new TourRequest(null, null, 0, 0); 
        assertThrows(NullPointerException.class, () -> {
            tour.buildResponse();
        }, "buildResponse should throw NullPointerException with invalid data");
    }
}
