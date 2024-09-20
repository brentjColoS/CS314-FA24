package com.tco.misc;

// importing junit testing things
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// importing the method to be tested
import static com.tco.misc.VincentyCalculator.between;
import static java.lang.Math.toRadians;

public class TestVincentyCalculator {
    
    class Geo implements GeographicCoordinate {
        
        double degreesLatitude;
        double degreesLongitude; 

        public Geo(double lat, double lon) {
            this.degreesLatitude = lat;
            this.degreesLongitude = lon; 
        }

        public double latRadians() {
            return toRadians(degreesLatitude); 
        }

        public double lonRadians() {
            return toRadians(degreesLongitude); 
        }
    }

    // TODO: Add more geo points
    final Geo origin = new Geo(0., 0.); 
    final Geo northPole = new Geo(90., 0.);
    final Geo southPole = new Geo(-90., 0); 

    // TODO: Add different earth radius sizes
    final static double randomRadius = 5280.0; 
    final static double earthRadiusMi = 3958.8; 

    // TODO: testing
    @Test
    @DisplayName("tlthomas: Distance from same place should be 0")
    public void testSamePlaceDistance() {
        assertEquals(0, between(origin, origin, randomRadius)); 
    } 

    // TODO - fix 58 in VincentyCalculator 
    // @Test
    // @DisplayName("tlthomas: Distance from poles should be 6218")
    // public void testPoles() {
    //     assertEquals(12437, between(northPole, southPole, earthRadiusMi)); 
    // }
}
