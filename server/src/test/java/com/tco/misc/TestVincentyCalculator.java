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

    // Geo points for testing
    final Geo origin = new Geo(0., 0.); 
    final Geo northPole = new Geo(90., 0.);
    final Geo southPole = new Geo(-90., 0);  
    final Geo equatorTwo = new Geo(0., 90); 
    final Geo antipodeNZ = new Geo(-40.6333, 175.2667);
    final Geo antipodeSpain = new Geo(40.65688, -4.68185); 

    // Different radii for testing
    final static double denverElevationRadius = 5280.0; 
    final static double earthRadiusMi = 3958.8; 
    final static double randomRadius = 1000; 

    // TODO testing: Test for points in the same city, same state, same country. 
    // Test with big and small radii, radii with decimals
    

    // Testing 
    @Test
    @DisplayName("tlthomas: Distance from same place should be 0")
    public void testSamePlaceDistance() {
        assertEquals(0, between(origin, origin, denverElevationRadius)); 
    } 

    @Test
    @DisplayName("tlthomas: Distance from poles should be 12437")
    public void testPoles() {
        assertEquals(12437, between(northPole, southPole, earthRadiusMi)); 
    }

    @Test
    @DisplayName("tlthomas: Distance from equatorial points should be 1571")
    public void testEquatorPoints() {
        assertEquals(1571, between(origin, equatorTwo, randomRadius)); 
    }

    // // TODO: Currently failing
    // @Test
    // @DisplayName("tlthomas: Distance from antipodal points should be 3141")
    // public void testAntipodalPoints() {
    //     assertEquals(3141, between(antipodeNZ, antipodeNZ, randomRadius)); 
    // }

}
