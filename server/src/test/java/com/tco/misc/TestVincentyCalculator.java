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
    final Geo equator = new Geo(0., 90); 
    final Geo antipodeNZ = new Geo(-40.6333, 175.2667);
    final Geo antipodeSpain = new Geo(40.65688, -4.68185); 
    final Geo foCo = new Geo(40.58679, -105.08071); 
    final Geo boCo = new Geo(40.01429, -105.27328); 
    final Geo evergreenOne = new Geo(39.63328, -105.32023);
    final Geo evergreenTwo = new Geo(39.63201, -105.33124); 

    // Different radii for testing
    final static double zeroRadius = 0; 
    final static double earthRadiusMi = 3958.8; 
    final static double randomRadius = 123456.7898765; 

    // TODO - Add more tests with very small and very large radii and lat/lon values.
    // TODO - Add tests from class distances tests assignment

    // Testing 
    @Test
    @DisplayName("tlthomas: Distance from same place should be 0")
    public void testSamePlaceDistance() {
        assertEquals(0, between(origin, origin, earthRadiusMi)); 
    } 

    // Test with large and small radii
    @Test
    @DisplayName("tlthomas: Distance from poles should be 12437")
    public void testPoles() {
        assertEquals(12437, between(northPole, southPole, earthRadiusMi)); 
    }

    // Test with large and small radii
    @Test
    @DisplayName("tlthomas: Distance from equatorial points should be 193925")
    public void testEquatorPoints() {
        assertEquals(193925, between(origin, equator, randomRadius)); 
    }

    // Test with large and small radii
    @Test
    @DisplayName("tlthomas: Distance from antipodal points should be 387753")
    public void testAntipodalPoints() {
        assertEquals(387753, between(antipodeNZ, antipodeSpain, randomRadius)); 
    }

    @Test
    @DisplayName("tlthomas: Distance from antipodal points with radius zero should be zero")
    public void testAntipodalPointsZeroRadius() {
        assertEquals(0, between(antipodeNZ, antipodeSpain, zeroRadius)); 
    }

    @Test
    @DisplayName("tlthomas: Distance from Fort Collins to Boulder should be 41")
    public void testSameState() {
        assertEquals(41, between(foCo, boCo, earthRadiusMi)); 
    }

    @Test
    @DisplayName("tlthomas: Distance from two points in same town should be 18")
    public void testSameTown() {
        assertEquals(18, between(evergreenOne, evergreenTwo, randomRadius)); 
    }

}
