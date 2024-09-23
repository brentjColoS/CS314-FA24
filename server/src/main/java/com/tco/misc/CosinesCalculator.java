package com.tco.misc;
import com.tco.misc.DistanceCalculator;
import java.lang.Math;

public class CosinesCalculator implements DistanceCalculator {

    //Constructor to Start
    public CosinesCalculator(){
        //implement
    }

    static public Long between (GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {
        double lat1 = from.latRadians();
        double lon1 = from.lonRadians();
        double lat2 = to.latRadians();
        double lon2 = to.lonRadians();
        double dist = Math.acos(Math.sin(lat1) * Math.sin(lat2) + Math.cos(lat1) * Math.cos(lat2) * Math.cos(lon2 - lon1)) * earthRadius;
        return Math.round(dist);
    }

}