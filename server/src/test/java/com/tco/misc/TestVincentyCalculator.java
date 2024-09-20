package com.tco.misc;

// importing junit testing things
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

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

    // TODO: Add different earth radius sizes

    // TODO: testing
}
