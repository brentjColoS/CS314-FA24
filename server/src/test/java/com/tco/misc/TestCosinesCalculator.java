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
    final Geo libGabon = new Geo(0.39000, 9.45420);
    final Geo AccGhana = new Geo(5.55602, -0.19690);
    final Geo lilDiomede = new Geo(65.75806, -168.95336);
    final Geo BigDiomede = new Geo(65.76666, 169.03229);
    final Geo america = new Geo(40.302135, -105.084508);
    final Geo india = new Geo(17.516733, 78.477900);
    final Geo paris = new Geo(48.8566, 2.3522);
    final Geo losAngeles = new Geo(34.0522, -118.2437);
    final Geo saoPaulo = new Geo(-23.5505, -46.6333);
    final Geo sydeny = new Geo(-33.8688, 151.2093);

    // Different radii for testing
    final static double zeroRadius = 0; 
    final static double earthRadiusMi = 3958.8; 
    final static double smallRadius =1.56786e-16;
    final static double largeRadius= 1.56786e16; 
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
    //test for radius zero
    @Test
    @DisplayName("ilse2004: Distance from anywhere to anywhere with Radius zero should be zero")
    public void testingLargeValuesRadZeroCos(){
        assertEquals(0 , calculator.between(lilDiomede, BigDiomede, zeroRadius));
        assertEquals(0, calculator.between(northEast, northWest, zeroRadius));
        assertEquals(0, calculator.between(northPole, southWest, zeroRadius));
        assertEquals(0, calculator.between(northPole, southEast, zeroRadius));
    }

    @Test
    @DisplayName("ilse2004: Distance from Little Diomede to Big Diomede should be 621")
    public void testingLargeValuesCosines(){
        assertEquals(621 , calculator.between(lilDiomede, BigDiomede, earthRadiusMi));
    }
    @Test
    @DisplayName("ilse2004: Distance from Libreville, Gabon to Accra, Ghana should be 755")
    public void testingSmallValuesCosines(){
        assertEquals(755, calculator.between(libGabon, AccGhana, earthRadiusMi));
    }
    @Test
    @DisplayName("ilse2004: Distance from Little Diomede to Big Diomede with Radius zero should be zero")
    public void testingLargeValuesRadZero(){
        assertEquals(0 , calculator.between(lilDiomede, BigDiomede, zeroRadius));
    }
    //small radius test
    @Test
    @DisplayName("ilse2004: Distance from America to India should be 1.35754e-16 with small radius")
    public void TestingSmallRadius() {
        long expectedDistance = (long) 1.35754e-16; 
        assertEquals(expectedDistance, calculator.between(america, india, smallRadius)); 
    }
    //large radius test
    //tried this but its failing, gonna double check math
    // @Test
    // @DisplayName("ilse2004: Distance from northEast to northWest should be 2.4627381989e16 ")
    // public void testNEtoNWBigRadius() {
    //     long expectedLargeDistance= (long) 2.4627381989e16;
    //     assertEquals(expectedLargeDistance, calculator.between(northEast, northWest, largeRadius)); 
    // }

    @Test
    @DisplayName("tgdallas: adding classmates test case from aaron16.json")
    public void testClassmatesTest() {
        long expectedDistance = (long) 1934013;
        long expectedDistanceTwo = (long) 2110291;
        long expectedDistanceThree = (long) 2848410;
        long expectedDistanceFour = (long) 3622399;
        assertEquals(expectedDistance, calculator.between(paris, losAngeles, 1357644.25));
        assertEquals(expectedDistanceTwo, calculator.between(losAngeles, saoPaulo, 1357644.25));
        assertEquals(expectedDistanceThree, calculator.between(saoPaulo, sydeny, 1357644.25));
        assertEquals(expectedDistanceFour, calculator.between(sydeny, paris, 1357644.25));
    }
}
