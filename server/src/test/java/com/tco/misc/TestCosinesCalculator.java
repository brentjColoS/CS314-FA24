package com.tco.misc;

// importing junit testing things
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// importing the calculator to be tested
import com.tco.misc.CosinesCalculator;

// import math toRadians
import static java.lang.Math.toRadians;

public class TestCosinesCalculator {
    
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

    // Basic geo points for testing
    final Geo origin = new Geo(0, 0);
    final Geo originAnti = new Geo(0, 180); 
    final Geo northPole = new Geo(90, 0);
    final Geo southPole = new Geo(-90, 0);
    final Geo northEast = new Geo(45, 90);
    final Geo northWest = new Geo(45, -90);
    final Geo southEast = new Geo(-45, 90);
    final Geo southWest = new Geo(-45, -90);

    // Different radii for testing
    final static double zeroRadius = 0; 
    final static double earthRadiusMi = 3958.8; 
    // TODO Small radius
    // TODO Large radius

    // declare calculator object to call between method from
    CosinesCalculator calculator = new CosinesCalculator();

    // Same distance test
    @Test
    @DisplayName("tlthomas: Distance from same place should be 0")
    public void testSamePlaceDistanceCosines() {
        assertEquals(0, calculator.between(origin, origin, earthRadiusMi)); 
    } 

}
