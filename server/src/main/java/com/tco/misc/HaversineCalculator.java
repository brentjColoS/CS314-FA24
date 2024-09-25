package com.tco.misc; 
import java.lang.Math;
import com.tco.misc.DistanceCalculator;

public class HaversineCalculator implements DistanceCalculator {

    // constructor
    public HaversineCalculator() {}
    
    static public Double getLatOneInRadians(GeographicCoordinate from) {
        Double lat = from.latRadians();
        return lat;
    }

    static public Double getLatTwoInRadians(GeographicCoordinate to) {
        Double lat = to.latRadians();
        return lat;
    }
    static public Double getLonOneInRadians(GeographicCoordinate from) {
        Double lon = from.lonRadians();
        return lon;
    }

    static public Double getLonTwoInRadians(GeographicCoordinate to) {
        Double lon = to.lonRadians();
        return lon;
    }
    
    static public Double sinSqrdDeltaLatDivTwo(Double lat1, Double lat2) {
        Double deltaLats = lat2 - lat1;
        Double sinSqrdDelta = Math.sin(deltaLats/2) * Math.sin(deltaLats/2);
        return sinSqrdDelta;
    }

    static public Double cosSqrdMinusSinSqrd(Double lat1, Double lat2) {
        Double deltaLats = lat2 - lat1;
        Double cosSqrdLatsDivTwo = Math.cos((lat1 + lat2)/2) * Math.cos((lat1 + lat2)/2);
        Double sinSqrdDelta = Math.sin(deltaLats/2) * Math.sin(deltaLats/2);
        Double cosSqrdMinusSinSqrd = cosSqrdLatsDivTwo - sinSqrdDelta;
        return cosSqrdMinusSinSqrd;
    }

    static public Double sinSqrdDeltaLonsDivTwo(Double lon1, Double lon2) {
      Double deltaLons = lon2 - lon1;
      Double sinSqrdDelta = Math.sin(deltaLons/2) * Math.sin(deltaLons/2);
      return sinSqrdDelta;
    }

    static public Double arcsinSqrt(Double sinSqrdDeltaLatDivTwo, Double cosSqrdMinusSinSqrd, Double sinSqrdDeltaLonsDivTwo) {
      Double underSqrt = sinSqrdDeltaLatDivTwo + cosSqrdMinusSinSqrd * sinSqrdDeltaLonsDivTwo;
      Double sqrt = Math.sqrt(underSqrt);
      Double acrsin = Math.asin(sqrt);
      return acrsin;
    }
    
    public Long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {
        Double lat1, lon1, lat2, lon2;
        lat1 = getLatOneInRadians(from);
        lon1 = getLonOneInRadians(from);
        lat2 = getLatTwoInRadians(to);
        lon2 = getLonTwoInRadians(to);
        
        Double sinSqrdDeltaLatDivTwo = sinSqrdDeltaLatDivTwo(lat1, lat2);
        Double cosSqrdMinusSinSqrd = cosSqrdMinusSinSqrd(lat1, lat2);
        Double sinSqrdDeltaLonsDivTwo = sinSqrdDeltaLonsDivTwo(lon1, lon2);
        Double arcsinSqrt = arcsinSqrt(sinSqrdDeltaLatDivTwo, cosSqrdMinusSinSqrd, sinSqrdDeltaLonsDivTwo);

        Double twoTimesArcsinSqrt = 2 * arcsinSqrt;

        return Math.round(earthRadius * twoTimesArcsinSqrt);
    }

}
