package com.tco.misc;
import com.tco.misc.DistanceCalculator;
import java.lang.Math;

public class VincentyCalculator implements DistanceCalculator {

    // constructor
    public VincentyCalculator() {}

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

    static public Double cosTimeSinSquared(Double lat1, Double lon1, Double lat2, Double lon2) {
        Double cosLatTwo = Math.cos(lat2);
        Double deltaLons = lon2 - lon1;
        Double sinDeltaLons = Math.sin(deltaLons);
        Double allSquared = Math.pow((cosLatTwo * sinDeltaLons), 2);
        return allSquared;
    }

    static public Double cosTimesSinMinSinTimesCosTimesCosSquared(Double lat1, Double lon1, Double lat2, Double lon2) {
        Double cosLatOne = Math.cos(lat1);
        Double sinLatTwo = Math.sin(lat2);
        Double sinLatOne = Math.sin(lat1);
        Double cosLatTwo = Math.cos(lat2);
        Double cosDeltaLon = Math.cos((lon2 -lon1));
        Double allSquared = Math.pow((cosLatOne * sinLatTwo - sinLatOne * cosLatTwo * cosDeltaLon), 2);
        return allSquared;
    }

    static public Double sinTimesSinPlusCosTimesCosTimesCos(Double lat1, Double lon1, Double lat2, Double lon2) {
        Double sinLatOne = Math.sin(lat1);
        Double sinLatTwo = Math.sin(lat2);
        Double cosLatOne = Math.cos(lat1);
        Double cosLatTwo = Math.cos(lat2);
        Double cosDeltaLon = Math.cos((lon2 -lon1));
        Double allTogether = sinLatOne * sinLatTwo + cosLatOne * cosLatTwo * cosDeltaLon;
        return allTogether;
    }

    static public Double sqrtPartOnePlusPartTwo(Double cosLatTwoTimeSinDeltaLonSquared, Double cosTimesSinMinSinTimesCosTimesCosSquared) {
        Double sqrtAll = Math.sqrt(cosLatTwoTimeSinDeltaLonSquared + cosTimesSinMinSinTimesCosTimesCosSquared);
        return sqrtAll;
    }

    public Long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {
      
        Double lat1, lon1, lat2, lon2;
        lat1 = getLatOneInRadians(from);
        lon1 = getLonOneInRadians(from);
        lat2 = getLatTwoInRadians(to);
        lon2 = getLonTwoInRadians(to);

        Double cosLatTwoTimeSinDeltaLonSquared = cosTimeSinSquared(lat1, lon1, lat2, lon2);
        Double cosTimesSinMinSinTimesCosTimesCosSquared = cosTimesSinMinSinTimesCosTimesCosSquared(lat1, lon1, lat2, lon2);
        Double sinTimesSinPlusCosTimesCosTimesCos = sinTimesSinPlusCosTimesCosTimesCos(lat1, lon1, lat2, lon2);
        Double sqrtPartOnePlusPartTwo = sqrtPartOnePlusPartTwo(cosLatTwoTimeSinDeltaLonSquared, cosTimesSinMinSinTimesCosTimesCosSquared);
        Double atan2 = Math.atan2(sqrtPartOnePlusPartTwo, sinTimesSinPlusCosTimesCosTimesCos);

        Double dist = atan2 * earthRadius; 

        return Math.round(dist);
    }

}
