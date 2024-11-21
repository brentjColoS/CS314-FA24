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
    @Test
    @DisplayName("ilse2004: Test with 25 places")
    public void testFiftyPlaces() throws BadRequestException {
        Places TFPlaces = new Places();
        TFPlaces.add(new Place("34.9632", "68.8108")); 
        TFPlaces.add(new Place("60.241933", "19.963380")); 
        TFPlaces.add(new Place("41.314240", "19.433694")); 
        TFPlaces.add(new Place("35.692695", "-0.630887")); 
        TFPlaces.add(new Place("-14.33241", "-170.74977"));  
        TFPlaces.add(new Place("42.569289", "1.489232"));  
        TFPlaces.add(new Place("-14.891667", "13.464722")); 
        TFPlaces.add(new Place("18.1210", "-63.0453")); 
        TFPlaces.add(new Place("17.022739", "-61.770096")); 
        TFPlaces.add(new Place("-34.3519", "-58.2332")); 
        TFPlaces.add(new Place("40.53683", "44.94100")); 
        TFPlaces.add(new Place("12.550723", "-70.579269")); 
        TFPlaces.add(new Place("-35.832518", "137.564555")); 
        TFPlaces.add(new Place("48.203346", "16.373129")); 
        TFPlaces.add(new Place("40.386925538857064", "49.91408915424205")); 
        TFPlaces.add(new Place("25.078791", "-77.342004")); 
        TFPlaces.add(new Place("26.233334", "50.5425")); 
        TFPlaces.add(new Place("23.7335", "90.4182"));
        TFPlaces.add(new Place("13.1", "-59.61667"));  
        TFPlaces.add(new Place("53.916250", "27.560770"));  
        TFPlaces.add(new Place("50.66268478322371", "5.621204211509651"));  
        TFPlaces.add(new Place("16.518763", "-88.369238")); 
        TFPlaces.add(new Place("26.85715", "89.49772"));
        TFPlaces.add(new Place("-16.65119", "-68.30060")); 
        TFPlaces.add(new Place("-24.63111", "25.919056"));

        request = new TourRequest("vincenty", TFPlaces, 1.0, 1.0);
        request.buildResponse();
        assertNotNull(request.getPlaces(), "Places should be updated with the 25 places.");
        assertEquals(25, request.getPlaces().size(), "Should have 25 places after buildResponse.");
    }

    @Test
    @DisplayName("trowbsco: test when vicenty is specified?")
    public void testVicentySpecified() throws BadRequestException{
        Places places = new Places();
        places.add(new Place("-14.891667", "13.464722"));  
        places.add(new Place("-35.832518", "137.564555")); 
        places.add(new Place("-24.63111", "25.919056"));
        places.add(new Place("42.569289", "1.489232"));  
        places.add(new Place("41.314240", "19.433694")); 

        request = new TourRequest("vincenty", places, 1.0, 1.0);
        request.buildResponse();
        assertEquals(5, request.getPlaces().size(), "Should have 5 places");
    }
    @Test
    @DisplayName("ilse2004: Test no formula specified returns no response")
    public void testNoFormulaSpecified() throws BadRequestException {
        Places places = new Places();
        places.add(new Place("40.5706567", "-105.0853995"));
        TourRequest requestWithNoFormula = new TourRequest(null, places, 1.0, 1.0);
        requestWithNoFormula.buildResponse();

    assertEquals(places, requestWithNoFormula.getPlaces(), "Places should remain unchanged when no formula is specified.");
    assertNotNull(requestWithNoFormula.getPlaces(), "Places should not be null even when no formula is specified.");
}
}
