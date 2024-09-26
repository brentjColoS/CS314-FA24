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
    final Geo place1 = new Geo(90.0, 90.0);
    final Geo place2 = new Geo(45.0, -45.0);
    final Geo place3 = new Geo(-0.9, 8.0);
    final Geo place4 = new Geo(-76, -67);
    final Geo place5 = new Geo(5, 5.1);
    final Geo alaska = new Geo(61.216409, -149.605546); 
    final Geo argentina = new Geo(-40.811363, -65.095148);
    final Geo island = new Geo(0., 0.);
    final Geo brazil = new Geo(-23.5558, -46.639); 


    // Different radii for testing
    final static double zeroRadius = 0; 
    final static double earthRadiusMi = 3958.8; 
    final static double smallRadius =1.56786e-16;
    final static double largeRadius= 1.56786e16; 

    // declare calculator object to call between method from
    CosinesCalculator calculator = new CosinesCalculator();

    // Same distance test
    @Test
    @DisplayName("tlthomas: Distance from same place should be 0")
    public void testSamePlaceDistanceCosines() {
        assertEquals(0, calculator.between(origin, origin, earthRadiusMi)); 
        assertEquals(0, calculator.between(origin, origin, zeroRadius));
        assertEquals(0, calculator.between(origin, origin, smallRadius));
        assertEquals(0, calculator.between(origin, origin, largeRadius));
    } 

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
    @Test
    @DisplayName("ilse2004: Distance from America to India should be 1.35754e-16 with small radius")
    public void TestingSmallRadius() {
        long expectedDistance = (long) 1.35754e-16; 
        assertEquals(expectedDistance, calculator.between(america, india, smallRadius)); 
    }
    @Test
    @DisplayName("ilse2004: Distance from Alaska to Argentina should be 33533478473545420")
    public void TestLargeRadiusCos() {
        long expectedLargeDistanceCos = (long) 33533478473545420L; 
        assertEquals(expectedLargeDistanceCos, calculator.between(alaska, argentina, largeRadius)); 
    }

    @Test
    @DisplayName("tgdallas: adding classmates test case from cesar16.json")
    public void testClassmatesTest() {
        long expectedDistance = (long) 49249721;
        long expectedDistanceTwo = (long) 71706723;
        long expectedDistanceThree = (long) 93612970;
        long expectedDistanceFour = (long) 99157467;
        long expectedDistanceFive = (long) 93027252;
        assertEquals(expectedDistance, calculator.between(place1, place2, 62706692.9));
        assertEquals(expectedDistanceTwo, calculator.between(place2, place3, 62706692.9));
        assertEquals(expectedDistanceThree, calculator.between(place3, place4, 62706692.9));
        assertEquals(expectedDistanceFour, calculator.between(place4, place5, 62706692.9));
        assertEquals(expectedDistanceFive, calculator.between(place5, place1, 62706692.9));
    }

    @Test@DisplayName("tlthomas: adding classmate test case from paivaz.json")
    public void testClassmatesTestTwo() {
        long expectedDistance = 71279; 
        assertEquals(expectedDistance, calculator.between(island, brazil, 80085)); 
    }
}
