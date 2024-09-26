package com.tco.misc;

// importing junit testing things
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// importing the calculator to be tested
import com.tco.misc.VincentyCalculator;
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
    final Geo originAnti = new Geo(0., 180); 
    final Geo northPole = new Geo(90., 0.);
    final Geo southPole = new Geo(-90., 0);  
    final Geo equator = new Geo(0., 90); 
    final Geo northEast = new Geo(45, 90);
    final Geo northWest = new Geo(45, -90);
    final Geo southEast = new Geo(-45, 90);
    final Geo southWest = new Geo(-45, -90);
    final Geo pacficOcean = new Geo(-0.0, 180.0);
    final Geo northAtlantic = new Geo(45.0, -45.0);
    final Geo southAtlantic = new Geo(-45.0, -45.0);
    final Geo indianOcean = new Geo(-45.0, 45.0);
    final Geo alaska = new Geo(61.216409, -149.605546); 
    final Geo argentina = new Geo(-40.811363, -65.095148);

    final Geo foCo = new Geo(40.58679, -105.08071); 
    final Geo boCo = new Geo(40.01429, -105.27328); 
    final Geo evergreenOne = new Geo(39.63328, -105.32023);
    final Geo evergreenTwo = new Geo(39.63201, -105.33124); 
    final Geo libGabon = new Geo(0.39000, 9.45420);
    final Geo AccGhana = new Geo(5.55602, -0.19690);
    final Geo lilDiomede = new Geo(65.75806, -168.95336);
    final Geo BigDiomede = new Geo(65.76666, 169.03229);
    final Geo Russia = new Geo(45.0, 45.0);

    // Different radii for testing
    final static double zeroRadius = 0.; 
    final static double earthRadiusMi = 3958.8; 
    final static double randomRadius = 123456.7898765; 
    final static double smallRad = 1.; 
    final static double largeRad = 1000000000000000000000.; 
    final static double largeRadius = 1.56786e16; 


    // declare calculator object to call between method from
    private VincentyCalculator calculator = new VincentyCalculator();

    @Test
    @DisplayName("tlthomas: Distance from same place should be 0")
    public void testSamePlaceDistance() {
        assertEquals(0, calculator.between(origin, origin, earthRadiusMi)); 
        assertEquals(0, calculator.between(origin, origin, smallRad));
        assertEquals(0, calculator.between(origin, origin, largeRad)); 
        assertEquals(0, calculator.between(origin, origin, zeroRadius));
        assertEquals(0, calculator.between(origin, origin, randomRadius));
    } 

    @Test
    @DisplayName("tlthomas: Distance from antipodes should be 12437")
    public void testAntipodes() {
        assertEquals(12437, calculator.between(northPole, southPole, earthRadiusMi));
        assertEquals(12437, calculator.between(northEast, southWest, earthRadiusMi)); 
        assertEquals(12437, calculator.between(northWest, southEast, earthRadiusMi)); 
    }

    @Test
    @DisplayName("tlthomas: Distance from antipodes with small radius should be 3")
    public void testAntipodesSmallRad() {
        assertEquals(3, calculator.between(northPole, southPole, smallRad));
        assertEquals(3, calculator.between(northEast, southWest, smallRad)); 
        assertEquals(3, calculator.between(northWest, southEast, smallRad)); 
    }

    @Test
    @DisplayName("tlthomas: Distance from equatorial points should be 193925")
    public void testEquatorPoints() {
        assertEquals(193925, calculator.between(origin, equator, randomRadius)); 
    }

    // Same state
    @Test
    @DisplayName("tlthomas: Distance from Fort Collins to Boulder should be 41")
    public void testSameState() {
        assertEquals(41, calculator.between(foCo, boCo, earthRadiusMi)); 
    }

    // Same city 
    @Test
    @DisplayName("tlthomas: Distance from two points in same town should be 18")
    public void testSameTown() {
        assertEquals(18, calculator.between(evergreenOne, evergreenTwo, randomRadius)); 
    }

    @Test
    @DisplayName("ilse2004: Distance from Libreville, Gabon to Accra, Ghana should be 755")
    public void testSmallValues(){
        assertEquals(755, calculator.between(libGabon, AccGhana, earthRadiusMi));
    }

    @Test
    @DisplayName("ilse2004: Distance from Little Diomede to Big Diomede should be 621")
    public void testLargeValues(){
        assertEquals(621, calculator.between(lilDiomede, BigDiomede, earthRadiusMi));
    }
    @Test
    @DisplayName("ilse2004: Distance from Alaska to Argentina should be 33533478473545420")
    public void TestLargeRadiusVincenty() {
        long expectedLargeDistanceVin = (long) 33533478473545420L; 
        assertEquals(expectedLargeDistanceVin, calculator.between(alaska, argentina, largeRadius)); 
    }
    @Test 
    @DisplayName("tgdallas: Distance test from classmates from lilibet0.json file")
    public void testClassmatesTest(){
        assertEquals(98500541, calculator.between(origin, northPole, 62707392));
        assertEquals(197001082, calculator.between(northPole, southPole, 62707392));
        assertEquals(98500541, calculator.between(southPole, pacficOcean, 62707392));
        assertEquals(0, calculator.between(pacficOcean, pacficOcean, 62707392));
        assertEquals(131334055, calculator.between(pacficOcean, Russia, 62707392));
        assertEquals(65667027, calculator.between(Russia, northAtlantic, 62707392));
        assertEquals(98500541, calculator.between(northAtlantic, southAtlantic, 62707392));
        assertEquals(65667027, calculator.between(southAtlantic, indianOcean, 62707392));
        assertEquals(65667027, calculator.between(indianOcean, origin, 62707392));
    }

    //TODO - add disatances tests from classmates we chose
}
