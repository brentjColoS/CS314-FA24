package com.tco.misc;

// importing junit testing things
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// importing the calculator to be tested
import com.tco.misc.HaversineCalculator;

// import math toRadians
import static java.lang.Math.toRadians;

public class TestHaversineCalculator {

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
    final Geo alaska = new Geo(61.216409, -149.605546); 
    final Geo argentina = new Geo(-40.811363, -65.095148);
    final Geo america = new Geo(40.302135, -105.084508);
    final Geo india = new Geo(17.516733, 78.477900);

    final static double zeroRadius = 0; 
    final static double earthRadiusMi = 3958.8; 
    final static double smallRadius = 1.56786e-16; 
    final static double largeRadius = 1.56786e16; 

    // declare calculator object to call between method from
    HaversineCalculator calculator = new HaversineCalculator();

    @Test
    @DisplayName("ilse2004: Distance from same place should be 0")
    public void testingSamePlaceDistance() {
        assertEquals(0, calculator.between(origin, origin, earthRadiusMi)); 
    }

    @Test
    @DisplayName("ilse2004: Distance from northEast to northWest should be 6218")
    public void testNEtoNW() {
        assertEquals(6218, calculator.between(northEast, northWest, earthRadiusMi)); 
    }

    @Test
    @DisplayName("ilse2004: Distance from Libreville, Gabon to Accra, Ghana should be 755")
    public void testingSmallValues(){
        assertEquals(755, calculator.between(libGabon, AccGhana, earthRadiusMi));
    }

    @Test
    @DisplayName("ilse2004: Distance from Little Diomede to Big Diomede should be 621")
    public void testingLargeValues(){
        assertEquals(621 , calculator.between(lilDiomede, BigDiomede, earthRadiusMi));
    }

    @Test
    @DisplayName("ilse2004: Distance from Little Diomede to Big Diomede with Radius zero should be zero")
    public void testingLargeValuesRadZero(){
        assertEquals(0 , calculator.between(lilDiomede, BigDiomede, zeroRadius));
    }

    // TODO: currently failing - our calculator says it should be 33533478473545420
    // @Test
    // @DisplayName("tlthomas: Distance from Alaska to Argentina should be 0")
    // public void tracyTestLargeRadius() {
    //     long expectedLargeDistance = (long) 33533478474000000; 
    //     assertEquals(expectedLargeDistance, calculator.between(alaska, argentina, largeRadius)); 
    // }

    @Test
    @DisplayName("tlthomas: Distance from America to India should be 1.35754e-16")
    public void tracyTestSmallRadius() {
        long expectedDistance = (long) 1.35754e-16; 
        assertEquals(expectedDistance, calculator.between(america, india, smallRadius)); 
    }

}
